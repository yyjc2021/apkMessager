package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.IEi */
/* loaded from: classes8.dex */
public final class C38275IEi extends AbstractC37058Hhr implements CallerContextable {
    public static final String __redex_internal_original_name = "InspirationHomebaseMusicStickerDrawable";
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public int A06;
    public String A07;
    public String A08;
    public final float A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final int A0L;
    public final int A0M;
    public final Context A0N;
    public final Paint A0O;
    public final Paint A0P;
    public final Path A0Q;
    public final Rect A0R;
    public final Rect A0S;
    public final Rect A0T;
    public final Rect A0U;
    public final Drawable A0V;
    public final Drawable A0W;
    public final GradientDrawable A0X;
    public final C2D2 A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final int A0c;
    public final int A0d;
    public final int A0e;
    public final Paint A0f;
    public final String A0g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [X.5Pv, X.HU0] */
    public C38275IEi(Context context, C2D2 c2d2, String str, String str2, boolean z, boolean z2, boolean z3) {
        EnumC41571rt enumC41571rt;
        BitmapDrawable bitmapDrawable;
        C24750yX.A0G(context, 1);
        C24750yX.A0G(str, 4);
        C24750yX.A0G(str2, 5);
        this.A0N = context;
        this.A0a = z;
        this.A0Z = z2;
        this.A08 = str;
        this.A07 = str2;
        this.A0b = z3;
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        this.A0U = rectA0Y;
        Rect rectA0Y2 = AbstractC36435HSq.A0Y();
        this.A0S = rectA0Y2;
        Rect rectA0Y3 = AbstractC36435HSq.A0Y();
        this.A0T = rectA0Y3;
        this.A0R = AbstractC36435HSq.A0Y();
        this.A0Q = AbstractC36435HSq.A0W();
        this.A06 = z3 ? 18 : 0;
        int color = context.getColor(C01872._name_removed__res_0x7f1801ce);
        int color2 = context.getColor(C01872._name_removed__res_0x7f180187);
        int color3 = context.getColor(C01872._name_removed__res_0x7f180260);
        String str3 = this.A0Z ? "\u1f174" : "";
        this.A0g = str3;
        this.A0L = A00(this, z3 ? C01882._name_removed__res_0x7f190031 : C01882._name_removed__res_0x7f19007e);
        this.A0J = A00(this, C01882._name_removed__res_0x7f190030);
        this.A0F = A00(this, 2132344837);
        this.A0I = A00(this, C01882._name_removed__res_0x7f19000d);
        this.A0D = A00(this, C01882._name_removed__res_0x7f190030);
        this.A0C = z2 ? A00(this, 2132344832) : 0;
        this.A0M = A00(this, C01882._name_removed__res_0x7f190058);
        this.A0K = A00(this, C01882._name_removed__res_0x7f190058);
        this.A0H = A00(this, C01882._name_removed__res_0x7f190058);
        this.A0d = A00(this, 2132344911);
        this.A0e = A00(this, C01882._name_removed__res_0x7f190008);
        this.A0c = context.getColor(C01872._name_removed__res_0x7f18026d);
        this.A0E = A00(this, 2132344911);
        this.A0G = A00(this, C01882._name_removed__res_0x7f190037);
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setTypeface(z3 ? Typeface.DEFAULT_BOLD : Typeface.createFromAsset(context.getAssets(), "fonts/FacebookNarrow_A_Rg.ttf"));
        paintA0U.setAntiAlias(true);
        paintA0U.setTextAlign(z ? Paint.Align.RIGHT : Paint.Align.LEFT);
        Paint paint = new Paint(paintA0U);
        paint.setTextSize(this.A0L);
        paint.setColor(color);
        this.A0P = paint;
        Paint paint2 = new Paint(paintA0U);
        paint2.setTextSize(this.A0D);
        paint2.setColor(color2);
        this.A0f = paint2;
        Paint paint3 = new Paint(paintA0U);
        paint3.setTextSize(this.A0J);
        paint3.setColor(color3);
        this.A0O = paint3;
        String str4 = this.A08;
        paint.getTextBounds(str4, 0, AbstractC22358AkJ.A06(str4), rectA0Y);
        paint2.getTextBounds(str3, 0, str3.length(), rectA0Y2);
        String str5 = this.A07;
        paint3.getTextBounds(str5, 0, AbstractC22358AkJ.A06(str5), rectA0Y3);
        Drawable drawableA01 = ((C45801zo) C272118f.A01(67699)).A01(C01892.fb_ic_music_filled_12, color3);
        if (drawableA01 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A0W = drawableA01;
        this.A0B = A00(this, z3 ? C01882._name_removed__res_0x7f19002d : C01882._name_removed__res_0x7f1900d7);
        this.A0A = A00(this, z3 ? C01882._name_removed__res_0x7f19002d : C01882._name_removed__res_0x7f1900d7);
        float fA00 = A00(this, C01882._name_removed__res_0x7f190004);
        this.A09 = fA00;
        int iWidth = this.A0S.width() + this.A0C;
        Rect rect = this.A0U;
        int iWidth2 = rect.width() + iWidth;
        int i = this.A0I * 2;
        int i2 = iWidth2 + i;
        int i3 = this.A0B;
        if (i2 > i3) {
            int iA08 = AbstractC36435HSq.A08(rect.width(), (i3 - iWidth) - i);
            String str6 = this.A08;
            Paint paint4 = this.A0P;
            String strA0M = AbstractC10760Rg.A0M(C24750yX.A05(str6, 0, paint4.breakText(str6, true, iA08, null) - 1), '\u2026');
            paint4.getTextBounds(strA0M, 0, AbstractC22358AkJ.A06(strA0M), rect);
            this.A08 = strA0M;
        }
        int i4 = this.A0F + this.A0E;
        Rect rect2 = this.A0T;
        int iWidth3 = rect2.width() + i4;
        int i5 = this.A0I * 2;
        int i6 = iWidth3 + i5;
        int i7 = this.A0B;
        if (i6 > i7) {
            int iA082 = AbstractC36435HSq.A08(rect2.width(), (i7 - i4) - i5);
            String str7 = this.A07;
            Paint paint5 = this.A0O;
            String strA0M2 = AbstractC10760Rg.A0M(C24750yX.A05(str7, 0, paint5.breakText(str7, true, iA082, null) - 1), '\u2026');
            paint5.getTextBounds(strA0M2, 0, AbstractC22358AkJ.A06(strA0M2), rect2);
            this.A07 = strA0M2;
        }
        int[] iArr = new int[2];
        if (z3) {
            enumC41571rt = EnumC41571rt.A07;
            iArr[0] = C41601rw.A02.A01(context);
        } else {
            iArr[0] = context.getColor(C01872._name_removed__res_0x7f180274);
            enumC41571rt = EnumC41571rt.A29;
        }
        iArr[1] = AbstractC22353AkE.A03(context, enumC41571rt);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
        this.A0X = gradientDrawable;
        gradientDrawable.setCornerRadius(fA00);
        C2D2 c2d2A07 = c2d2.A07();
        this.A0Y = c2d2A07;
        Resources resources = context.getResources();
        Bitmap bitmap = (Bitmap) c2d2A07.A09();
        if (z3) {
            ?? c112675Pv = new C112675Pv(resources, bitmap, null, false);
            float[] fArr = new float[8];
            AbstractC22353AkE.A1W(fArr, fA00, 0, 1, 2);
            AbstractC22353AkE.A1W(fArr, fA00, 3, 4, 5);
            fArr[6] = fA00;
            fArr[7] = fA00;
            c112675Pv.D3o(fArr);
            bitmapDrawable = c112675Pv;
        } else {
            bitmapDrawable = new BitmapDrawable(resources, bitmap);
        }
        this.A0V = bitmapDrawable;
    }

    public static int A00(C38275IEi c38275IEi, int i) {
        return c38275IEi.A0N.getResources().getDimensionPixelSize(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Paint paintA0T = AbstractC36437HSs.A0T();
        paintA0T.setColor(0);
        paintA0T.setShadowLayer(this.A0d, 0.0f, this.A0e, this.A0c);
        GradientDrawable gradientDrawable = this.A0X;
        RectF rectFA0b = AbstractC36435HSq.A0b(gradientDrawable.getBounds().left, gradientDrawable.getBounds().top, gradientDrawable.getBounds().right, gradientDrawable.getBounds().bottom);
        float f = this.A09;
        canvas.drawRoundRect(rectFA0b, f, f, paintA0T);
        canvas.clipPath(this.A0Q);
        gradientDrawable.draw(canvas);
        this.A0V.draw(canvas);
        canvas.drawText(this.A08, this.A04, this.A05, this.A0P);
        if (this.A0Z) {
            canvas.drawText(this.A0g, this.A00, this.A01, this.A0f);
        }
        this.A0W.draw(canvas);
        canvas.drawText(this.A07, this.A02, this.A03, this.A0O);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A0A + this.A0M + this.A0U.height() + this.A0K + this.A0T.height() + this.A0H;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A0B;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        int i;
        int i2;
        int i3;
        C24750yX.A0G(rect, 0);
        GradientDrawable gradientDrawable = this.A0X;
        gradientDrawable.setBounds(rect.left, rect.top, rect.right, rect.bottom);
        Rect rectA0J = AbstractC36436HSr.A0J(gradientDrawable);
        boolean z = this.A0b;
        Rect rect2 = this.A0R;
        int i4 = rectA0J.left;
        if (z) {
            int i5 = this.A06;
            i4 += i5;
            int i6 = rectA0J.top;
            i = i6 + i5;
            i2 = rectA0J.right - i5;
            i3 = i6 + this.A0A;
        } else {
            i = rectA0J.top;
            i2 = rectA0J.right;
            i3 = i + this.A0A;
        }
        rect2.set(i4, i, i2, i3);
        this.A0V.setBounds(rect2);
        boolean z2 = this.A0a;
        float f = z2 ? -1.0f : 1.0f;
        int i7 = this.A0F;
        int i8 = this.A0E;
        int i9 = i7 + i8;
        float fA03 = rect2.left + (AbstractC36435HSq.A03(rect2) / 2.0f);
        Rect rect3 = this.A0U;
        this.A04 = (fA03 - ((AbstractC36435HSq.A03(rect3) * f) / 2.0f)) - ((AbstractC36435HSq.A03(this.A0S) * f) / 2.0f);
        this.A02 = ((rect2.left + (AbstractC36435HSq.A03(rect2) / 2.0f)) - ((AbstractC36435HSq.A03(this.A0T) * f) / 2.0f)) + ((i9 * f) / 2.0f);
        float fHeight = rect2.bottom + rect3.height() + this.A0M;
        this.A05 = fHeight;
        this.A03 = fHeight + this.A0K + r11.height();
        if (this.A0Z) {
            this.A00 = this.A04 + (AbstractC36435HSq.A03(rect3) * f) + (f * this.A0C);
            this.A01 = rect2.bottom + r7 + r8.height();
        }
        float f2 = this.A02;
        if (!z2) {
            i8 = -i9;
        }
        int i10 = (int) (f2 + i8);
        int i11 = ((int) this.A05) + this.A0G;
        this.A0W.setBounds(i10, i11, i10 + i7, i7 + i11);
        RectF rectF = new RectF(gradientDrawable.getBounds());
        Path path = this.A0Q;
        float f3 = this.A09;
        path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
    }
}
