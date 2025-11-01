package p000X;

/* renamed from: X.OBb */
/* loaded from: classes9.dex */
public final class RunnableC50063OBb implements Runnable {
    public static final String __redex_internal_original_name = "MessageExpirationHelper$triggerErrorLoggingTasks$1";
    public final /* synthetic */ MXJ A00;
    public final /* synthetic */ boolean A01;

    public RunnableC50063OBb(MXJ mxj, boolean z) {
        this.A00 = mxj;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MXJ mxj = this.A00;
        C37781kC c37781kC = (C37781kC) AbstractC29061Hl.A06(mxj.A00, 65700);
        boolean z = this.A01;
        L8H l8h = new L8H(mxj, 16);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("runTamTransportScheduleEphemeralMessageErrorLoggingTaskIfNeeded", C18M.A00(11));
        c1070751e.A00 = iA00;
        c1070751e.D4A(l8h);
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new Ns1(c1070751e, c37781kC, iA00, z));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }
}
