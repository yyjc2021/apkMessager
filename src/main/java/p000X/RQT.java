package p000X;

import android.util.Log;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes10.dex */
public final class RQT implements Runnable {
    public static final String __redex_internal_original_name = "CoordinatorHelper$reapplyEffectAsync$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C52831PuA A01;

    public RQT(FbUserSession fbUserSession, C52831PuA c52831PuA) {
        this.A01 = c52831PuA;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C52831PuA c52831PuA = this.A01;
        boolean z = false;
        synchronized (c52831PuA.A05) {
            if (C18N.A1X(C1CO.A08(), 36313587711221153L)) {
                try {
                    C02M.A05("warmupEffectServiceHostStatic", 1395533877);
                    c52831PuA.A02.DLS();
                    C02M.A00(721916412);
                    z = true;
                    c52831PuA.A06 = true;
                } catch (Throwable th) {
                    c52831PuA.A06 = false;
                    String message = th.getMessage();
                    C24750yX.A0C(Log.getStackTraceString(th));
                    c52831PuA.A00(AbstractC10760Rg.A0Z("MessengerEffectLoadLibraryFailed ", message));
                }
            } else {
                z = true;
                c52831PuA.A06 = true;
            }
        }
        if (z) {
            C02M.A05("LiteCameraViewCoordinator reapplyEffect", 2072264980);
            InterfaceC22260Aig interfaceC22260Aig = c52831PuA.A02;
            interfaceC22260Aig.Cl9();
            interfaceC22260Aig.Bsu();
            C02M.A00(211378900);
        }
    }
}
