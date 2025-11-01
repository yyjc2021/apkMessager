package p000X;

/* loaded from: classes10.dex */
public final class RM9 implements Runnable {
    public static final String __redex_internal_original_name = "LiteCameraViewCoordinator$initMediaCaptureSink$getMediaCaptureSinkRunnable$1";
    public final /* synthetic */ R4H A00;

    public RM9(R4H r4h) {
        this.A00 = r4h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R4H r4h = this.A00;
        InterfaceC22235AiE interfaceC22235AiEA04 = C8BY.A04(r4h.A0F);
        r4h.A0G = interfaceC22235AiEA04;
        if (interfaceC22235AiEA04 != null) {
            interfaceC22235AiEA04.setCamera(r4h.A07);
        }
    }
}
