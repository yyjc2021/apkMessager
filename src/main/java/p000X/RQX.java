package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.location.foreground.ForegroundLocationFrameworkController;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class RQX implements Runnable {
    public static final String __redex_internal_original_name = "ForegroundLocationFrameworkController$onAppForeground$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ForegroundLocationFrameworkController A01;

    public RQX(FbUserSession fbUserSession, ForegroundLocationFrameworkController foregroundLocationFrameworkController) {
        this.A01 = foregroundLocationFrameworkController;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ForegroundLocationFrameworkController foregroundLocationFrameworkController = this.A01;
            FbUserSession fbUserSession = this.A00;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (mobileConfigUnsafeContext.Ac4(36310671430255750L)) {
                C0M4 c0m4 = foregroundLocationFrameworkController.A0E.A00;
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
                C28051Cd c28051Cd = QD7.A00;
                long jAxM = fbSharedPreferences.AxM(c28051Cd, 0L);
                long seconds = TimeUnit.MILLISECONDS.toSeconds(C273418w.A00(foregroundLocationFrameworkController.A09));
                if (seconds - jAxM >= mobileConfigUnsafeContext.AxI(36592146407031345L)) {
                    C48c c48cA0U = C18P.A0U(c0m4);
                    c48cA0U.CkB(c28051Cd, seconds);
                    c48cA0U.commit();
                    ((C48369N0m) C273418w.A0D(foregroundLocationFrameworkController.A0A)).A01(fbUserSession, AbstractC47175Mdf.A00(((C99214kJ) C273418w.A0D(foregroundLocationFrameworkController.A0C)).A02(C0RG.A0C, false)));
                }
            }
        } catch (Exception unused) {
        }
    }
}
