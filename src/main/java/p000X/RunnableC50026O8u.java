package p000X;

/* renamed from: X.O8u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50026O8u implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverDialogOverlapHandler$updateOverlappingDialogQueue$2";
    public final /* synthetic */ C48322MzG A00;

    public RunnableC50026O8u(C48322MzG c48322MzG) {
        this.A00 = c48322MzG;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC50479OUq interfaceC50479OUq;
        MRN mrn = (MRN) this.A00.A01.peek();
        if (mrn == null || (interfaceC50479OUq = mrn.A00) == null) {
            return;
        }
        interfaceC50479OUq.Cgw();
    }
}
