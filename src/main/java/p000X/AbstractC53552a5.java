package p000X;

/* renamed from: X.2a5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC53552a5 {
    public static final float A00(double d, double d2, double d3) {
        if (d < 0.0d) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (d2 < 0.0d) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (d3 >= 0.0d) {
            return (float) Math.abs(Math.toDegrees(Math.acos(((Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d)) - Math.pow(d, 2.0d)) / ((2.0d * d2) * d3))));
        }
        throw AnonymousClass001.A0P("Check failed.");
    }
}
