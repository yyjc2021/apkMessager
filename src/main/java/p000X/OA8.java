package p000X;

/* loaded from: classes9.dex */
public final class OA8 implements Runnable {
    public static final String __redex_internal_original_name = "ServicesMediaUploader$1$1$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ C49342NmS A01;

    public OA8(C49342NmS c49342NmS, float f) {
        this.A01 = c49342NmS;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public void run() {
        RunnableC50184OFs runnableC50184OFs = (RunnableC50184OFs) this.A01.A00;
        InterfaceC44543KyP interfaceC44543KyP = runnableC50184OFs.A04;
        if (interfaceC44543KyP != null) {
            AbstractC36680HbT.A00(runnableC50184OFs.A01, AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), Float.valueOf(this.A00)), interfaceC44543KyP);
        }
    }
}
