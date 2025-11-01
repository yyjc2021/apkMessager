package p000X;

import android.graphics.PointF;

/* renamed from: X.Jc5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41096Jc5 {
    public static final float A00(float f) {
        while (true) {
            float fA01 = ((float) AbstractC08010Dg.A01.A01(-0.2d, 0.2d)) + f;
            if (Float.valueOf(fA01) != null && fA01 >= 0.15f && fA01 <= 0.65f) {
                return fA01;
            }
        }
    }

    public static final PointF A01(PointF pointF) {
        while (true) {
            float f = pointF.x;
            AbstractC08010Dg abstractC08010Dg = AbstractC08010Dg.A01;
            PointF pointFA0X = AbstractC36435HSq.A0X(f + ((float) abstractC08010Dg.A01(-0.3d, 0.3d)), pointF.y + ((float) abstractC08010Dg.A01(-0.3d, 0.3d)));
            float f2 = pointFA0X.x;
            if (0.1f <= f2 && f2 <= 0.9f) {
                float f3 = pointFA0X.y;
                if (0.2f <= f3 && f3 <= 0.8f) {
                    return pointFA0X;
                }
            }
        }
    }
}
