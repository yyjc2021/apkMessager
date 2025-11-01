package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.inspiration.model.movableoverlay.music.InspirationMusicStickerInfo;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01914;

/* renamed from: X.IEf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38272IEf extends AbstractC51759P0r implements Drawable.Callback {
    public float A00;
    public Drawable A01;
    public C2D2 A02;
    public boolean A03;
    public int A04;
    public Bitmap A05;
    public Canvas A06;
    public StaticLayout A07;
    public StaticLayout A08;
    public boolean A09;
    public final int A0A;
    public final Context A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final float A0F;
    public final float A0G;
    public final float A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final Drawable A0L;
    public final Uri A0M;
    public final FbUserSession A0N;
    public final KJY A0O;
    public final Runnable A0P;
    public final C06E A0Q;

    /* JADX WARN: Illegal instructions before constructor call */
    public C38272IEf(Context context, FbUserSession fbUserSession, InspirationMusicStickerInfo inspirationMusicStickerInfo) {
        C18P.A1I(fbUserSession, context);
        String str = inspirationMusicStickerInfo.A0C;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        Uri uriA0F = AbstractC93734aB.A0F(str);
        String str2 = inspirationMusicStickerInfo.A0I;
        C24750yX.A0C(str2);
        String str3 = inspirationMusicStickerInfo.A0B;
        C24750yX.A0C(str3);
        this(context, uriA0F, fbUserSession, Integer.valueOf(inspirationMusicStickerInfo.A05), str2, str3);
    }

    private final StaticLayout A00(TextPaint textPaint, String str) {
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, this.A0J).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(0.0f, 1.0f).setIncludePad(false).setEllipsize(TextUtils.TruncateAt.END).setMaxLines(2).build();
        C24750yX.A0C(staticLayoutBuild);
        return staticLayoutBuild;
    }

    private final void A01() {
        if (this.A04 == Integer.MAX_VALUE) {
            this.A04 = 0;
            Drawable drawable = this.A0L;
            if (drawable instanceof C2FW) {
                C2FW c2fw = (C2FW) drawable;
                c2fw.A0C(new C37901Hzr(this));
                c2fw.setVisible(true, false);
            } else {
                A04(this, 1);
            }
            C2F8 c2f8A01 = C2F8.A01(this.A0M);
            c2f8A01.A05 = EnumC49262Fc.A02;
            ((C2DT) C273418w.A0D(this.A0D)).A09(c2f8A01.A04(), CallerContext.A0B("VinylStickerDrawable")).DDv(new IE6(this, 0), C273418w.A0E(this.A0E));
        }
    }

    private final void A02(Canvas canvas, float f) {
        StaticLayout staticLayout;
        canvas.save();
        float f2 = getBounds().left;
        float fA01 = AbstractC36435HSq.A01(this.A0K);
        canvas.rotate(f, f2 + fA01, getBounds().top + fA01);
        this.A0L.draw(canvas);
        float f3 = this.A0F;
        canvas.translate(f3, f3);
        Drawable drawable = this.A01;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        canvas.restore();
        StaticLayout staticLayout2 = this.A08;
        if (staticLayout2 == null || (staticLayout = this.A07) == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, this.A0H);
        staticLayout2.draw(canvas);
        AbstractC36440HSv.A0p(canvas, staticLayout, 0.0f, this.A0G);
    }

    public static final void A03(C38272IEf c38272IEf) {
        c38272IEf.A04 = -1;
        KJY kjy = c38272IEf.A0O;
        kjy.A00.set(C18N.A0g());
        while (true) {
            C06E c06e = c38272IEf.A0Q;
            if (c06e.isEmpty()) {
                return;
            } else {
                ((InterfaceC44431KwZ) c06e.removeFirst()).CCQ();
            }
        }
    }

    public static final void A04(C38272IEf c38272IEf, int i) {
        int i2 = i | c38272IEf.A04;
        c38272IEf.A04 = i2;
        if (i2 != 3) {
            return;
        }
        KJY kjy = c38272IEf.A0O;
        kjy.A00.set(AnonymousClass001.A0K());
        c38272IEf.invalidateSelf();
        while (true) {
            C06E c06e = c38272IEf.A0Q;
            if (c06e.isEmpty()) {
                return;
            } else {
                ((InterfaceC44431KwZ) c06e.removeFirst()).CCo(c38272IEf);
            }
        }
    }

    @Override // p000X.AbstractC37058Hhr
    public void A0B(FbUserSession fbUserSession) {
        this.A0Q.clear();
        this.A0L.setVisible(false, false);
        C2D2.A04(this.A02);
        Bitmap bitmap = this.A05;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    public final void A0C(FbUserSession fbUserSession, InterfaceC44431KwZ interfaceC44431KwZ) {
        C24750yX.A0G(fbUserSession, 0);
        int i = this.A04;
        if (i == -1) {
            interfaceC44431KwZ.CCQ();
            return;
        }
        if (i == 3) {
            interfaceC44431KwZ.CCo(this);
            return;
        }
        C06E c06e = this.A0Q;
        if (i != Integer.MAX_VALUE) {
            c06e.add(interfaceC44431KwZ);
        } else {
            c06e.add(interfaceC44431KwZ);
            A01();
        }
    }

    @Override // p000X.InterfaceC55717RnI
    public Bitmap APf(int i) {
        if (this.A04 == Integer.MAX_VALUE) {
            A01();
        }
        Bitmap bitmapCreateBitmap = this.A05;
        if (bitmapCreateBitmap == null || this.A06 == null) {
            int i2 = this.A0J;
            int i3 = this.A0I;
            bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            this.A05 = bitmapCreateBitmap;
            this.A06 = AbstractC36435HSq.A0S(bitmapCreateBitmap);
            setBounds(new Rect(0, 0, i2, i3));
        }
        if (AnonymousClass001.A1U(this.A0O.get())) {
            bitmapCreateBitmap.eraseColor(0);
            Canvas canvas = this.A06;
            if (canvas == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            A02(canvas, (i * 360.0f) / 10000.0f);
        }
        return bitmapCreateBitmap;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        int i = this.A04;
        if (i != 3) {
            if (i == Integer.MAX_VALUE) {
                A01();
            }
        } else {
            A02(canvas, this.A00);
            if (this.A03 || !this.A09) {
                return;
            }
            this.A03 = true;
            scheduleSelf(this.A0P, SystemClock.uptimeMillis() + 30);
        }
    }

    public final void finalize() {
        int iA03 = C0DX.A03(1462031415);
        C2D2.A04(this.A02);
        Bitmap bitmap = this.A05;
        if (bitmap != null) {
            bitmap.recycle();
        }
        C0DX.A09(1263556301, iA03);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A0I;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A0J;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        AbstractC36440HSv.A0s(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        AbstractC36440HSv.A0r(this, runnable);
    }

    public C38272IEf(Context context, Uri uri, FbUserSession fbUserSession, Integer num, String str, String str2) throws Resources.NotFoundException {
        C18Q.A0J(1, fbUserSession, context, uri, str);
        this.A0N = fbUserSession;
        this.A0B = context;
        this.A0M = uri;
        this.A04 = Integer.MAX_VALUE;
        this.A0O = new KJY();
        this.A0Q = new C06E();
        this.A0C = C273518x.A00(32821);
        this.A0D = C273518x.A00(32785);
        this.A0E = AbstractC165607oQ.A0J();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190023);
        this.A0K = dimensionPixelSize;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190177);
        this.A0A = dimensionPixelSize2;
        this.A0F = AbstractC36435HSq.A01(dimensionPixelSize - dimensionPixelSize2);
        this.A0J = dimensionPixelSize;
        this.A09 = true;
        this.A0P = new KRA(this);
        Drawable drawable = context.getDrawable(C01914.vinyl_music_sticker_vinyl_music_sticker);
        if (drawable != null) {
            Drawable drawableA00 = AbstractC125515vV.A00(drawable);
            this.A0L = drawableA00;
            drawableA00.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            if (num != null && str.length() != 0 && str2.length() != 0) {
                TextPaint textPaint = new TextPaint(1);
                textPaint.setColor(num.intValue());
                textPaint.setTextSize(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002c));
                Typeface typeface = Typeface.SANS_SERIF;
                textPaint.setTypeface(Typeface.create(typeface, 1));
                this.A08 = A00(textPaint, str);
                TextPaint textPaint2 = new TextPaint(textPaint);
                textPaint2.setTypeface(Typeface.create(typeface, 0));
                C24750yX.A0H(str2, 0, str2);
                int iA04 = AbstractC18130li.A04(str2, ',', 0);
                this.A07 = A00(textPaint2, iA04 != -1 ? C24750yX.A05(str2, 0, iA04) : str2);
                int iA03 = AbstractC165627oS.A03(context);
                int i = dimensionPixelSize + iA03;
                this.A0I = i + AbstractC36438HSt.A0B(this.A08) + context.getResources().getDimensionPixelSize(2132344911) + AbstractC36438HSt.A0B(this.A07);
                this.A0H = i;
                this.A0G = r2 + r3;
                return;
            }
            this.A0I = dimensionPixelSize;
            this.A0H = 0.0f;
            this.A0G = 0.0f;
            this.A08 = null;
            this.A07 = null;
            return;
        }
        throw AnonymousClass001.A0O();
    }
}
