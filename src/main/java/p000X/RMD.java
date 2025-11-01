package p000X;

import com.facebook.wearable.common.comms.hera.host.camera.HeraMessengerLiteCameraCoordinator;

/* loaded from: classes10.dex */
public final class RMD implements Runnable {
    public static final String __redex_internal_original_name = "LiteCameraViewCoordinator457$destroy$1";
    public final /* synthetic */ R4I A00;

    public RMD(R4I r4i) {
        this.A00 = r4i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R4I r4i = this.A00;
        if (AbstractC50864Ofz.A05(r4i.A05) == 0) {
            R4I.A02(r4i);
            InterfaceC22235AiE interfaceC22235AiE = r4i.A0K;
            if (interfaceC22235AiE != null) {
                interfaceC22235AiE.setCamera(null);
            }
            InterfaceC22235AiE interfaceC22235AiE2 = r4i.A0K;
            if (interfaceC22235AiE2 != null) {
                interfaceC22235AiE2.D0J(null);
            }
            R4I.A00(r4i).destroy();
            C272118f.A01(66143);
            if (R4I.A09(r4i)) {
                HeraMessengerLiteCameraCoordinator.INSTANCE.onLiteCameraDestroyed(r4i.A07);
            }
        }
    }
}
