package p000X;

/* renamed from: X.Csr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27333Csr {
    public final C0WC A00;
    public final C0WC A01;
    public final C0WF A02;
    public final C0WF A03;
    public final C27083Coa A04;
    public final C80113nm A05;

    public C27333Csr(String str) {
        C24750yX.A0G(str, 1);
        C80113nm c80113nmA02 = AbstractC79973nY.A02(str);
        this.A05 = c80113nmA02;
        Object objComputeIfAbsent = C27083Coa.A01.computeIfAbsent(str, new HGV(new C22373AkZ(str, 26), 3));
        C24750yX.A0F(objComputeIfAbsent);
        C27083Coa c27083Coa = (C27083Coa) objComputeIfAbsent;
        this.A04 = c27083Coa;
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A00 = c0vwA00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(null);
        this.A01 = c0vwA002;
        this.A02 = c0vwA00;
        this.A03 = c0vwA002;
        c80113nmA02.A01(C29976E3r.A01(this, 46), true);
        c27083Coa.A00 = new C22461Am1(this, 14);
    }
}
