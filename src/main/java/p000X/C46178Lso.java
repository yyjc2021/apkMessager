package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethodParams;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.endtoend.EndToEnd;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOFacebook;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSplash;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lso, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46178Lso extends AbstractC46181Lsr {
    public static final C28051Cd A0V;
    public static final C28051Cd A0W;
    public static final String __redex_internal_original_name = "AccountLoginSplashFragment";
    public FbUserSession A00;
    public NOy A01;
    public NOy A02;
    public NOy A03;
    public NOy A04;
    public NOy A05;
    public NOy A06;
    public final C0M4 A08 = C271818c.A00(16431);
    public final C0M4 A0A = AbstractC93744aC.A0G();
    public final C0M4 A0E = C271918d.A00(49457);
    public final C0M4 A0Q = C271818c.A00(66262);
    public final C0M4 A0C = AbstractC93744aC.A0F();
    public final C0M4 A0R = C271818c.A00(16474);
    public final C0M4 A0H = ECG.A0B();
    public final C0M4 A0F = C271918d.A00(131282);
    public final C0M4 A07 = AbstractC44811L6q.A0G();
    public final C0M4 A09 = new C27801Bb(this, 132472);
    public final C0M4 A0B = C271918d.A00(98420);
    public final C0M4 A0G = ECF.A0V(this, 66710);
    public final C0M4 A0P = C271818c.A00(65570);
    public final C0M4 A0O = C271818c.A00(16709);
    public final C0M4 A0S = C271918d.A00(49243);
    public final AtomicBoolean A0L = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A0J = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A0K = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A0M = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A0N = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A0U = AbstractC36435HSq.A1K(false);
    public final C0M4 A0D = C271918d.A00(67724);
    public final InterfaceC50834Of4 A0I = new C49552NqT(this, 2);
    public final MMk A0T = new C46211LtP(this, 15);

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A04;
        A0W = C18N.A0S(c28051Cd, "sso_auto_logged_in_then_logged_out/");
        A0V = C18N.A0S(c28051Cd, "is_multi_sso_auto_login/");
    }

    public static void A03(C0M4 c0m4, C46178Lso c46178Lso) {
        C56S c56s = (C56S) c46178Lso.A0E.get();
        FbUserSession fbUserSession = c46178Lso.A00;
        C0K4 c0k4 = c56s.A03;
        ListenableFuture listenableFutureA08 = C1E6.A08(L7R.A00(MoreExecutors.listeningDecorator((ScheduledExecutorService) c0k4.getValue()), fbUserSession, c56s, 4), (ScheduledExecutorService) c0k4.getValue(), TimeUnit.SECONDS, 5L);
        C1E6.A0C(c46178Lso.A0H, L9u.A00(c0m4, c46178Lso, 20), listenableFutureA08);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(C46178Lso c46178Lso) {
        EnumC46585MGs enumC46585MGs;
        C125865w9 c125865w9;
        GD1 gd1;
        FragmentActivity activity = c46178Lso.getActivity();
        if (activity != null) {
            c46178Lso.A0R.get();
            if (!AbstractC28351Dx.A01) {
                C0M4 c0m4 = c46178Lso.A0C;
                if (C18N.A0Q(c0m4).Ac7(((C30721Ph) c46178Lso.A0D.get()).A01(), false) || AbstractC93754aD.A1W(c46178Lso.A0Q)) {
                    enumC46585MGs = EnumC46585MGs.A09;
                } else {
                    String stringExtra = activity.getIntent().getStringExtra("entry_point");
                    if ("entry_point_logout_session_expired".equals(stringExtra)) {
                        String stringExtra2 = activity.getIntent().getStringExtra("target_user_id");
                        if (!AbstractC29281Ij.A0A(stringExtra2)) {
                            C44955LEa c44955LEa = (C44955LEa) c46178Lso.A0F.get();
                            AnonymousClass066.A00(c46178Lso.A00);
                            if (c44955LEa.A02(MJG.A0Y, stringExtra2) == 1) {
                                C0M4 c0m42 = c46178Lso.A07;
                                AbstractC44812L6r.A0a(c0m42, c46178Lso).A0G(EnumC46611MHt.A2s, stringExtra2);
                                for (FirstPartySsoSessionInfo firstPartySsoSessionInfo : ((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso).A02).A0A) {
                                    if (firstPartySsoSessionInfo.A08.equals(stringExtra2)) {
                                        String str = firstPartySsoSessionInfo.A05;
                                        if (!AbstractC29281Ij.A0A(str)) {
                                            AbstractC44812L6r.A0a(c0m42, c46178Lso).A0G(EnumC46611MHt.A2q, stringExtra2);
                                            A08(c46178Lso.A06, str);
                                            return;
                                        }
                                    }
                                }
                                if (!c46178Lso.A0U.getAndSet(true)) {
                                    C23061AwO c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(activity);
                                    c23061AwOA04.A0M(2132018817);
                                    c23061AwOA04.A05(2132018815);
                                    DialogInterfaceOnClickListenerC48749NQv.A02(c23061AwOA04, c46178Lso, 12, 2132018816);
                                    c23061AwOA04.A0K(false);
                                    c23061AwOA04.A03();
                                    return;
                                }
                            }
                        }
                    }
                    AtomicBoolean atomicBoolean = c46178Lso.A0J;
                    if (atomicBoolean.get() && (!((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso).A02).A0A.isEmpty())) {
                        AccountLoginSegueSplash accountLoginSegueSplash = (AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso).A02;
                        FirstPartySsoSessionInfo firstPartySsoSessionInfo2 = accountLoginSegueSplash.A04;
                        EnumC46585MGs enumC46585MGs2 = accountLoginSegueSplash.A0A.size() == 1 ? EnumC46585MGs.A0A : EnumC46585MGs.A08;
                        if (firstPartySsoSessionInfo2 != null) {
                            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                            C28051Cd c28051Cd = A0W;
                            if (!fbSharedPreferencesA0Q.Ac7(c28051Cd, false)) {
                                String str2 = firstPartySsoSessionInfo2.A08;
                                if (!AbstractC29281Ij.A0A(str2)) {
                                    String str3 = firstPartySsoSessionInfo2.A05;
                                    if (!AbstractC29281Ij.A0A(str3)) {
                                        if (AbstractC29281Ij.A0A(stringExtra)) {
                                            return;
                                        }
                                        if (!stringExtra.equals("entry_point_logout") && !stringExtra.equals("entry_point_logout_session_expired")) {
                                            if (stringExtra.equals("entry_point_switch_account")) {
                                                C18N.A1I(C18P.A0V(c0m4), c28051Cd, true);
                                                enumC46585MGs = enumC46585MGs2 != EnumC46585MGs.A0A ? EnumC46585MGs.A08 : EnumC46585MGs.A07;
                                            } else {
                                                if (enumC46585MGs2 != EnumC46585MGs.A0A) {
                                                    if (enumC46585MGs2 == EnumC46585MGs.A08) {
                                                        Bundle bundleA0G = C18N.A0G();
                                                        FirstPartySsoSessionInfo firstPartySsoSessionInfo3 = ((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso).A02).A04;
                                                        AnonymousClass066.A00(firstPartySsoSessionInfo3);
                                                        bundleA0G.putString("user_id", firstPartySsoSessionInfo3.A08);
                                                        bundleA0G.putString("universe_name", "m4a_sso_auto_login_segment_3");
                                                        bundleA0G.putString("param_name", "should_auto_login");
                                                        NOy nOy = c46178Lso.A04;
                                                        if (nOy != null) {
                                                            nOy.A05(bundleA0G, "msgr_device_sharing_check", 0);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (!EndToEnd.isRunningEndToEndTest()) {
                                                    A08(c46178Lso.A05, str3);
                                                    NPK.A04(c46178Lso, EnumC46611MHt.A2x, AbstractC44810L6p.A0J(c46178Lso.A07), str2);
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                                C49552NqT c49552NqT = (C49552NqT) c46178Lso.A0I;
                                switch (c49552NqT.f2896$t) {
                                    case 0:
                                        C46192Lt2 c46192Lt2 = (C46192Lt2) c49552NqT.A00;
                                        FirstPartySsoSessionInfo firstPartySsoSessionInfo4 = ((AccountLoginSegueSSOFacebook) ((AbstractC44967LEr) c46192Lt2).A02).A02;
                                        String str4 = firstPartySsoSessionInfo4 != null ? firstPartySsoSessionInfo4.A06 : null;
                                        c125865w9 = (C125865w9) c46192Lt2.A07.get();
                                        gd1 = new GD1(AbstractC93744aC.A05(c46192Lt2));
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        gd1.A05 = StringFormatUtil.formatStrLocaleSafe(str4);
                                        break;
                                    case 1:
                                        C46184Lsu c46184Lsu = (C46184Lsu) c49552NqT.A00;
                                        c125865w9 = c46184Lsu.A03;
                                        AnonymousClass066.A00(c125865w9);
                                        gd1 = new GD1(AbstractC93744aC.A05(c46184Lsu));
                                        break;
                                    case 2:
                                        C46178Lso c46178Lso2 = (C46178Lso) c49552NqT.A00;
                                        A06(c46178Lso2);
                                        c46178Lso2.A1b(c46178Lso2.A0N.get() ? EnumC46585MGs.A02 : EnumC46585MGs.A07);
                                        return;
                                    default:
                                        InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) c49552NqT.A00;
                                        if (interfaceC89104Dm.BV1()) {
                                            interfaceC89104Dm.resumeWith(C46198Lt8.A00);
                                            return;
                                        }
                                        return;
                                }
                                gd1.A00(2132017860);
                                GRP.A01(gd1, c125865w9);
                                return;
                            }
                        }
                        c46178Lso.A1b(enumC46585MGs2);
                        return;
                    }
                    A06(c46178Lso);
                    if (!c46178Lso.A0L.get() || !atomicBoolean.get() || !c46178Lso.A0K.get()) {
                        return;
                    }
                    if (((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso).A02).A0B.size() > 0) {
                        enumC46585MGs = EnumC46585MGs.A0R;
                    } else if (((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso).A02).A03 != null) {
                        enumC46585MGs = EnumC46585MGs.A0G;
                    } else if (c46178Lso.A0N.get()) {
                        enumC46585MGs = EnumC46585MGs.A02;
                    } else {
                        C1YE c1yeA00 = NCD.A00();
                        c1yeA00.A05("messaging.accountlogin.accesstoken.AccessTokenRetrieverSpec", "canRetrieveFacebookSsoAccessToken");
                        c1yeA00.A00();
                    }
                }
            }
            c46178Lso.A1b(enumC46585MGs);
        }
    }

    public static void A05(C46178Lso c46178Lso) {
        int iA01 = ((C44955LEa) c46178Lso.A0F.get()).A01(MJG.A0X);
        C0M4 c0m4 = c46178Lso.A07;
        AbstractC44810L6p.A0J(c0m4).A0Q("splash_page_open", "gatekeeper", iA01);
        AbstractC44810L6p.A0J(c0m4).A0Q("splash_page_open", "mobile_config", iA01);
        NPK npkA0a = AbstractC44812L6r.A0a(c0m4, c46178Lso);
        EnumC46611MHt enumC46611MHt = EnumC46611MHt.A3I;
        npkA0a.A0I(enumC46611MHt, "fb_sso_");
        ListenableFuture listenableFutureA03 = ((C56S) c46178Lso.A0E.get()).A03(c46178Lso.A00, true, true);
        L9u l9uA00 = L9u.A00(C271918d.A00(100727), c46178Lso, 18);
        C0M4 c0m42 = c46178Lso.A0H;
        C1E6.A0C(c0m42, l9uA00, listenableFutureA03);
        AbstractC44812L6r.A0a(c0m4, c46178Lso).A0I(enumC46611MHt, "one_click_oauth_");
        C1E6.A0C(c0m42, LFk.A00(c46178Lso, 12), NN4.A00((NN4) c46178Lso.A09.get()));
        AbstractC44812L6r.A0a(c0m4, c46178Lso).A0I(enumC46611MHt, "ig_sso_");
        C271918d c271918dA00 = C271918d.A00(115622);
        C18N.A14(c46178Lso.A08).execute(new ODT(c271918dA00, c46178Lso, L9u.A00(c271918dA00, c46178Lso, 19)));
    }

    public static void A06(C46178Lso c46178Lso) {
        Context context = c46178Lso.getContext();
        if (context != null) {
            C51q c51qA00 = ((C51p) c46178Lso.A0S.get()).A00(context);
            NPK npkA0a = AbstractC44812L6r.A0a(c46178Lso.A07, c46178Lso);
            Integer num = C0RG.A0V;
            boolean zBRh = c51qA00.BRh("android.permission.READ_CONTACTS");
            C62112rg c62112rgA00 = NPK.A00(npkA0a);
            if (c62112rgA00.isSampled()) {
                HashMap mapA0w = AnonymousClass001.A0w();
                AbstractC44810L6p.A1O(NHM.A00(num), mapA0w, zBRh);
                NPK.A05(npkA0a, mapA0w);
                c62112rgA00.A6Z("extra", mapA0w);
                AbstractC44811L6q.A0x(c62112rgA00, EnumC46611MHt.A2G.name);
            }
        }
    }

    public static void A07(C46178Lso c46178Lso, String str, String str2) {
        String strA04 = ((C30841Pv) c46178Lso.A0P.get()).A04(C1QL.A2W);
        if (strA04 == null) {
            strA04 = "";
        }
        AccountRecoverySearchAccountMethodParams accountRecoverySearchAccountMethodParams = new AccountRecoverySearchAccountMethodParams();
        accountRecoverySearchAccountMethodParams.A0E = "";
        accountRecoverySearchAccountMethodParams.A04 = "";
        accountRecoverySearchAccountMethodParams.A06 = str2;
        accountRecoverySearchAccountMethodParams.A07 = str;
        accountRecoverySearchAccountMethodParams.A02 = strA04;
        accountRecoverySearchAccountMethodParams.A0A = "";
        accountRecoverySearchAccountMethodParams.A0B = "";
        accountRecoverySearchAccountMethodParams.A0C = "messenger";
        accountRecoverySearchAccountMethodParams.A0I = null;
        accountRecoverySearchAccountMethodParams.A0D = null;
        accountRecoverySearchAccountMethodParams.A0M = false;
        accountRecoverySearchAccountMethodParams.A0J = false;
        accountRecoverySearchAccountMethodParams.A0K = false;
        accountRecoverySearchAccountMethodParams.A08 = "";
        accountRecoverySearchAccountMethodParams.A09 = "";
        accountRecoverySearchAccountMethodParams.A00 = -1;
        accountRecoverySearchAccountMethodParams.A01 = "";
        accountRecoverySearchAccountMethodParams.A0L = true;
        accountRecoverySearchAccountMethodParams.A0F = null;
        accountRecoverySearchAccountMethodParams.A0H = null;
        accountRecoverySearchAccountMethodParams.A0G = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC44812L6r.A0a(c46178Lso.A07, c46178Lso).A0I(EnumC46611MHt.A2o, "one_click_oauth_");
        C18N.A14(c46178Lso.A0H).execute(new OBJ(accountRecoverySearchAccountMethodParams, c46178Lso));
    }

    public static void A08(NOy nOy, String str) {
        if (nOy != null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString(nOy.A09, str);
            nOy.A05(bundleA0G, "action_auth_with_fb_single_sso_auto_login", 2132017811);
        }
    }

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        boolean z = ((AbstractC18840mw) this.A0O.get()).A01("com.facebook.katana", 0) != null;
        C0M4 c0m4 = this.A07;
        NPK npkA0J = AbstractC44810L6p.A0J(c0m4);
        EnumC46611MHt enumC46611MHt = EnumC46611MHt.A0w;
        C62112rg c62112rgA00 = NPK.A00(npkA0J);
        if (c62112rgA00.isSampled()) {
            HashMap mapA0w = AnonymousClass001.A0w();
            AbstractC44810L6p.A1O(NHM.A00(C0RG.A0Z), mapA0w, z);
            AbstractC44813L6s.A0z(c62112rgA00, enumC46611MHt.name, mapA0w);
        }
        MMk mMk = this.A0T;
        Context contextRequireContext = requireContext();
        InterfaceC50834Of4 interfaceC50834Of4 = this.A0I;
        LtL ltL = new LtL(contextRequireContext, interfaceC50834Of4);
        ltL.A00 = interfaceC50834Of4;
        NOy nOy = new NOy(this, super.A01, ltL, mMk, "auth_sso_auto_login", "sso_login", "accessToken", false);
        NOy.A03(nOy);
        this.A05 = nOy;
        LtL ltL2 = new LtL(requireContext(), interfaceC50834Of4);
        ltL2.A00 = interfaceC50834Of4;
        NOy nOy2 = new NOy(this, super.A01, ltL2, mMk, "auth_sso_auto_login", "session_expired_auto_login", "accessToken", false);
        NOy.A03(nOy2);
        this.A06 = nOy2;
        NOy nOy3 = new NOy(this, super.A01, null, mMk, "account_recovery_search_account", "sso_like_oauth_search", "accountRecoverySearchAccountParamsKey", false);
        NOy.A03(nOy3);
        this.A01 = nOy3;
        String strA00 = C18M.A00(45);
        NOy nOy4 = new NOy(this, super.A01, null, mMk, strA00, "ig_sso_user_info_fetch", "ig_access_token_key", false);
        NOy.A03(nOy4);
        this.A03 = nOy4;
        NOy nOy5 = new NOy(this, super.A01, null, mMk, strA00, "ig_sso_from_account_switcher_user_info_fetch", "ig_access_token_key", false);
        NOy.A03(nOy5);
        this.A02 = nOy5;
        NOy nOy6 = new NOy(this, super.A01, null, mMk, "msgr_device_sharing_filter", "check_device_sharing", null, false);
        NOy.A03(nOy6);
        this.A04 = nOy6;
        AbstractC44810L6p.A0J(c0m4).A0I(EnumC46611MHt.A30, "");
    }
}
