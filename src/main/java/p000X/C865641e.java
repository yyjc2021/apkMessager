package p000X;

/* renamed from: X.41e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C865641e {
    public double A00;
    public double A01;

    public C865641e(double d, double d2) {
        this.A01 = d;
        this.A00 = d2;
    }

    public static C865641e A00() {
        return A03(140.0d, 10.0d);
    }

    public static C865641e A01() {
        return A03(40.0d, 7.0d);
    }

    public static C865641e A02(double d, double d2) {
        C865741f c865741f = new C865741f(d, d2);
        return A03(c865741f.A01, c865741f.A00);
    }

    public static C865641e A03(double d, double d2) {
        return new C865641e(((d - 30.0d) * 3.62d) + 194.0d, ((d2 - 8.0d) * 3.0d) + 25.0d);
    }
}
