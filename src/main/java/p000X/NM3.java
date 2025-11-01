package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class NM3 {
    public static final long A04 = TimeUnit.MINUTES.toMillis(10);
    public long A00;
    public final C273418w A03 = AbstractC22354AkF.A0B();
    public final C273418w A01 = C18N.A0L();
    public final C273418w A02 = AbstractC22354AkF.A0M();

    public static final String A00(AccountLoginSegueBase accountLoginSegueBase) {
        EnumC46585MGs enumC46585MGs = accountLoginSegueBase.A01;
        C24750yX.A0C(enumC46585MGs);
        switch (enumC46585MGs.ordinal()) {
            case 2:
            case 9:
            case 13:
            case 27:
                return "";
            case 3:
                return "logout";
            case 4:
                return "facebook_single_sso";
            case 5:
                return "facebook_multi_sso";
            case 6:
                return "instagram_sso_login";
            case 7:
            case 16:
            case 17:
            case 24:
            case 25:
            case 26:
            default:
                return "state_unknown_active";
            case 8:
                return "contact_point_password_input";
            case 10:
                return "login_completed";
            case 11:
                return "reg_account_matches";
            case 12:
                return "reg_selected_contact_point_password_input";
            case 14:
                return "two_factor_code_input";
            case 15:
                return AbstractC93724aA.A00(311);
            case 18:
                return "recovery_search_account";
            case 19:
                return "recovery_account_selection";
            case 20:
                return "recovery_method";
            case 21:
                return "recovery_pin";
            case 22:
                return "recovery_security";
            case 23:
                return "recovery_password";
        }
    }

    public final void A01() {
        AbstractC93744aC.A0O(this.A03).flowEndSuccess(this.A00);
        this.A00 = 0L;
    }

    public final void A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A01.A00;
        c0m4.get();
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A04, "msgr_access_flow_logging");
        TriState triStateAcA = C18N.A0R(c0m4).AcA(c28051CdA0K);
        if (triStateAcA == TriState.UNSET) {
            triStateAcA = AbstractC47261MfA.A00(AbstractC44813L6s.A0d(this.A02), "msgr_access_flow_logging_2") < 500 ? TriState.YES : TriState.NO;
            C18N.A1I(C18P.A0U(c0m4), c28051CdA0K, triStateAcA.asBoolean(false));
        }
        if (triStateAcA.asBoolean(false)) {
            C0M4 c0m42 = this.A03.A00;
            this.A00 = ((UserFlowLogger) c0m42.get()).generateNewFlowId(22747084);
            UserFlowLogger userFlowLogger = (UserFlowLogger) c0m42.get();
            long j = this.A00;
            long j2 = A04;
            UserFlowConfig userFlowConfig = new UserFlowConfig("messenger_android_access_flow_funnel", false);
            userFlowConfig.mTtlMs = j2;
            userFlowLogger.flowStartIfNotOngoing(j, userFlowConfig);
            String str = ((FbUserSessionImpl) fbUserSession).A00;
            int length = str.length();
            UserFlowLogger userFlowLogger2 = (UserFlowLogger) c0m42.get();
            if (length == 0) {
                userFlowLogger2.flowAnnotate(this.A00, "lid", AbstractC44813L6s.A0d(this.A02));
            } else {
                userFlowLogger2.flowAnnotate(this.A00, "uid", str);
            }
        }
    }

    public final void A03(AccountLoginSegueBase accountLoginSegueBase) {
        C24750yX.A0G(accountLoginSegueBase, 1);
        if ("".equals(A00(accountLoginSegueBase))) {
            return;
        }
        A04(A00(accountLoginSegueBase));
    }

    public final void A04(String str) {
        AbstractC93744aC.A0O(this.A03).flowMarkPoint(this.A00, str);
    }
}
