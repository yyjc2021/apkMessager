package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;

/* renamed from: X.55X, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C55X implements InterfaceC76143eZ, C45K {
    public static final Set A06 = AnonymousClass001.A0y(new String[]{"zero_fup_interstitial", "freemium_fup_interstitial", "freemium_non_dismissible_fup_interstitial"});
    public final C0M4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;

    public C55X() {
        C271818c c271818cA00 = C271818c.A00(98397);
        this.A01 = c271818cA00;
        this.A03 = C271818c.A00(16691);
        this.A00 = AbstractC93744aC.A0H();
        this.A02 = AbstractC93744aC.A0F();
        this.A05 = C271918d.A00(69206);
        this.A04 = C271818c.A00(115155);
        ((AbstractC90794Lp) c271818cA00.get()).A0K(this);
    }

    public static void A00(C55X c55x, long j) {
        C48c c48cA0V = C18P.A0V(c55x.A02);
        c48cA0V.CkB(C18N.A0T(((C28991He) c55x.A05.get()).A0S), j);
        c48cA0V.commit();
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        AbstractC93744aC.A17(context);
        A00(this, z ? C18P.A0D(this.A00) + (C18N.A0B(C1CO.A08(), 36592751999779913L) * 60000) : Long.MAX_VALUE);
    }

    @Override // p000X.InterfaceC76143eZ
    public void onBeforeDialtoneStateChanged(boolean z) {
    }

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        C0M4 c0m4 = this.A01;
        Activity activityA0C = AbstractC93754aD.A0C(c0m4);
        if (activityA0C != null) {
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
            if (enumC57432hl.equals(EnumC57432hl.FULL_BALANCE) || !AbstractC93734aB.A0S(c0m4).A0R()) {
                return;
            }
            C0M4 c0m42 = this.A03;
            if (!AbstractC93734aB.A0t(c0m42).A05(C18M.A00(93)) || AbstractC93734aB.A0t(c0m42).A07(A06) || !C18N.A1X(C1CO.A08(), 36311277023005663L) || C18N.A0Q(this.A02).AxM(C18N.A0T(((C28991He) this.A05.get()).A0S), Long.MAX_VALUE) > C18P.A0D(this.A00)) {
                return;
            }
            try {
                activityA0C.runOnUiThread(new KY7(activityA0C, fbUserSessionA0N, new K9P(this), this));
            } catch (Exception e) {
                C18960nH.A0H("PeriodicZeroBalanceUpsellController", "Failed to show ZBDUpsellReminderDialog %s", e);
            }
        }
    }
}
