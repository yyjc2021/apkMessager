package p000X;

/* renamed from: X.OCo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50102OCo implements Runnable {
    public static final String __redex_internal_original_name = "FBMediaUploader$1$1$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ C49342NmS A01;

    public RunnableC50102OCo(C49342NmS c49342NmS, float f) {
        this.A01 = c49342NmS;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public void run() {
        OG3 og3 = (OG3) this.A01.A00;
        InterfaceC44543KyP interfaceC44543KyP = og3.A03;
        if (interfaceC44543KyP != null) {
            AbstractC36680HbT.A00(og3.A00, AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), Float.valueOf(this.A00)), interfaceC44543KyP);
        }
    }
}
