package p000X;

/* loaded from: classes8.dex */
public final class KXI implements Runnable {
    public static final String __redex_internal_original_name = "BKBloksComponentsAndroidGboardContentExtensionBinderUtil$bind$1$onContentCommitted$1";
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ HTZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ String A03;

    public KXI(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP, String str) {
        this.A01 = htz;
        this.A02 = interfaceC44543KyP;
        this.A03 = str;
        this.A00 = c118825ig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HTZ htz = this.A01;
        InterfaceC44543KyP interfaceC44543KyP = this.A02;
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A02(this.A03);
        AbstractC36766Hcw.A01(htz, this.A00, C36443HSz.A00(c36443HSz), interfaceC44543KyP);
    }
}
