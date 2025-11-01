package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: X.7xv */
/* loaded from: classes5.dex */
public final class C170637xv extends Drawable implements C85K, InterfaceC21911AcV {
    public LinearGradient A00;
    public int[] A02;
    public final C144736pJ A06;
    public final String A07;
    public final Paint A04 = new Paint();
    public final Matrix A03 = new Matrix();
    public C9HO A01 = new C9HO(0, 0, 0);
    public final C170657xx A05 = new C170657xx(this);

    public C170637xv(C144736pJ c144736pJ, String str) {
        this.A06 = c144736pJ;
        this.A07 = str;
    }

    public static final void A00(C170637xv c170637xv) {
        float f = c170637xv.A01.A01;
        int[] iArr = c170637xv.A02;
        if (iArr == null) {
            C24750yX.A0O("gradientColors");
            throw C0RU.createAndThrow();
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, f, iArr, (float[]) null, Shader.TileMode.CLAMP);
        c170637xv.A00 = linearGradient;
        c170637xv.A04.setShader(linearGradient);
    }

    public static final void A01(C170637xv c170637xv, C9HO c9ho) {
        C9HO c9ho2 = c170637xv.A01;
        int i = c9ho2.A01;
        int i2 = c9ho2.A00;
        c170637xv.A01 = c9ho;
        if (c9ho.A01 != i) {
            A00(c170637xv);
        }
        if (c9ho.A00 == i2 && c9ho.A02 == i2) {
            return;
        }
        Matrix matrix = c170637xv.A03;
        matrix.setTranslate(0.0f, -c170637xv.A01.A02);
        LinearGradient linearGradient = c170637xv.A00;
        if (linearGradient == null) {
            C24750yX.A0O("linearGradient");
            throw C0RU.createAndThrow();
        }
        linearGradient.setLocalMatrix(matrix);
        c170637xv.invalidateSelf();
    }

    @Override // p000X.C85K
    public void Bpd() {
        C144736pJ c144736pJ = this.A06;
        String str = this.A07;
        C170657xx c170657xx = this.A05;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(c170657xx, 1);
        Number number = (Number) c144736pJ.A00.get(str);
        c144736pJ.A05.Cjv(str, new C170757y8(c170657xx, number != null ? number.intValue() : -1));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        canvas.drawRect(getBounds(), this.A04);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        Matrix matrix = this.A03;
        matrix.setTranslate(0.0f, -this.A01.A02);
        LinearGradient linearGradient = this.A00;
        if (linearGradient == null) {
            C24750yX.A0O("linearGradient");
            throw C0RU.createAndThrow();
        }
        linearGradient.setLocalMatrix(matrix);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A04.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
