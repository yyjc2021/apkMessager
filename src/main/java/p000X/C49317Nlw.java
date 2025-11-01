package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchMethod$Params;
import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.BrowserToNativeSSOCredentials;
import com.facebook.auth.credentials.CloudBasedLoginCredentials;
import com.facebook.auth.credentials.DeviceBasedLoginCredentials;
import com.facebook.auth.credentials.NonceCredentials;
import com.facebook.auth.credentials.OpenIDLoginCredentials;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.credentials.TwoFactorCredentials;
import com.facebook.auth.credentials.WorkUserSwitchCredentials;
import com.facebook.auth.protocol.CreateMessengerAccountCredentials;
import com.facebook.auth.protocol.GetLoggedInUserGraphQLResult;
import com.facebook.auth.protocol.InstagramPasswordCredentials;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.auth.protocol.messengeraccountlogin.ConfirmedMessengerCredentials;
import com.facebook.auth.protocol.messengeronlyaccountlogin.ConfirmedMessengerOnlyUserCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.openidconnect.model.OpenIDCredential;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nlw */
/* loaded from: classes9.dex */
public final class C49317Nlw implements C4G0 {
    public Context A00;
    public NjO A01;
    public NjF A02;
    public C0M4 A03;
    public C0M4 A04;
    public C39511nr A05;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws C79183m8 {
        String string;
        OpenIDLoginCredentials openIDLoginCredentials;
        String string2;
        Object objA1d;
        OpenIDLoginCredentials openIDLoginCredentials2;
        String string3;
        OperationResult operationResultA07;
        PasswordCredentials passwordCredentials;
        Object obj;
        String str = c1nl.A06;
        C0M4 c0m4 = this.A03;
        AccountSwitchPerfLogger accountSwitchPerfLoggerA08 = AbstractC44810L6p.A08(c0m4);
        AccountSwitchPerfLogger.A01(accountSwitchPerfLoggerA08, AbstractC10760Rg.A0Z(str, "_start"));
        accountSwitchPerfLoggerA08.A02 = str;
        accountSwitchPerfLoggerA08.A00 = C273418w.A01(accountSwitchPerfLoggerA08.A07);
        FbUserSession fbUserSession = c1nl.A01;
        if (str.equals("auth_reauth")) {
            objA1d = this.A01.A1p(c1nl.A00.getString("password"));
        } else if (str.equals("auth_sso")) {
            objA1d = this.A01.A27(c1nl.A00.getString("accessToken"));
        } else if (str.equals(C18M.A00(969))) {
            objA1d = this.A01.A28(c1nl.A00.getString("accessToken"));
        } else if (str.equals("auth_sso_auto_login")) {
            objA1d = this.A01.A29(c1nl.A00.getString("accessToken"));
        } else if (str.equals(C18M.A00(1987))) {
            objA1d = this.A01.A26(c1nl.A00.getString("accessToken"));
        } else if (str.equals(C18M.A00(971))) {
            Bundle bundle = c1nl.A00;
            objA1d = this.A01.A2C(bundle.getString("accessToken"), bundle.getString("targetWorkEmail"));
        } else {
            ArrayList<String> stringArrayList = null;
            BrowserToNativeSSOCredentials browserToNativeSSOCredentials = null;
            stringArrayList = null;
            stringArrayList = null;
            ArrayList<String> stringArrayList2 = null;
            stringArrayList = null;
            stringArrayList = null;
            if (str.equals("open_id_auth")) {
                Bundle bundle2 = c1nl.A00;
                OpenIDLoginCredentials openIDLoginCredentials3 = (OpenIDLoginCredentials) bundle2.getParcelable("openIDCredentials");
                String string4 = bundle2.getString("open_id_flow");
                objA1d = this.A01.A1t(openIDLoginCredentials3, AbstractC29281Ij.A0A(string4) ? null : NHP.A00(string4), bundle2.getStringArrayList("openid_tokens"));
            } else if (str.equals(C18M.A00(926))) {
                NjO njO = this.A01;
                Bundle bundle3 = c1nl.A00;
                objA1d = njO.A2E(bundle3.getString("accessToken"), bundle3.getString("proxyUserId"), bundle3.getString("proxySignedIds"), bundle3.getString("deviceToken"), bundle3.getString("appId"), bundle3.getString("appSecret"));
            } else if (str.equals(C18M.A00(925))) {
                Bundle bundle4 = c1nl.A00;
                objA1d = this.A01.A20((PasswordCredentials) bundle4.getParcelable("passwordCredentials"), bundle4.getString("proxyUserId"), bundle4.getString("proxySignedIds"), bundle4.getString("deviceToken"), bundle4.getString("appId"), bundle4.getString("appSecret"));
            } else if (str.equals(C18M.A00(927))) {
                Bundle bundle5 = c1nl.A00;
                PasswordCredentials passwordCredentials2 = (PasswordCredentials) bundle5.getParcelable("passwordCredentials");
                if (passwordCredentials2 == null) {
                    OperationResult.A04(EnumC37701k2.OTHER, AnonymousClass001.A0L("null credentials"));
                }
                objA1d = this.A01.A1z(passwordCredentials2, bundle5.getString("proxyUserId"), bundle5.getString("proxySignedIds"));
            } else if (str.equals("determine_user_type")) {
                Bundle bundle6 = c1nl.A00;
                objA1d = this.A01.A2J(bundle6.getString("ig_access_token"), bundle6.getString("fb_user_id"));
            } else if (str.equals("ig_authenticate")) {
                objA1d = this.A01.A2I((InstagramPasswordCredentials) c1nl.A00.getParcelable("ig_auth_credentials"));
            } else if (str.equals("auth_password")) {
                objA1d = this.A01.A1w((PasswordCredentials) c1nl.A00.getParcelable("passwordCredentials"));
            } else if (str.equals(C18M.A00(968))) {
                objA1d = this.A01.A1x((PasswordCredentials) c1nl.A00.getParcelable("passwordCredentials"));
            } else if (str.equals(C18M.A00(580))) {
                objA1d = this.A01.A1y((PasswordCredentials) c1nl.A00.getParcelable("passwordCredentials"));
            } else if (str.equals("msgr_device_sharing_filter")) {
                Bundle bundle7 = c1nl.A00;
                String string5 = bundle7.getString("user_id");
                String string6 = bundle7.getString("universe_name");
                String string7 = bundle7.getString("param_name");
                NjO njO2 = this.A01;
                C46825MRp c46825MRp = new C46825MRp();
                c46825MRp.A02 = string5;
                c46825MRp.A01 = string6;
                c46825MRp.A00 = string7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA1d = njO2.A2H(c46825MRp);
            } else if (str.equals(C18M.A00(1986))) {
                Bundle bundle8 = c1nl.A00;
                PasswordCredentials passwordCredentials3 = (PasswordCredentials) bundle8.getParcelable("passwordCredentials");
                String string8 = bundle8.getString("first_factor");
                String string9 = bundle8.getString("user_id");
                PasswordCredentials passwordCredentials4 = passwordCredentials3;
                if (!AbstractC29281Ij.A0A(string8)) {
                    passwordCredentials4 = passwordCredentials3;
                    passwordCredentials4 = passwordCredentials3;
                    if (!AbstractC29281Ij.A0A(string9) && passwordCredentials3 != null) {
                        String str2 = passwordCredentials3.A02;
                        String str3 = passwordCredentials3.A03;
                        TwoFactorCredentials twoFactorCredentials = new TwoFactorCredentials(str2, C0RG.A0I, str3);
                        twoFactorCredentials.A02 = string9;
                        twoFactorCredentials.A01 = str3;
                        twoFactorCredentials.A00 = string8;
                        passwordCredentials4 = twoFactorCredentials;
                    }
                }
                objA1d = this.A01.A1v(passwordCredentials4);
            } else if (str.equals("auth_messenger_soap_account_switch")) {
                Bundle bundle9 = c1nl.A00;
                objA1d = this.A01.A1o(fbUserSession, bundle9.getString(ECE.A00(695)), bundle9.getString("accessToken"), bundle9.getString("sessionCookies"));
            } else if (str.equals(C18M.A00(161))) {
                Bundle bundle10 = c1nl.A00;
                objA1d = this.A01.A1m(fbUserSession, bundle10.getString("horizonUserId"), bundle10.getString("horizonAccessToken"), bundle10.getString("sessionCookies"));
            } else if (str.equals(C18M.A00(162))) {
                Bundle bundle11 = c1nl.A00;
                objA1d = this.A01.A1h(fbUserSession, bundle11.getString("igUserId"), bundle11.getString("igAccessToken"));
            } else if (str.equals("auth_password_work")) {
                Bundle bundle12 = c1nl.A00;
                objA1d = this.A01.A21((PasswordCredentials) bundle12.getParcelable("passwordCredentials"), bundle12.getString("targetWorkEmail"), bundle12.getString("workCodeVerifier", null), bundle12.getString("community_id"), bundle12.getString("ssoRequestId"), bundle12.getString("idpSid", null));
            } else if ("auth_nonce".equals(str)) {
                objA1d = this.A01.A1s((NonceCredentials) c1nl.A00.getParcelable("nonceCredentials"));
            } else if (C18M.A00(326).equals(str)) {
                objA1d = this.A01.A1q((BrowserToNativeSSOCredentials) c1nl.A00.getParcelable("nativeSSO"));
            } else {
                if (!str.equals(C18M.A00(972))) {
                    boolean z = false;
                    if (str.equals("auth_logout")) {
                        this.A01.A2P(null, false);
                        operationResultA07 = OperationResult.A00;
                    } else if ("login".equals(str)) {
                        this.A02.A00(fbUserSession);
                        N1A n1a = (N1A) this.A04.get();
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        arrayListA0t.add(new LPF(n1a, AbstractC44811L6q.A0Q(n1a.A0e)));
                        arrayListA0t.add(new LPG(n1a, AbstractC44811L6q.A0Q(n1a.A10)));
                        Iterator itA0x = AbstractC44810L6p.A0x(new LPH(n1a, AbstractC44811L6q.A0Q(n1a.A0t)), arrayListA0t);
                        while (itA0x.hasNext()) {
                            try {
                                AbstractC44810L6p.A0g(itA0x).run();
                            } catch (Exception e) {
                                ((NFx) AbstractC272018e.A05(101383)).A01(null, e, C0RG.A03);
                            }
                        }
                        operationResultA07 = OperationResult.A00;
                    } else if (C18M.A00(928).equals(str)) {
                        ViewerContext viewerContext = (ViewerContext) c1nl.A00.getParcelable("viewer_context");
                        if (viewerContext == null) {
                            operationResultA07 = OperationResult.A04(EnumC37701k2.OTHER, AnonymousClass001.A0L("VC is null"));
                        } else {
                            NjF njF = this.A02;
                            C863740i c863740iA0T = AbstractC44812L6r.A0T();
                            C47894Mq4 c47894Mq4 = (C47894Mq4) njF.A03.get();
                            C18O.A0C().A06(viewerContext);
                            User user = null;
                            try {
                                try {
                                    C0M4 c0m42 = c47894Mq4.A01;
                                    C1UK c1uk = (C1UK) c0m42.get();
                                    c1uk.A01 = true;
                                    c1uk.A00 = viewerContext;
                                    GetLoggedInUserGraphQLResult getLoggedInUserGraphQLResult = (GetLoggedInUserGraphQLResult) ((C1UK) c0m42.get()).A05(null, AbstractC44810L6p.A0F(c47894Mq4.A00), c863740iA0T, null);
                                    C1CP c1cp = new C1CP();
                                    c1cp.A02(getLoggedInUserGraphQLResult.A00);
                                    user = new User(c1cp);
                                    obj = c0m42.get();
                                } catch (Throwable th) {
                                    C1UK c1uk2 = (C1UK) c47894Mq4.A01.get();
                                    c1uk2.A01 = false;
                                    c1uk2.A00 = null;
                                    throw th;
                                }
                            } catch (Exception e2) {
                                C18960nH.A0Q("AlohaStatelessLoginRunner", e2, "Exception while login");
                                obj = c47894Mq4.A01.get();
                            }
                            C1UK c1uk3 = (C1UK) obj;
                            c1uk3.A01 = false;
                            c1uk3.A00 = null;
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putParcelable("loggedin_user", user);
                            operationResultA07 = OperationResult.A05(bundleA0G);
                        }
                    } else if (C18M.A00(965).equals(str)) {
                        Bundle bundle13 = c1nl.A00;
                        objA1d = this.A01.A23((CreateMessengerAccountCredentials) bundle13.getParcelable("createAccountParams"), (InstagramUserInfo) bundle13.getParcelable("ig_user_info"), bundle13.getString("account_recovery_id"), bundle13.getBoolean("search_for_soft_matched_account", false));
                    } else if (C18M.A00(966).equals(str)) {
                        objA1d = this.A01.A24((ConfirmedMessengerCredentials) c1nl.A00.getParcelable("loginMessengerAccountParams"));
                    } else if (C18M.A00(967).equals(str)) {
                        objA1d = this.A01.A25((ConfirmedMessengerOnlyUserCredentials) c1nl.A00.getParcelable("loginMessengerOnlyUserAccountParams"));
                    } else {
                        string = "";
                        if ("auth_switch_accounts".equals(str)) {
                            Bundle bundle14 = c1nl.A00;
                            if (bundle14.containsKey("extra_auth_complete_auth_result")) {
                                objA1d = this.A01.A1Z((AuthenticationResult) bundle14.getParcelable("extra_auth_complete_auth_result"), fbUserSession);
                            } else {
                                try {
                                    passwordCredentials = (PasswordCredentials) bundle14.getParcelable("passwordCredentials");
                                    try {
                                        string = bundle14.getString("alternative_token_app_id");
                                        z = bundle14.getBoolean("mo_account", false);
                                    } catch (Exception unused) {
                                    }
                                } catch (Exception unused2) {
                                }
                                if (passwordCredentials != null) {
                                    objA1d = this.A01.A1f(passwordCredentials, fbUserSession, string, z);
                                } else {
                                    try {
                                        browserToNativeSSOCredentials = (BrowserToNativeSSOCredentials) bundle14.getParcelable("nativeSSO");
                                    } catch (Exception unused3) {
                                    }
                                    objA1d = this.A01.A1a(browserToNativeSSOCredentials, fbUserSession, string);
                                }
                            }
                        } else if ("open_id_auth_switch_accounts".equals(str)) {
                            try {
                                Bundle bundle15 = c1nl.A00;
                                openIDLoginCredentials = (OpenIDLoginCredentials) bundle15.getParcelable("openIDCredentials");
                                try {
                                    string2 = bundle15.getString("alternative_token_app_id");
                                    try {
                                        stringArrayList = bundle15.getStringArrayList("openid_tokens");
                                    } catch (Exception unused4) {
                                    }
                                } catch (Exception unused5) {
                                    string2 = null;
                                }
                            } catch (Exception unused6) {
                                openIDLoginCredentials = null;
                                string2 = null;
                            }
                            objA1d = this.A01.A1d(openIDLoginCredentials, fbUserSession, string2, stringArrayList);
                        } else if ("open_id_auth_switch_accounts_auto_login".equals(str)) {
                            try {
                                Bundle bundle16 = c1nl.A00;
                                openIDLoginCredentials2 = (OpenIDLoginCredentials) bundle16.getParcelable("openIDCredentials");
                                try {
                                    string3 = bundle16.getString("alternative_token_app_id");
                                    try {
                                        stringArrayList2 = bundle16.getStringArrayList("openid_tokens");
                                    } catch (Exception unused7) {
                                    }
                                } catch (Exception unused8) {
                                    string3 = null;
                                }
                            } catch (Exception unused9) {
                                openIDLoginCredentials2 = null;
                                string3 = null;
                            }
                            objA1d = this.A01.A1e(openIDLoginCredentials2, fbUserSession, string3, stringArrayList2);
                        } else if ("auth_switch_accounts_sso".equals(str)) {
                            Bundle bundle17 = c1nl.A00;
                            string = bundle17.getString("accessToken") != null ? bundle17.getString("accessToken") : "";
                            String string10 = bundle17.getString("alternative_token_app_id");
                            C39511nr c39511nr = this.A05;
                            if (c39511nr.A00.Ac4(18311940959067181L)) {
                                objA1d = this.A01.A1k(fbUserSession, string, string10);
                            } else {
                                boolean zAc4 = c39511nr.A00.Ac4(18311940959132718L);
                                NjO njO3 = this.A01;
                                objA1d = zAc4 ? njO3.A1l(fbUserSession, string, string10) : njO3.A1j(fbUserSession, string, string10);
                            }
                        } else if ("auth_switch_accounts_dbl".equals(str)) {
                            Bundle bundle18 = c1nl.A00;
                            objA1d = this.A01.A1c((DeviceBasedLoginCredentials) bundle18.getParcelable("dblCredentials"), fbUserSession, bundle18.getString("alternative_token_app_id"), bundle18.getString("login_source"), bundle18.getString("machine_id"));
                        } else if ("auth_switch_accounts_cbl".equals(str)) {
                            Bundle bundle19 = c1nl.A00;
                            objA1d = this.A01.A1b((CloudBasedLoginCredentials) bundle19.getParcelable("cblCredentials"), fbUserSession, bundle19.getString("alternative_token_app_id"), bundle19.getString("login_source"), bundle19.getString("machine_id"));
                        } else if ("auth_messenger_page_account_switch".equals(str)) {
                            Bundle bundle20 = c1nl.A00;
                            objA1d = this.A01.A1n(fbUserSession, bundle20.getString("pageId"), bundle20.getString(ECE.A00(634)), bundle20.getString("userStorageKey"));
                        } else if (C18M.A00(160).equals(str)) {
                            Bundle bundle21 = c1nl.A00;
                            objA1d = this.A01.A1i(fbUserSession, bundle21.getString(ECE.A00(425)), bundle21.getString(ECE.A00(424)));
                        } else if ("auth_messenger_page_to_admin_account_switch".equals(str)) {
                            objA1d = this.A01.A1g(fbUserSession, c1nl.A00.getString("userStorageKey"));
                        } else if (C18M.A00(1205).equals(str)) {
                            objA1d = this.A01.A1r((DeviceBasedLoginCredentials) c1nl.A00.getParcelable("dblAuthCredentials"));
                        } else if (C18M.A00(163).equals(str)) {
                            objA1d = this.A01.A1u((PasswordCredentials) c1nl.A00.getParcelable("passwordCredentials"));
                        } else if (C18M.A00(970).equals(str)) {
                            Bundle bundle22 = c1nl.A00;
                            objA1d = this.A01.A2D(bundle22.getString("user_id"), bundle22.getString("temporary_login_nonce"), bundle22.getString("community_id"));
                        } else if (str.equals("pwd_key_fetch")) {
                            objA1d = this.A01.A1Y((PasswordEncryptionKeyFetchMethod$Params) c1nl.A00.getParcelable("pwd_key_fetch_params"));
                        } else if (str.equals(C18M.A00(45))) {
                            Bundle bundle23 = c1nl.A00;
                            ArrayList<String> stringArrayList3 = bundle23.getStringArrayList("tokens");
                            ArrayList<Integer> integerArrayList = bundle23.getIntegerArrayList("ig_account_status");
                            ArrayList<Integer> integerArrayList2 = bundle23.getIntegerArrayList("access_token_indexes");
                            HashMap map = (HashMap) bundle23.getSerializable("ig_user_id_to_access_token");
                            NjO njO4 = this.A01;
                            String string11 = bundle23.getString(Property.SYMBOL_Z_ORDER_SOURCE);
                            MUE mue = new MUE();
                            mue.A00 = string11;
                            mue.A03 = stringArrayList3;
                            mue.A02 = integerArrayList;
                            mue.A01 = integerArrayList2;
                            mue.A04 = map;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            operationResultA07 = OperationResult.A07(njO4.A2K(mue));
                        } else if (str.equals(C18M.A00(964))) {
                            Bundle bundle24 = c1nl.A00;
                            objA1d = this.A01.A2F((PasswordCredentials) bundle24.getParcelable("passwordCredentials"), (OpenIDCredential) bundle24.getParcelable("openid_credential_parcelable_key"));
                        } else if (str.equals("auth_identify_user")) {
                            Bundle bundle25 = c1nl.A00;
                            objA1d = this.A01.A2G((PasswordCredentials) bundle25.getParcelable("passwordCredentials"), bundle25.getString("case"), bundle25.getStringArrayList("uids"), bundle25.getStringArrayList("emails"), bundle25.getStringArrayList("openid_tokens"));
                        } else {
                            if (!str.equals(C18M.A00(940))) {
                                throw AbstractC10760Rg.A04("Unhandled operation type: ", str);
                            }
                            Bundle bundle26 = c1nl.A00;
                            String strA0h = AbstractC44810L6p.A0h(bundle26, "ROOM_URL");
                            String strA0h2 = AbstractC44810L6p.A0h(bundle26, "GUEST_USER_NAME");
                            bundle26.getParcelable("passwordCredentials");
                            objA1d = this.A01.A2B(strA0h, strA0h2);
                        }
                    }
                    AccountSwitchPerfLogger accountSwitchPerfLoggerA082 = AbstractC44810L6p.A08(c0m4);
                    AccountSwitchPerfLogger.A01(accountSwitchPerfLoggerA082, AbstractC10760Rg.A0Z(str, "_end"));
                    accountSwitchPerfLoggerA082.A02 = null;
                    accountSwitchPerfLoggerA082.A00 = 0L;
                    return operationResultA07;
                }
                objA1d = this.A01.A22((WorkUserSwitchCredentials) c1nl.A00.getParcelable("workUserSwitchCredentials"));
            }
        }
        operationResultA07 = OperationResult.A05(objA1d);
        AccountSwitchPerfLogger accountSwitchPerfLoggerA0822 = AbstractC44810L6p.A08(c0m4);
        AccountSwitchPerfLogger.A01(accountSwitchPerfLoggerA0822, AbstractC10760Rg.A0Z(str, "_end"));
        accountSwitchPerfLoggerA0822.A02 = null;
        accountSwitchPerfLoggerA0822.A00 = 0L;
        return operationResultA07;
    }
}
