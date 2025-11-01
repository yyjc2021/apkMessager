package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KY9 implements Runnable {
    public static final String __redex_internal_original_name = "AutoFlexAndFreemiumDialogs$2";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ L0J A01;
    public final /* synthetic */ C39296IlU A02;
    public final /* synthetic */ C41704Jm7 A03;

    public KY9(Activity activity, L0J l0j, C39296IlU c39296IlU, C41704Jm7 c41704Jm7) {
        this.A03 = c41704Jm7;
        this.A00 = activity;
        this.A01 = l0j;
        this.A02 = c39296IlU;
    }

    @Override // java.lang.Runnable
    public void run() {
        C42024Ju1 c42024Ju1 = (C42024Ju1) this.A03.A09.get();
        Activity activity = this.A00;
        L0J l0j = this.A01;
        C39296IlU c39296IlU = this.A02;
        c42024Ju1.A08 = AbstractC93734aB.A1C(activity);
        c42024Ju1.A01 = l0j;
        c42024Ju1.A06 = null;
        boolean zA1X = C18N.A1X(C18N.A0N(c42024Ju1.A0F), 36315748079053066L);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(activity);
        if (zA1X) {
            C42024Ju1.A01(activity, fbUserSessionA0N, c42024Ju1, "autoflex_paid_to_free_interstitial");
            return;
        }
        if (C18N.A1X(C1CO.A03(), 72339726145030750L)) {
            C42024Ju1.A03(c39296IlU, true);
            c42024Ju1.A02.A01(activity, null, l0j, c39296IlU, null, "autoflex_paid_to_free_interstitial", true);
        } else {
            C42024Ju1.A03(c39296IlU, false);
            C42024Ju1.A02(activity, l0j, c39296IlU, c42024Ju1, null, "autoflex_paid_to_free_interstitial", false);
            c39296IlU.BiQ("dialog_nt_fetch_start");
            ((TG1) c42024Ju1.A0G.get()).A01(fbUserSessionA0N, new KIU(activity, fbUserSessionA0N, c39296IlU, c42024Ju1), "upsell_dialog_flow");
        }
    }
}
