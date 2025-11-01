package p000X;

/* renamed from: X.Dhb */
/* loaded from: classes6.dex */
public final class RunnableC28838Dhb implements Runnable {
    public static final String __redex_internal_original_name = "AiHomeAutoplayCoordinator$switchAutoplayTo$1";
    public final /* synthetic */ DAK A00;
    public final /* synthetic */ KQA A01;
    public final /* synthetic */ C27320Csa A02;

    public RunnableC28838Dhb(DAK dak, KQA kqa, C27320Csa c27320Csa) {
        this.A00 = dak;
        this.A02 = c27320Csa;
        this.A01 = kqa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DAK dak = this.A00;
        if (dak.A02 && dak.A01 == null) {
            C27320Csa c27320Csa = this.A02;
            c27320Csa.A02.A04(C18N.A0g());
            c27320Csa.A01.A01();
            KQA kqa = this.A01;
            dak.A01 = kqa;
            D5U d5u = dak.A00;
            dak.A00 = D5U.A00(kqa, null, d5u.A02, d5u.A03);
        }
    }
}
