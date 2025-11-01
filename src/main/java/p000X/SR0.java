package p000X;

/* loaded from: classes11.dex */
public final class SR0 extends TBL {
    public static C58534TMe A02;
    public double A00;
    public double A01;

    static {
        SR0 sr0 = new SR0();
        sr0.A00 = 0.0d;
        sr0.A01 = 0.0d;
        C58534TMe c58534TMeA00 = C58534TMe.A00(sr0, 64);
        A02 = c58534TMeA00;
        c58534TMeA00.A00 = 0.5f;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MPPointD, x: ");
        sbA0k.append(this.A00);
        sbA0k.append(", y: ");
        sbA0k.append(this.A01);
        return sbA0k.toString();
    }
}
