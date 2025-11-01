package p000X;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes11.dex */
public final class TH2 {
    public final Matrix A06 = AbstractC36435HSq.A0T();
    public RectF A04 = new RectF();
    public float A01 = 0.0f;
    public float A00 = 0.0f;
    public float A02 = 1.0f;
    public float A03 = 1.0f;
    public Matrix A05 = AbstractC36435HSq.A0T();
    public final float[] A07 = new float[9];

    public void A00(Matrix matrix, View view, boolean z) {
        Matrix matrix2 = this.A06;
        matrix2.set(matrix);
        RectF rectF = this.A04;
        float[] fArr = this.A07;
        matrix2.getValues(fArr);
        float f = fArr[2];
        float f2 = fArr[0];
        float f3 = fArr[5];
        float f4 = fArr[4];
        this.A02 = Math.min(Math.max(1.0f, f2), Float.MAX_VALUE);
        this.A03 = Math.min(Math.max(1.0f, f4), Float.MAX_VALUE);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f5 = this.A02;
        float fMin = Math.min(Math.max(f, ((-fWidth) * (f5 - 1.0f)) - 0.0f), 0.0f);
        float f6 = this.A03;
        float fMax = Math.max(Math.min(f3, (fHeight * (f6 - 1.0f)) + 0.0f), -0.0f);
        fArr[2] = fMin;
        fArr[0] = f5;
        fArr[5] = fMax;
        fArr[4] = f6;
        matrix2.setValues(fArr);
        if (z) {
            view.invalidate();
        }
        matrix.set(matrix2);
    }

    public boolean A01(float f) {
        return this.A04.left <= f + 1.0f;
    }

    public boolean A02(float f) {
        return this.A04.right >= (((float) ((int) (f * 100.0f))) / 100.0f) - 1.0f;
    }

    public boolean A03(float f) {
        RectF rectF = this.A04;
        if (rectF.top <= f) {
            return rectF.bottom >= ((float) ((int) (f * 100.0f))) / 100.0f;
        }
        return false;
    }
}
