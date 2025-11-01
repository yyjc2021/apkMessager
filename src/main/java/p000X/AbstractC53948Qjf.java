package p000X;

import android.graphics.RectF;
import android.opengl.Matrix;

/* renamed from: X.Qjf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53948Qjf {
    public static final void A00(RectF rectF, float[] fArr) {
        C24750yX.A0G(fArr, 0);
        Matrix.translateM(fArr, 0, rectF.left, rectF.top, 0.0f);
        Matrix.scaleM(fArr, 0, rectF.width(), rectF.height(), 1.0f);
    }

    public static final void A01(float[] fArr) {
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }

    public static final void A02(float[] fArr) {
        C24750yX.A0G(fArr, 0);
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }

    public static final void A03(float[] fArr, float f) {
        C24750yX.A0G(fArr, 0);
        if (f != 0.0f) {
            Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
            Matrix.rotateM(fArr, 0, f, 0.0f, 0.0f, 1.0f);
            Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
        }
    }
}
