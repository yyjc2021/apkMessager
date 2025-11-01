package p000X;

import android.graphics.PointF;

/* loaded from: classes8.dex */
public abstract class JER {
    public static final PointF A00(PointF pointF, PointF pointF2, double d) {
        double radians = Math.toRadians(d);
        float f = pointF.x;
        float f2 = pointF2.x;
        double d2 = f - f2;
        float f3 = pointF.y;
        float f4 = pointF2.y;
        double d3 = f3 - f4;
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        return AbstractC36435HSq.A0X(((float) ((dCos * d2) - (dSin * d3))) + f2, ((float) ((d2 * dSin) + (d3 * dCos))) + f4);
    }
}
