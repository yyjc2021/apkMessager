package p000X;

/* loaded from: classes8.dex */
public final class KXH implements Runnable {
    public static final String __redex_internal_original_name = "BodyParametricSliderPreviewUnit$addSliderListener$listener$1$onStopTrackingTouch$1";
    public final /* synthetic */ C39353Ina A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ HTZ A02;
    public final /* synthetic */ InterfaceC44543KyP A03;

    public KXH(C39353Ina c39353Ina, C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP) {
        this.A00 = c39353Ina;
        this.A03 = interfaceC44543KyP;
        this.A02 = htz;
        this.A01 = c118825ig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC44543KyP interfaceC44543KyP = this.A03;
        HTZ htz = this.A02;
        C118825ig c118825ig = this.A01;
        if (interfaceC44543KyP != null) {
            AbstractC36766Hcw.A03(htz, c118825ig, AbstractC22355AkG.A0k(c118825ig), interfaceC44543KyP);
        }
    }
}
