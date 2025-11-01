package p000X;

/* loaded from: classes10.dex */
public final class RNL implements Runnable {
    public static final String __redex_internal_original_name = "SelfieCapturePresenter$onFacePositionUpdate$2";
    public final /* synthetic */ R2L A00;

    public RNL(R2L r2l) {
        this.A00 = r2l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R2L r2l = this.A00;
        if (!r2l.A08()) {
            r2l.A03++;
            R2L.A01(r2l);
        }
        InterfaceC55915RsI interfaceC55915RsIA00 = R2L.A00(r2l);
        if (interfaceC55915RsIA00 != null) {
            interfaceC55915RsIA00.CWK(r2l.A04());
        }
        HandlerC51359Orf handlerC51359Orf = r2l.A0I;
        if (handlerC51359Orf != null) {
            handlerC51359Orf.A03 = true;
        }
    }
}
