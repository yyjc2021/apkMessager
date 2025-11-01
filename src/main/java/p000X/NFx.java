package p000X;

import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.proxygen.TraceFieldType;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NFx {
    public final C273418w A02 = C273518x.A00(131476);
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final C273418w A00 = C273518x.A00(67322);

    public static final void A00(FbUserSession fbUserSession, NFx nFx, Integer num, String str, Map map) {
        String str2;
        String str3 = fbUserSession != null ? ((FbUserSessionImpl) fbUserSession).A00 : null;
        if (str3 == null) {
            str3 = "";
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(nFx.A01), C18M.A00(1864));
        if (c62112rgA0A.isSampled()) {
            switch (num.intValue()) {
                case 0:
                    str2 = "SWITCHER_FLOW_SHOWN";
                    break;
                case 1:
                    str2 = "ADD_ACCOUNT_ATTEMPT";
                    break;
                case 2:
                    str2 = "SWITCH_ACCOUNT_ATTEMPT";
                    break;
                case 3:
                    str2 = "SWITCH_SUCCESS";
                    break;
                case 4:
                    str2 = "REMOVE_ACCOUNT";
                    break;
                case 5:
                    str2 = "SAVE_CREDENTIAL_STATE";
                    break;
                case 6:
                    str2 = "SWITCHER_CANCEL";
                    break;
                case 7:
                    str2 = "SWITCHER_CONTINUE";
                    break;
                case 8:
                    str2 = "ACCOUNT_SWITCH_FAILURE";
                    break;
                case 9:
                    str2 = "ACCOUNT_SWITCH_START_OPERATION";
                    break;
                case 10:
                    str2 = "PERSIST_SESSION_FOR_LOCAL_AUTH";
                    break;
                case 11:
                    str2 = "LOCAL_AUTH_SWITCH_ATTEMPT";
                    break;
                default:
                    str2 = "PERSIST_SESSION_CLEAR_FOR_LOCAL_AUTH";
                    break;
            }
            AbstractC22352AkD.A1D(c62112rgA0A, str2);
            c62112rgA0A.A7f("current_userid", str3);
            if (map == null) {
                map = C18N.A10();
            }
            c62112rgA0A.A6Z("extra", map);
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f("target_userid", str);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(FbUserSession fbUserSession, Exception exc, Integer num) {
        String str;
        C24750yX.A0G(exc, 1);
        C0M4 c0m4 = this.A00.A00;
        if (((C39511nr) c0m4.get()).A00.Ac4(18311940959329329L) && ((AccountSwitchPerfLogger) C273418w.A0D(this.A02)).A06()) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.put(TraceFieldType.ErrorCode, String.valueOf(N4J.A00(exc)));
            linkedHashMapA10.put("error_message", N4J.A01(exc));
            switch (num.intValue()) {
                case 0:
                    str = "login_blue_service";
                    break;
                case 1:
                    str = "account_switch_blue_service_user_error";
                    break;
                case 2:
                    str = "account_switch_blue_service_failure";
                    break;
                case 3:
                    str = "logout_clear_data_operation_failure";
                    break;
                case 4:
                    str = "unregister_push_tokens";
                    break;
                case 5:
                    str = "clear_privacy_keys";
                    break;
                case 6:
                    str = "generic_logout_helper";
                    break;
                case 7:
                    str = "auth_failure";
                    break;
                case 8:
                    str = "bloks_auth_failure";
                    break;
                case 9:
                    str = "auth_complete";
                    break;
                case 10:
                    str = "bloks_auth_complete";
                    break;
                default:
                    str = "after_login";
                    break;
            }
            linkedHashMapA10.put("failure_stage", str);
            linkedHashMapA10.put(AnonymousClass000.A00(10), ((C39511nr) c0m4.get()).A00.Ac4(18311940959394866L) ? AbstractC22810u3.A00(exc) : "");
            A00(fbUserSession, this, C0RG.A1G, null, linkedHashMapA10);
        }
    }

    public final void A02(FbUserSession fbUserSession, String str, String str2, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("ref", str);
        AbstractC93744aC.A1P("is_credential_saved", z, linkedHashMapA10);
        A00(fbUserSession, this, C0RG.A0j, str2, linkedHashMapA10);
    }
}
