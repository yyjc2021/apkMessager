package p000X;

/* loaded from: classes9.dex */
public final class O79 implements Runnable {
    public static final String __redex_internal_original_name = "ServicesMediaUploader$1$1$5";
    public final /* synthetic */ C49342NmS A00;

    public O79(C49342NmS c49342NmS) {
        this.A00 = c49342NmS;
    }

    @Override // java.lang.Runnable
    public void run() {
        RunnableC50184OFs runnableC50184OFs = (RunnableC50184OFs) this.A00.A00;
        InterfaceC44543KyP interfaceC44543KyP = runnableC50184OFs.A03;
        if (interfaceC44543KyP != null) {
            AbstractC36680HbT.A00(runnableC50184OFs.A01, AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), "Failed to parse the response"), interfaceC44543KyP);
        }
    }
}
