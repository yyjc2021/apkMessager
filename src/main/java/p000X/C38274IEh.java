package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.R$drawable.C01925;

/* renamed from: X.IEh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38274IEh extends AbstractC37058Hhr implements Drawable.Callback, CallerContextable {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public Path A0D;
    public Path A0E;
    public Drawable A0F;
    public boolean A0G;
    public boolean A0H;
    public int A0I;
    public Typeface A0J;
    public String A0K;
    public final float A0L;
    public final int A0M;
    public final int A0N;
    public final int A0O;
    public final int A0P;
    public final int A0Q;
    public final int A0R;
    public final int A0S;
    public final int A0T;
    public final int A0U;
    public final int A0V;
    public final int A0W;
    public final Context A0X;
    public final Rect A0Y;
    public final Rect A0Z;
    public final Rect A0a;
    public final Rect A0b;
    public final Drawable A0c;
    public final Drawable A0d;
    public final Drawable A0e;
    public final GradientDrawable A0f;
    public final boolean A0g;
    public final boolean A0h;
    public final float A0i;
    public final int A0j;
    public final Paint A0k;
    public final Paint A0l;
    public final Paint A0m;
    public final Typeface A0n;
    public final InterfaceC164837mq A0o;
    public final String A0p;
    public final String A0q;
    public final boolean A0r;
    public final boolean A0s;
    public static final String __redex_internal_original_name = "InspirationMusicStickerDrawable";
    public static final CallerContext A0t = CallerContext.A0B(__redex_internal_original_name);

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0064. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01bb A[PHI: r1 r4
      0x01bb: PHI (r1v56 int) = (r1v52 int), (r1v59 int) binds: [B:53:0x01b9, B:47:0x0182] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r4v19 int) = (r4v15 int), (r4v20 int) binds: [B:53:0x01b9, B:47:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01bf A[PHI: r1 r4
      0x01bf: PHI (r1v53 int) = (r1v52 int), (r1v59 int), (r1v59 int) binds: [B:53:0x01b9, B:46:0x0180, B:47:0x0182] A[DONT_GENERATE, DONT_INLINE]
      0x01bf: PHI (r4v16 int) = (r4v15 int), (r4v20 int), (r4v20 int) binds: [B:53:0x01b9, B:46:0x0180, B:47:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C38274IEh(Context context, Typeface typeface, Uri uri, InterfaceC164837mq interfaceC164837mq, InterfaceC60151UAv interfaceC60151UAv, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        int iA01;
        int i2;
        int i3;
        int i4;
        int i5;
        Typeface typeface2;
        int i6;
        int i7;
        Drawable drawable;
        int iA09;
        Typeface typeface3 = typeface;
        C24750yX.A0G(context, 1);
        AbstractC93754aD.A1M(str, str2);
        this.A0X = context;
        this.A0h = z;
        this.A0g = z2;
        this.A0K = str;
        this.A0q = str2;
        this.A0n = typeface3;
        this.A0s = z4;
        this.A0r = z5;
        this.A0o = interfaceC164837mq;
        this.A0b = AbstractC36435HSq.A0Y();
        this.A0Z = AbstractC36435HSq.A0Y();
        this.A0a = AbstractC36435HSq.A0Y();
        this.A0Y = AbstractC36435HSq.A0Y();
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "fonts/FacebookNarrow_A_Rg.ttf");
        C24750yX.A0C(typefaceCreateFromAsset);
        this.A0J = typefaceCreateFromAsset;
        if (i == 0) {
            this.A0G = false;
            iA01 = A01(context, this, C01872._name_removed__res_0x7f18026e);
            i2 = C01872._name_removed__res_0x7f180270;
            this.A0B = context.getColor(i2);
            i3 = C01882._name_removed__res_0x7f190144;
            this.A09 = AbstractC36437HSs.A09(this.A0X, i3);
        } else {
            if (i == 1) {
                this.A0G = false;
                iA01 = context.getColor(C01872._name_removed__res_0x7f18000c);
                i6 = C01872._name_removed__res_0x7f180003;
                this.A0C = context.getColor(C01872._name_removed__res_0x7f180003);
            } else if (i == 2) {
                this.A0G = true;
                iA01 = context.getColor(C01872._name_removed__res_0x7f180225);
                this.A0C = context.getColor(C01872._name_removed__res_0x7f180003);
                i6 = C01872._name_removed__res_0x7f180187;
            } else if (i != 4) {
                switch (i) {
                    case 51:
                        this.A0G = false;
                        iA01 = A01(context, this, C01872._name_removed__res_0x7f1801df);
                        A02(context, this, C01872._name_removed__res_0x7f180270);
                        i7 = C01892.cultural_moments___music_img_cm_leaf_musicsticker_spring;
                        drawable = context.getDrawable(i7);
                        if (drawable != null) {
                            drawable.setCallback(this);
                        }
                        this.A0F = drawable;
                        iA09 = AbstractC36437HSs.A09(this.A0X, 2132344832);
                        this.A0I = iA09;
                        if (z4) {
                            iA09 = 0;
                        }
                        this.A06 = iA09;
                        break;
                    case 52:
                        this.A0G = false;
                        iA01 = A01(context, this, C01872._name_removed__res_0x7f1801ed);
                        A02(context, this, C01872._name_removed__res_0x7f180270);
                        i7 = C01892.cultural_moments___music_img_cm_paw_musicsticker_pet_day;
                        drawable = context.getDrawable(i7);
                        if (drawable != null) {
                        }
                        this.A0F = drawable;
                        iA09 = AbstractC36437HSs.A09(this.A0X, 2132344832);
                        this.A0I = iA09;
                        if (z4) {
                        }
                        this.A06 = iA09;
                        break;
                    case 53:
                        this.A0G = false;
                        iA01 = context.getColor(C01872._name_removed__res_0x7f1801eb);
                        this.A0C = context.getColor(C01872._name_removed__res_0x7f180003);
                        this.A08 = context.getColor(C01872._name_removed__res_0x7f180003);
                        A02(context, this, C01872._name_removed__res_0x7f1801ed);
                        Drawable drawable2 = context.getDrawable(C01914.f3572xe3dc8bb7);
                        if (drawable2 != null) {
                            drawable2.setCallback(this);
                        }
                        this.A0F = drawable2;
                        iA09 = AbstractC36437HSs.A09(this.A0X, 2132344832);
                        int i8 = z4 ? 0 : iA09;
                        this.A0I = i8;
                        this.A06 = iA09;
                        break;
                    case 54:
                        this.A0G = false;
                        iA01 = context.getColor(C01872._name_removed__res_0x7f1801e0);
                        this.A0C = context.getColor(C01872._name_removed__res_0x7f180003);
                        this.A08 = context.getColor(C01872._name_removed__res_0x7f180003);
                        A02(context, this, C01872._name_removed__res_0x7f1801ed);
                        Drawable drawable3 = context.getDrawable(C01925.cultural_moments_2025_cultural_moments_mothersday_flowericon);
                        if (drawable3 != null) {
                            drawable3.setCallback(this);
                        }
                        this.A0F = drawable3;
                        iA09 = AbstractC36437HSs.A09(this.A0X, 2132344832);
                        if (!z4 || !z5) {
                        }
                        this.A0I = i8;
                        this.A06 = iA09;
                        break;
                }
            } else {
                this.A0G = false;
                iA01 = A01(context, this, C01872._name_removed__res_0x7f18026e);
                this.A0B = context.getColor(C01872._name_removed__res_0x7f180270);
                i3 = C01882._name_removed__res_0x7f190145;
                this.A09 = AbstractC36437HSs.A09(this.A0X, i3);
            }
            this.A08 = context.getColor(i6);
            i2 = C01872._name_removed__res_0x7f180271;
            this.A0B = context.getColor(i2);
            i3 = C01882._name_removed__res_0x7f190144;
            this.A09 = AbstractC36437HSs.A09(this.A0X, i3);
        }
        if (z4) {
            i4 = z5 ? 12 : 0;
        }
        this.A07 = i4;
        this.A0K = this.A0K;
        this.A0p = this.A0g ? " \u1f174" : "";
        this.A0S = AbstractC36437HSs.A09(this.A0X, 2132344837);
        this.A0U = AbstractC36437HSs.A09(this.A0X, C01882._name_removed__res_0x7f19001b);
        this.A0T = AbstractC36437HSs.A09(this.A0X, 2132344911);
        this.A0P = AbstractC36437HSs.A09(this.A0X, C01882._name_removed__res_0x7f190030);
        this.A0O = z2 ? AbstractC36437HSs.A09(this.A0X, C01882._name_removed__res_0x7f190008) : 0;
        if (z4) {
            i5 = z5 ? C01882._name_removed__res_0x7f190004 : C01882._name_removed__res_0x7f19002c;
        }
        this.A0L = AbstractC36437HSs.A09(this.A0X, i5);
        this.A0i = AbstractC36437HSs.A09(this.A0X, C01882._name_removed__res_0x7f190004);
        this.A0W = AbstractC36437HSs.A09(this.A0X, z4 ? C01882._name_removed__res_0x7f190017 : C01882._name_removed__res_0x7f1900ab);
        this.A0R = AbstractC36437HSs.A09(this.A0X, C01882._name_removed__res_0x7f190002);
        this.A0V = AbstractC36437HSs.A09(this.A0X, z4 ? C01882._name_removed__res_0x7f190038 : C01882._name_removed__res_0x7f1900b9);
        this.A0Q = AbstractC36437HSs.A09(this.A0X, C01882._name_removed__res_0x7f190143);
        this.A0N = AbstractC36437HSs.A09(this.A0X, C01882._name_removed__res_0x7f190142);
        if (z4) {
            typeface2 = Typeface.DEFAULT_BOLD;
            C24750yX.A0F(typeface2);
        } else {
            typeface2 = this.A0J;
        }
        this.A0J = typeface2;
        Paint paintA0U = AbstractC36435HSq.A0U();
        if (typeface == null) {
            try {
                typeface3 = this.A0J;
            } catch (Throwable th) {
                InterfaceC09250Jq interfaceC09250JqA01 = ((C51155Ol7) C272118f.A01(99493)).A01("fb_narrow_font_not_found", __redex_internal_original_name);
                if (interfaceC09250JqA01 != null) {
                    interfaceC09250JqA01.CxF(th);
                    interfaceC09250JqA01.report();
                }
            }
        }
        paintA0U.setTypeface(typeface3);
        paintA0U.setAntiAlias(true);
        paintA0U.setTextAlign(this.A0h ? Paint.Align.RIGHT : Paint.Align.LEFT);
        Paint paint = new Paint(paintA0U);
        paint.setTextSize(this.A0W);
        paint.setColor(this.A0C);
        this.A0m = paint;
        Paint paint2 = new Paint(paintA0U);
        paint2.setTextSize(this.A0P);
        paint2.setColor(this.A08);
        this.A0k = paint2;
        Paint paint3 = new Paint(paintA0U);
        paint3.setTextSize(this.A0V);
        paint3.setColor(this.A0B);
        this.A0l = paint3;
        String str3 = this.A0K;
        paint.getTextBounds(str3, 0, AbstractC22358AkJ.A06(str3), this.A0b);
        String str4 = this.A0p;
        paint2.getTextBounds(str4, 0, AbstractC22358AkJ.A06(str4), this.A0Z);
        String str5 = this.A0q;
        paint3.getTextBounds(str5, 0, AbstractC22358AkJ.A06(str5), this.A0a);
        Drawable drawableA01 = ((C45801zo) C272118f.A01(67699)).A01(C01892.fb_ic_music_filled_12, this.A0B);
        if (drawableA01 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A0e = drawableA01;
        int iWidth = this.A0Z.width() + this.A0O;
        int i9 = this.A0R + this.A0S + this.A0U;
        Rect rect = this.A0b;
        int iA0E = AbstractC36435HSq.A0E(this.A0a.width() + this.A0Q, this.A0T, rect.width() + iWidth) + i9;
        int i10 = this.A09;
        if (iA0E > i10) {
            this.A0H = true;
            if (this.A0g) {
                this.A0A = Math.min(rect.width(), (i10 - iWidth) - i9);
            }
        }
        this.A0j = AbstractC36435HSq.A08(iA0E, i10) + this.A06;
        this.A0M = this.A0R + this.A0I;
        if (this.A0g && this.A0H) {
            String strA05 = C24750yX.A05(this.A0K, 0, paint.breakText(this.A0K, true, this.A0A, null));
            this.A0K = strA05;
            paint.getTextBounds(strA05, 0, strA05.length(), this.A0b);
        }
        this.A0c = new C64X(this.A0L, iA01);
        this.A0f = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{16777215 & iA01, iA01});
        C53G c53gA0Q = AbstractC165627oS.A0Q();
        c53gA0Q.A07(C45801zo.A03.A02(C18N.A0F(this.A0X), C01892.fb_ic_music_filled_20, C01872._name_removed__res_0x7f180211));
        if (this.A0s && this.A0r) {
            AbstractC165607oQ.A1J(c53gA0Q, this.A0i);
        }
        Drawable drawableAK9 = C1075053c.A01().AK9(null);
        C24750yX.A0K(drawableAK9, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
        if (uri != null) {
            InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uri, null);
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (!mobileConfigUnsafeContext.Ac4(36317706592334642L)) {
                int i11 = this.A0R;
                ((HTF) c53gA0Q).A07 = new C78303kQ(i11, i11, 2048.0f, 0.6666667f);
            }
            C1075053c.A01().ATM(null, null, null, (C7n7) drawableAK9, C1075053c.A03().A04(C18N.A0F(this.A0X), AbstractC22352AkD.A0G(c53gA0Q), interfaceC162197iLA01), this.A0o, mobileConfigUnsafeContext.Ac4(36317706593252152L) ? interfaceC60151UAv : null, A0t);
        }
        if (z3) {
            drawableAK9.setCallback(this);
        }
        this.A0d = drawableAK9;
    }

    private final int A00() {
        return AbstractC36437HSs.A09(this.A0X, C01882._name_removed__res_0x7f190144);
    }

    public static int A01(Context context, C38274IEh c38274IEh, int i) {
        int color = context.getColor(i);
        c38274IEh.A0C = context.getColor(C01872._name_removed__res_0x7f180272);
        c38274IEh.A08 = context.getColor(C01872._name_removed__res_0x7f180187);
        return color;
    }

    public static void A02(Context context, C38274IEh c38274IEh, int i) {
        c38274IEh.A0B = context.getColor(i);
        c38274IEh.A09 = c38274IEh.A00();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        AbstractC36437HSs.A1C(canvas);
        Path path = this.A0E;
        if (path == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        canvas.clipPath(path);
        this.A0c.draw(canvas);
        canvas.save();
        if (this.A0G) {
            Path path2 = this.A0D;
            if (path2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            canvas.clipPath(path2);
        }
        this.A0d.draw(canvas);
        canvas.restore();
        canvas.drawText(this.A0K, this.A04, this.A05, this.A0m);
        canvas.drawText(this.A0p, this.A00, this.A01, this.A0k);
        this.A0e.draw(canvas);
        canvas.drawText(this.A0q, this.A02, this.A03, this.A0l);
        if (this.A0j == this.A09) {
            this.A0f.draw(canvas);
        }
        canvas.restore();
        Drawable drawable = this.A0F;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A0M;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A0j;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        C24750yX.A0G(rect, 0);
        int i8 = rect.left;
        int i9 = rect.top + this.A0I;
        int i10 = rect.right;
        int i11 = this.A06;
        Rect rectA0Z = AbstractC36435HSq.A0Z(i8, i9, i10 - i11, rect.bottom);
        Rect rectA0Z2 = rectA0Z;
        Drawable drawable = this.A0c;
        boolean z = this.A0h;
        if (z) {
            rectA0Z2 = AbstractC36435HSq.A0Z(rectA0Z.left + i11, rectA0Z.top, rectA0Z.right + i11, rectA0Z.bottom);
        }
        drawable.setBounds(rectA0Z2);
        Rect rect2 = this.A0Y;
        if (z) {
            int i12 = rectA0Z.right;
            i4 = this.A0R;
            i = this.A07;
            i2 = (i12 - i4) + i11 + i;
            i3 = rectA0Z.top + i;
            i5 = (i12 + i11) - i;
            i6 = rectA0Z.bottom;
        } else {
            int i13 = rectA0Z.left;
            i = this.A07;
            i2 = i13 + i;
            int i14 = rectA0Z.top;
            i3 = i14 + i;
            i4 = this.A0R;
            i5 = (i13 + i4) - i;
            i6 = i14 + i4;
        }
        rect2.set(i2, i3, i5, i6 - i);
        this.A0d.setBounds(rect2);
        if (z) {
            float f2 = (rectA0Z.right - this.A0U) - i4;
            this.A04 = f2;
            this.A00 = this.A0H ? rectA0Z.left + this.A0O + this.A0Z.width() + this.A0S : ((f2 - AbstractC36435HSq.A03(this.A0b)) - AbstractC36435HSq.A03(this.A0Z)) + this.A0S;
            float f3 = this.A04;
            i7 = this.A0Q;
            f = (f3 - i7) - this.A0T;
        } else {
            float f4 = rect2.right + this.A0S;
            this.A04 = f4;
            this.A00 = this.A0H ? ((drawable.getBounds().right - this.A0U) - this.A0O) - this.A0Z.width() : f4 + AbstractC36435HSq.A03(this.A0b) + this.A0O;
            float f5 = this.A04;
            i7 = this.A0Q;
            f = f5 + i7 + this.A0T;
        }
        this.A02 = f;
        float fA01 = rectA0Z.top + AbstractC36435HSq.A01(this.A0M);
        this.A05 = fA01;
        this.A01 = fA01 - (this.A0b.height() / 4.0f);
        float fHeight = this.A05 + this.A0N + this.A0a.height();
        this.A03 = fHeight;
        int i15 = (int) this.A04;
        int i16 = ((int) fHeight) - i7;
        this.A0e.setBounds(i15, i16, i15 + i7, i7 + i16);
        Drawable drawable2 = this.A0F;
        if (drawable2 != null) {
            int iA09 = AbstractC36437HSs.A09(this.A0X, C01882._name_removed__res_0x7f19000e);
            if (z) {
                drawable2.setBounds(0, 0, iA09, iA09);
            } else {
                int i17 = rectA0Z.right;
                drawable2.setBounds((i17 - iA09) + i11, 0, i17 + i11, iA09);
            }
        }
        GradientDrawable gradientDrawable = this.A0f;
        int i18 = rectA0Z.right;
        gradientDrawable.setBounds(i18 - (this.A0U * 2), rectA0Z.top, i18, rectA0Z.bottom);
        this.A0E = AbstractC36435HSq.A0W();
        RectF rectF = new RectF(drawable.getBounds());
        Path path = this.A0E;
        if (path == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        float f6 = this.A0L;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f6, f6, direction);
        if (this.A0G) {
            this.A0D = AbstractC36435HSq.A0W();
            RectF rectF2 = new RectF(rect2);
            Path path2 = this.A0D;
            if (path2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            path2.addRoundRect(rectF2, f6, f6, direction);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        AbstractC36440HSv.A0s(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        AbstractC36440HSv.A0r(this, runnable);
    }
}
