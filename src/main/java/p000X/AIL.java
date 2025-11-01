package p000X;

/* loaded from: classes5.dex */
public final class AIL implements InterfaceC162937jd {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC161547hI A01;
    public final /* synthetic */ C209029wc A02;

    public AIL(InterfaceC161547hI interfaceC161547hI, C209029wc c209029wc, int i) {
        this.A02 = c209029wc;
        this.A01 = interfaceC161547hI;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC162937jd
    public final void Ca2() {
        C37781kC c37781kC = (C37781kC) C273418w.A0D(this.A02.A01);
        Object obj = this.A01;
        long j = ((ECS) obj).mResultSet.getLong(this.A00, 0);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, 0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rA0P);
        int iA02 = AbstractC62092re.A02(c1070751e, "runTamClientThreadBannerRecordImpression");
        boolean zCtE = interfaceExecutorC879147rA0P.CtE(new C59119TiW(c1070751e, c37781kC, iA02, 12, j));
        if (!zCtE) {
            c1070751e.A08();
        }
        C18N.A1U(zCtE, iA02);
    }
}
