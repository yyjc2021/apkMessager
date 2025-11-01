package p000X;

import com.facebook.common.util.StringLocaleUtil;
import com.facebook.common.util.TriState;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.NEv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48656NEv {
    public static final C28051Cd A02 = C18O.A0K(AbstractC28041Cc.A06, "sim_number_consents/");
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = C273518x.A00(16661);

    public final boolean A00(String str, String str2) {
        C24750yX.A0G(str, 0);
        C28051Cd c28051CdA0K = C18O.A0K(A02.A06(AbstractC10760Rg.A0M(String.valueOf(str.hashCode()), '/')), str2);
        C0M4 c0m4 = this.A01.A00;
        TriState triStateAcA = ((FbSharedPreferences) c0m4.get()).AcA(c28051CdA0K);
        ((C35261ff) C273418w.A0D(this.A00)).A00(StringLocaleUtil.A00("%s.%s", "tnc_sim_api_enforcement_v3.consent_state", triStateAcA));
        if (str2.equals("UNKNOWN_PURPOSE") && triStateAcA == TriState.UNSET) {
            return true;
        }
        return ((FbSharedPreferences) c0m4.get()).Ac7(c28051CdA0K, false);
    }
}
