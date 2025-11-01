package p000X;

import android.app.Activity;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.zero.zerobalance.p122ui.AutoflexOptinInterstitial;

/* loaded from: classes8.dex */
public final class KYA implements Runnable {
    public static final String __redex_internal_original_name = "AutoFlexAndFreemiumDialogs$5";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Activity A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C41704Jm7 A03;

    public KYA(Activity activity, FbUserSession fbUserSession, C41704Jm7 c41704Jm7, int i) {
        this.A03 = c41704Jm7;
        this.A02 = fbUserSession;
        this.A01 = activity;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean zA1X;
        long j;
        C41704Jm7 c41704Jm7 = this.A03;
        ((C40943JYy) c41704Jm7.A02.get()).A02("optin_dialog_attempted");
        Activity activity = this.A01;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C0M4 c0m4 = c41704Jm7.A05;
        if ("ZeroAutoFlexOptin".equals(C39300Ile.A00(activity, C18N.A0Q(c0m4)).A0C)) {
            j = 36310632780923851L;
        } else {
            if (!"ZeroOlympusOptin".equals(C39300Ile.A00(activity, C18N.A0Q(c0m4)).A0C)) {
                zA1X = false;
                C39300Ile.A00(activity, C18N.A0Q(c0m4));
                if (zA1X) {
                    Intent intentA0E = C18N.A0E(activity, AutoflexOptinInterstitial.class);
                    int i = this.A00;
                    intentA0E.putExtra("optin_qpl_instance_key", i);
                    C18N.A0V(c41704Jm7.A06).markerPoint(238954909, i, "native_optin_flow");
                    AbstractC22359AkK.A16(activity, intentA0E);
                    return;
                }
                FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
                InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
                C48c c48cEdit = fbSharedPreferencesA0W.edit();
                c48cEdit.CkB(C18N.A0T(C18O.A0N().A04), interfaceC17960lNA09.now());
                c48cEdit.commit();
                C18N.A0V(c41704Jm7.A06).markerPoint(238954909, this.A00, "bloks_optin_flow");
                c41704Jm7.A07.get();
                activity.getApplicationContext();
                return;
            }
            j = 36310632781185998L;
        }
        zA1X = C18N.A1X(interfaceC90164IoA08, j);
        C39300Ile.A00(activity, C18N.A0Q(c0m4));
        if (zA1X) {
        }
    }
}
