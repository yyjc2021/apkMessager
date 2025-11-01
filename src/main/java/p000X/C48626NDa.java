package p000X;

/* renamed from: X.NDa */
/* loaded from: classes9.dex */
public final class C48626NDa {
    public static final String A05 = C24750yX.A03(C48626NDa.class);
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C0K4 A04;

    public static final void A00(C48626NDa c48626NDa) {
        try {
            String strA0T = ((C47P) C273418w.A0D(c48626NDa.A01)).A0T(c48626NDa.A04.getValue());
            C48c c48cA0A = C273418w.A0A(c48626NDa.A02);
            c48cA0A.CkF(C18N.A0T(((C58452jb) C273418w.A0D(c48626NDa.A03)).A01), strA0T);
            c48cA0A.commitImmediately();
        } catch (AbstractC79203mA e) {
            C273418w.A06(c48626NDa.A00).softReport(A05, "Failed to serialize blocked triggers", e);
        }
    }
}
