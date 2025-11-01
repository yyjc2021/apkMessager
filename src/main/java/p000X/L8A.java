package p000X;

import com.facebook.conditionalworker.ConditionalWorkerJobScheduler;

/* loaded from: classes9.dex */
public final class L8A implements Runnable {
    public static final String __redex_internal_original_name = "ConditionalWorkerRunJobLogic$1";
    public final /* synthetic */ InterfaceC50450OTf A00;
    public final /* synthetic */ L89 A01;

    public L8A(InterfaceC50450OTf interfaceC50450OTf, L89 l89) {
        this.A01 = l89;
        this.A00 = interfaceC50450OTf;
    }

    @Override // java.lang.Runnable
    public void run() {
        L89 l89 = this.A01;
        InterfaceC50450OTf interfaceC50450OTf = this.A00;
        ((C105974yX) l89.A02.get()).A08(l89.A01, "job_scheduler");
        interfaceC50450OTf.CAi(false);
        ((ConditionalWorkerJobScheduler) l89.A03.get()).A01();
    }
}
