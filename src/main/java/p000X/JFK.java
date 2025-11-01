package p000X;

/* loaded from: classes8.dex */
public abstract class JFK {
    public static double A00(double d, double d2, double d3, double d4, double d5) {
        double d6 = d3 - d2;
        double d7 = d5 - d4;
        return (d6 == 0.0d || d7 == 0.0d) ? d4 : d4 + (((d - d2) / d6) * d7);
    }
}
