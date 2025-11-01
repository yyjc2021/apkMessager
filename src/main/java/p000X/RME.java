package p000X;

/* loaded from: classes10.dex */
public final class RME implements Runnable {
    public static final String __redex_internal_original_name = "LiteCameraViewCoordinator457$initMediaCaptureSink$getMediaCaptureSinkRunnable$1";
    public final /* synthetic */ R4I A00;

    public RME(R4I r4i) {
        this.A00 = r4i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R4I r4i = this.A00;
        InterfaceC22235AiE interfaceC22235AiEA04 = C8BY.A04(r4i.A0J);
        r4i.A0K = interfaceC22235AiEA04;
        if (interfaceC22235AiEA04 != null) {
            interfaceC22235AiEA04.setCamera(r4i);
        }
        InterfaceC22235AiE interfaceC22235AiE = r4i.A0K;
        if (interfaceC22235AiE != null) {
            interfaceC22235AiE.D0J(new RYD(r4i, 2));
        }
    }
}
