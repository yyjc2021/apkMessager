package p000X;

/* loaded from: classes9.dex */
public final class OA9 implements Runnable {
    public static final String __redex_internal_original_name = "ServicesMediaUploader$1$1$2";
    public final /* synthetic */ C52312PkR A00;
    public final /* synthetic */ C49342NmS A01;

    public OA9(C52312PkR c52312PkR, C49342NmS c49342NmS) {
        this.A01 = c49342NmS;
        this.A00 = c52312PkR;
    }

    @Override // java.lang.Runnable
    public void run() {
        RunnableC50184OFs runnableC50184OFs = (RunnableC50184OFs) this.A01.A00;
        InterfaceC44543KyP interfaceC44543KyP = runnableC50184OFs.A03;
        if (interfaceC44543KyP != null) {
            AbstractC36680HbT.A00(runnableC50184OFs.A01, AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), this.A00.getMessage()), interfaceC44543KyP);
        }
    }
}
