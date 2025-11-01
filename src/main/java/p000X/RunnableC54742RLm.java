package p000X;

/* renamed from: X.RLm */
/* loaded from: classes10.dex */
public final class RunnableC54742RLm implements Runnable {
    public static final String __redex_internal_original_name = "PhotoPostCaptureControllerImpl$restartRendering$1$1";
    public final /* synthetic */ OxR A00;

    public RunnableC54742RLm(OxR oxR) {
        this.A00 = oxR;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OxR oxR = this.A00;
        oxR.A0D = true;
        if (oxR.A0A) {
            oxR.A03.A06.Cpx();
        } else {
            oxR.A0B = true;
        }
        InterfaceC55934Rsl interfaceC55934Rsl = oxR.A07;
        if (interfaceC55934Rsl == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC55934Rsl.C6u();
    }
}
