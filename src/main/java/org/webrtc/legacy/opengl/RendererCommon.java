package org.webrtc.legacy.opengl;

import android.graphics.Point;
import android.opengl.Matrix;
import p000X.AbstractC36435HSq;
import p000X.AbstractC50863Ofy;

/* loaded from: classes10.dex */
public class RendererCommon {
    public static final float BALANCED_VISIBLE_FRACTION = 0.5625f;

    public interface GlDrawer {
        void drawOes(int i, float[] fArr, int i2, int i3, int i4, int i5);

        void drawRgb(int i, float[] fArr, int i2, int i3, int i4, int i5);

        void drawYuv(int[] iArr, float[] fArr, int i, int i2, int i3, int i4);

        void release();
    }

    /* loaded from: classes11.dex */
    public interface RendererEvents {
        void onFirstFrameRendered();

        void onFrameResolutionChanged(int i, int i2, int i3);
    }

    /* loaded from: classes5.dex */
    public enum ScalingType {
        SCALE_ASPECT_FIT,
        SCALE_ASPECT_FILL,
        SCALE_ASPECT_BALANCED
    }

    public static void adjustOrigin(float[] fArr) {
        float f = fArr[12] - ((fArr[0] + fArr[4]) * 0.5f);
        fArr[12] = f;
        float f2 = fArr[13] - ((fArr[1] + fArr[5]) * 0.5f);
        fArr[13] = f2;
        fArr[12] = f + 0.5f;
        fArr[13] = f2 + 0.5f;
    }

    public static float convertScalingTypeToVisibleFraction(ScalingType scalingType) {
        int iOrdinal = scalingType.ordinal();
        if (iOrdinal == 0) {
            return 1.0f;
        }
        if (iOrdinal == 1) {
            return 0.0f;
        }
        if (iOrdinal == 2) {
            return 0.5625f;
        }
        throw AbstractC50863Ofy.A0f();
    }

    public static Point getDisplaySize(float f, float f2, int i, int i2) {
        return (f == 0.0f || f2 == 0.0f) ? new Point(i, i2) : new Point(Math.min(i, AbstractC36435HSq.A0A(i2 / f, f2)), Math.min(i2, AbstractC50863Ofy.A03(i / f, f2)));
    }

    public static float[] getLayoutMatrix(boolean z, float f, float f2) {
        float f3;
        float f4;
        if (f2 > f) {
            f4 = f / f2;
            f3 = 1.0f;
        } else {
            f3 = f2 / f;
            f4 = 1.0f;
        }
        if (z) {
            f3 *= -1.0f;
        }
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        Matrix.setIdentityM(fArrA1Y, 0);
        Matrix.scaleM(fArrA1Y, 0, f3, f4, 1.0f);
        adjustOrigin(fArrA1Y);
        return fArrA1Y;
    }

    public static final float[] horizontalFlipMatrix() {
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = -1.0f;
        fArrA1Y[1] = 0.0f;
        fArrA1Y[2] = 0.0f;
        fArrA1Y[3] = 0.0f;
        fArrA1Y[4] = 0.0f;
        fArrA1Y[5] = 1.0f;
        fArrA1Y[6] = 0.0f;
        fArrA1Y[7] = 0.0f;
        fArrA1Y[8] = 0.0f;
        fArrA1Y[9] = 0.0f;
        fArrA1Y[10] = 1.0f;
        fArrA1Y[11] = 0.0f;
        fArrA1Y[12] = 1.0f;
        fArrA1Y[13] = 0.0f;
        fArrA1Y[14] = 0.0f;
        fArrA1Y[15] = 1.0f;
        return fArrA1Y;
    }

    public static final float[] identityMatrix() {
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = 1.0f;
        fArrA1Y[1] = 0.0f;
        fArrA1Y[2] = 0.0f;
        fArrA1Y[3] = 0.0f;
        fArrA1Y[4] = 0.0f;
        fArrA1Y[5] = 1.0f;
        fArrA1Y[6] = 0.0f;
        fArrA1Y[7] = 0.0f;
        fArrA1Y[8] = 0.0f;
        fArrA1Y[9] = 0.0f;
        fArrA1Y[10] = 1.0f;
        fArrA1Y[11] = 0.0f;
        fArrA1Y[12] = 0.0f;
        fArrA1Y[13] = 0.0f;
        fArrA1Y[14] = 0.0f;
        fArrA1Y[15] = 1.0f;
        return fArrA1Y;
    }

    public static float[] multiplyMatrices(float[] fArr, float[] fArr2) {
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        Matrix.multiplyMM(fArrA1Y, 0, fArr, 0, fArr2, 0);
        return fArrA1Y;
    }

    public static float[] rotateTextureMatrix(float[] fArr, float f) {
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        Matrix.setRotateM(fArrA1Y, 0, f, 0.0f, 0.0f, 1.0f);
        adjustOrigin(fArrA1Y);
        return multiplyMatrices(fArr, fArrA1Y);
    }

    public static final float[] verticalFlipMatrix() {
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = 1.0f;
        fArrA1Y[1] = 0.0f;
        fArrA1Y[2] = 0.0f;
        fArrA1Y[3] = 0.0f;
        fArrA1Y[4] = 0.0f;
        fArrA1Y[5] = -1.0f;
        fArrA1Y[6] = 0.0f;
        fArrA1Y[7] = 0.0f;
        fArrA1Y[8] = 0.0f;
        fArrA1Y[9] = 0.0f;
        fArrA1Y[10] = 1.0f;
        fArrA1Y[11] = 0.0f;
        fArrA1Y[12] = 0.0f;
        fArrA1Y[13] = 1.0f;
        fArrA1Y[14] = 0.0f;
        fArrA1Y[15] = 1.0f;
        return fArrA1Y;
    }

    public static Point getDisplaySize(ScalingType scalingType, float f, int i, int i2) {
        return getDisplaySize(convertScalingTypeToVisibleFraction(scalingType), f, i, i2);
    }
}
