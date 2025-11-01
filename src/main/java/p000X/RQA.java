package p000X;

/* loaded from: classes10.dex */
public final class RQA implements Runnable {
    public static final String __redex_internal_original_name = "AREngineHelper$removeEffect$1";
    public final /* synthetic */ QRD A00;
    public final /* synthetic */ InterfaceC55820RqG A01;

    public RQA(QRD qrd, InterfaceC55820RqG interfaceC55820RqG) {
        this.A00 = qrd;
        this.A01 = interfaceC55820RqG;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC55821RqH interfaceC55821RqH = this.A00.A09;
        if (interfaceC55821RqH != null) {
            interfaceC55821RqH.CPH(this.A01);
        }
    }
}
