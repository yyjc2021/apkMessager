package p000X;

/* loaded from: classes10.dex */
public final class RPk implements Runnable {
    public static final String __redex_internal_original_name = "GnvNavChecker$onManualNavigation$1";
    public final /* synthetic */ QIX A00;
    public final /* synthetic */ C52697Prp A01;

    public RPk(QIX qix, C52697Prp c52697Prp) {
        this.A01 = c52697Prp;
        this.A00 = qix;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C52697Prp c52697Prp = this.A01;
        InterfaceC56195Rxv interfaceC56195Rxv = c52697Prp.A06;
        if (interfaceC56195Rxv != null) {
            QIX qix = this.A00;
            C54649RGs c54649RGs = c52697Prp.A03;
            if (c54649RGs == null || !c54649RGs.A00(qix)) {
                return;
            }
            c52697Prp.A04.A00(interfaceC56195Rxv, c54649RGs, c52697Prp.A07, (c52697Prp.A05.now() - ((C54647RGq) interfaceC56195Rxv).A02) / 1000.0d, c52697Prp.A02.A04);
            c52697Prp.A07.clear();
            c52697Prp.A08.clear();
            c52697Prp.A00.removeCallbacksAndMessages(null);
        }
    }
}
