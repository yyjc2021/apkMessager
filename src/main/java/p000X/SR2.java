package p000X;

/* loaded from: classes11.dex */
public final class SR2 extends TBL {
    public static C58534TMe A02;
    public float A00;
    public float A01;

    static {
        SR2 sr2 = new SR2();
        sr2.A00 = 0.0f;
        sr2.A01 = 0.0f;
        C58534TMe c58534TMeA00 = C58534TMe.A00(sr2, 32);
        A02 = c58534TMeA00;
        c58534TMeA00.A00 = 0.5f;
    }

    public static SR2 A00(float f, float f2) {
        SR2 sr2 = (SR2) A02.A02();
        sr2.A00 = f;
        sr2.A01 = f2;
        return sr2;
    }
}
