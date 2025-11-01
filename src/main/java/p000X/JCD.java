package p000X;

import android.graphics.PointF;

/* loaded from: classes8.dex */
public abstract class JCD {
    public static final PointF A00(float f, float f2, float f3, float f4, float f5) {
        double radians = Math.toRadians(f5);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d = f - f3;
        double d2 = f2 - f4;
        return AbstractC36435HSq.A0X((float) (((d * dCos) - (d2 * dSin)) + f3), (float) ((d * dSin) + (d2 * dCos) + f4));
    }
}
