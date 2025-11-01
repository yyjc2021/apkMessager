package p000X;

/* loaded from: classes10.dex */
public final class RNG implements Runnable {
    public static final String __redex_internal_original_name = "NoFaceTrackerChallenge$challengeStepsIteration$1$1";
    public final /* synthetic */ C53481QJg A00;

    public RNG(C53481QJg c53481QJg) {
        this.A00 = c53481QJg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C53481QJg c53481QJg = this.A00;
        R2L r2l = c53481QJg.A02;
        if (!r2l.A08()) {
            r2l.A03++;
            R2L.A01(r2l);
        }
        InterfaceC55915RsI interfaceC55915RsIA00 = R2L.A00(r2l);
        if (interfaceC55915RsIA00 != null) {
            interfaceC55915RsIA00.CWK(r2l.A04());
        }
        C53481QJg.A00(c53481QJg);
    }
}
