package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GQW {
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public static final C28051Cd A07;
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public static final C28051Cd A0A;
    public static final C28051Cd A0B;
    public static final C28051Cd A0C;
    public int A00;
    public final C273418w A02 = C18N.A0L();
    public final C273418w A03 = C273318u.A00(68106);
    public final C273418w A04 = C273518x.A00(66945);
    public final C273418w A01 = AbstractC93734aB.A0d();

    static {
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A04, "messages/");
        A0B = c28051CdA0K;
        C28051Cd c28051CdA0K2 = C18O.A0K(c28051CdA0K, "new_friend_bump/");
        A0C = c28051CdA0K2;
        A07 = C18O.A0K(c28051CdA0K, "new_friend_bump_threads_removed");
        A06 = C18O.A0K(c28051CdA0K, "new_friend_bump_has_shown_opt_out_dialog");
        A05 = C18O.A0K(c28051CdA0K, "new_friend_bump_first_thread_removed_time_millisecond");
        A08 = C18O.A0K(c28051CdA0K, "new_friend_bump_turn_on_dialog_impression_count");
        A0A = C18O.A0K(c28051CdA0K2, "new_friend_bump_turn_on_setting_graphql_timestamp");
        A09 = C18O.A0K(c28051CdA0K2, "new_friend_bump_turn_on_setting_graphql_successful");
    }

    public static final FbSharedPreferences A00(GQW gqw) {
        return C273418w.A0B(gqw.A02);
    }

    public final void A01() {
        C48c c48cEdit = C273418w.A0B(this.A02).edit();
        c48cEdit.CkB(A05, C273418w.A00(this.A01));
        c48cEdit.Ck8(A07, 0);
        c48cEdit.commit();
    }

    public final void A02() {
        if (C273418w.A0B(this.A02).Ac7(A06, false)) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.DAYS;
        C0M4 c0m4 = this.A03.A00;
        long millis = timeUnit.toMillis(C18N.A08(C1CO.A09(c0m4), 36594478571915518L));
        if (millis > 0) {
            long jAxM = C273418w.A0B(this.A02).AxM(A05, -1L);
            if (jAxM == -1 || jAxM + millis <= C273418w.A00(this.A01)) {
                A01();
            }
        }
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A02);
        C28051Cd c28051Cd = A07;
        int iAtr = fbSharedPreferencesA0B.Atr(c28051Cd, 0);
        if (iAtr < C18N.A08(C1CO.A09(c0m4), 36594478571849981L)) {
            C18O.A1H(C273418w.A0B(this.A02).edit(), c28051Cd, iAtr);
        }
    }
}
