package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes11.dex */
public final class TNN {
    public TH2 A04;
    public Matrix A02 = AbstractC36435HSq.A0T();
    public Matrix A01 = AbstractC36435HSq.A0T();
    public float[] A06 = new float[1];
    public Matrix A03 = AbstractC36435HSq.A0T();
    public float[] A05 = new float[2];
    public Matrix A00 = AbstractC36435HSq.A0T();
    public Matrix A07 = AbstractC36435HSq.A0T();

    public TNN(TH2 th2) {
        this.A04 = th2;
    }

    public static void A00(Canvas canvas, Path path, SQn sQn, TNN tnn) {
        path.close();
        tnn.A04(path);
        int i = (sQn.A03 & 16777215) | (sQn.A02 << 24);
        int i2 = TUO.A00;
        int iSave = canvas.save();
        canvas.clipPath(path);
        canvas.drawColor(i);
        canvas.restoreToCount(iSave);
    }

    public SR0 A01(float f, float f2) {
        float[] fArr = this.A05;
        fArr[0] = f;
        fArr[1] = f2;
        A06(fArr);
        double d = fArr[0];
        double d2 = fArr[1];
        SR0 sr0 = (SR0) SR0.A02.A02();
        sr0.A00 = d;
        sr0.A01 = d2;
        return sr0;
    }

    public SR0 A02(float f, float f2) {
        SR0 sr0 = (SR0) SR0.A02.A02();
        sr0.A00 = 0.0d;
        sr0.A01 = 0.0d;
        A05(sr0, f, f2);
        return sr0;
    }

    public void A03(float f, float f2, float f3, float f4) {
        RectF rectF = this.A04.A04;
        float fWidth = rectF.width() / f2;
        float fHeight = rectF.height() / f3;
        if (Float.isInfinite(fWidth)) {
            fWidth = 0.0f;
        }
        if (Float.isInfinite(fHeight)) {
            fHeight = 0.0f;
        }
        Matrix matrix = this.A02;
        matrix.reset();
        matrix.postTranslate(-f, -f4);
        matrix.postScale(fWidth, -fHeight);
    }

    public void A04(Path path) {
        path.transform(this.A02);
        path.transform(this.A04.A06);
        path.transform(this.A01);
    }

    public void A05(SR0 sr0, float f, float f2) {
        float[] fArr = this.A05;
        fArr[0] = f;
        fArr[1] = f2;
        Matrix matrix = this.A03;
        matrix.reset();
        this.A01.invert(matrix);
        matrix.mapPoints(fArr);
        this.A04.A06.invert(matrix);
        matrix.mapPoints(fArr);
        this.A02.invert(matrix);
        matrix.mapPoints(fArr);
        sr0.A00 = fArr[0];
        sr0.A01 = fArr[1];
    }

    public void A06(float[] fArr) {
        this.A02.mapPoints(fArr);
        this.A04.A06.mapPoints(fArr);
        this.A01.mapPoints(fArr);
    }
}
