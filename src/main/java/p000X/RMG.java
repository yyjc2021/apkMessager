package p000X;

import android.util.Log;

/* loaded from: classes10.dex */
public final class RMG implements Runnable {
    public static final String __redex_internal_original_name = "LiteCameraViewCoordinator457$startInternal$2";
    public final /* synthetic */ R4I A00;

    public RMG(R4I r4i) {
        this.A00 = r4i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R4I r4i = this.A00;
        if (C18N.A1X(C1CO.A08(), 36313587711221153L)) {
            synchronized (r4i.A0M) {
                try {
                    C02M.A05("warmupEffectServiceHostStatic", -435150087);
                    ((InterfaceC22260Aig) r4i.A0E.get()).DLS();
                    C02M.A00(1847139156);
                } catch (Throwable th) {
                    r4i.A0P = false;
                    String message = th.getMessage();
                    String stackTraceString = Log.getStackTraceString(th);
                    C24750yX.A0C(stackTraceString);
                    R4I.A08(r4i, AbstractC10760Rg.A0x("MessengerEffectLoadLibraryFailed ", message, ", stacktrace: ", stackTraceString));
                    return;
                }
            }
        }
        r4i.A0P = true;
        C02M.A05("LiteCameraViewCoordinator reapplyEffect", -1605731426);
        C0M4 c0m4 = r4i.A0E;
        ((InterfaceC22260Aig) c0m4.get()).Cl9();
        ((InterfaceC22260Aig) c0m4.get()).Bsu();
        C02M.A00(-1689099063);
    }
}
