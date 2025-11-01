package p000X;

import android.graphics.RectF;
import android.opengl.Matrix;

/* loaded from: classes10.dex */
public abstract class QTA {
    public static final C8DC A00() {
        C8DB c8dbA0S = AbstractC50865Og0.A0S();
        c8dbA0S.A00(new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}), "aPosition");
        return AbstractC50865Og0.A0T(c8dbA0S, new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
    }

    public static final void A01(C53734QZx c53734QZx, float[] fArr, float[] fArr2) {
        int i;
        int i2;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        RectF rectF = c53734QZx.A0E;
        if (rectF == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Matrix.translateM(fArr, 0, rectF.left, rectF.top, 0.0f);
        RectF rectF2 = c53734QZx.A0E;
        if (rectF2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        float fWidth = rectF2.width();
        RectF rectF3 = c53734QZx.A0E;
        if (rectF3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Matrix.scaleM(fArr, 0, fWidth, rectF3.height(), 1.0f);
        if (c53734QZx.A0O) {
            if (c53734QZx.A07 % 180 != 0) {
                i = c53734QZx.A06;
                i2 = c53734QZx.A08;
            } else {
                i = c53734QZx.A08;
                i2 = c53734QZx.A06;
            }
            RectF rectF4 = c53734QZx.A0E;
            if (rectF4 == null) {
                rectF4 = C53734QZx.A0P;
            }
            float fWidth2 = (i * rectF4.width()) / (i2 * rectF4.height());
            if (c53734QZx.A0B % 180 != 0) {
                fWidth2 = 1.0f / fWidth2;
            }
            Matrix.scaleM(fArr2, 0, 1.0f, (c53734QZx.A0C / fWidth2) / c53734QZx.A0A, 1.0f);
        }
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        if (c53734QZx.A0H == C0RG.A01) {
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Matrix.rotateM(fArr, 0, c53734QZx.A0B, 0.0f, 0.0f, -1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }
}
