package p000X;

/* loaded from: classes9.dex */
public final class OAA implements Runnable {
    public static final String __redex_internal_original_name = "ServicesMediaUploader$1$1$4";
    public final /* synthetic */ C49342NmS A00;
    public final /* synthetic */ String A01;

    public OAA(C49342NmS c49342NmS, String str) {
        this.A00 = c49342NmS;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        RunnableC50184OFs runnableC50184OFs = (RunnableC50184OFs) this.A00.A00;
        InterfaceC44543KyP interfaceC44543KyP = runnableC50184OFs.A05;
        if (interfaceC44543KyP != null) {
            AbstractC36680HbT.A00(runnableC50184OFs.A01, AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), this.A01), interfaceC44543KyP);
        }
    }
}
