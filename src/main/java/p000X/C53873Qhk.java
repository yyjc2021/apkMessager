package p000X;

/* renamed from: X.Qhk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53873Qhk {
    public final RZA A00;
    public final C53420QGl A01;
    public final C53420QGl A02;
    public final C53420QGl A03;
    public final C53420QGl A04;
    public final C53420QGl A05;
    public final C53420QGl A06;
    public final C53420QGl A07;
    public final C53420QGl A08;
    public final C53420QGl A09;

    public C53873Qhk(RZA rza) {
        this.A00 = rza;
        RZ7 rz7 = rza.A01;
        this.A05 = A00(rz7, 9);
        this.A01 = A00(rz7, 5);
        RZB rzb = rza.A02;
        this.A02 = A00(rzb, 6);
        this.A03 = A00(rzb, 7);
        this.A04 = A00(rzb, 8);
        this.A09 = A00(rzb, 13);
        RZC rzc = rza.A03;
        this.A06 = A00(rzc, 10);
        this.A07 = A00(rzc, 11);
        this.A08 = A00(rzc, 12);
    }

    public static C53420QGl A00(Object obj, int i) {
        return new C53420QGl(new C51283OpI(obj, i));
    }

    public C53873Qhk() {
        this(new RZA(null, null, null, null, null, 15));
    }
}
