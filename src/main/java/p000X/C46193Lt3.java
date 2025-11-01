package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethodParams;
import com.facebook.auth.credentials.BrowserToNativeSSOCredentials;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCredentials;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lt3 */
/* loaded from: classes9.dex */
public final class C46193Lt3 extends AbstractC46194Lt4 {
    public static final C28051Cd A0x = C18N.A0S(AbstractC28041Cc.A04, "oauth_auto_logged_in/");
    public static final String __redex_internal_original_name = "AccountLoginCredentialsFragment";
    public FbUserSession A03;
    public C0M4 A04;
    public NOy A05;
    public NOy A06;
    public C48639NDr A07;
    public C47920MqV A08;
    public N2V A09;
    public C34201GCe A0A;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0I;
    public boolean A0J;
    public NOy A0L;
    public NOy A0M;
    public NOy A0N;
    public Boolean A0O;
    public long A02 = 0;
    public boolean A0G = true;
    public boolean A0H = true;
    public final C0M4 A0w = C271918d.A00(32884);
    public final C0M4 A0Q = C271918d.A00(132362);
    public final C0M4 A0c = C271918d.A00(101391);
    public final C0M4 A0R = ECF.A0V(this, 16682);
    public final C0M4 A0S = AbstractC44811L6q.A0G();
    public final C0M4 A0T = C271818c.A00(101384);
    public final C0M4 A0a = C271918d.A00(115364);
    public final C0M4 A0Z = C271818c.A00(131804);
    public final C0M4 A0j = C271818c.A00(49240);
    public final C0M4 A0Y = C271818c.A00(115238);
    public final C0M4 A0X = C271918d.A00(115051);
    public final C0M4 A0v = C271918d.A00(32885);
    public final C0M4 A0t = AbstractC93744aC.A0H();
    public final C0M4 A0U = C271818c.A00(132365);
    public final C0M4 A0g = C271918d.A00(670);
    public final C0M4 A0s = C271918d.A00(671);
    public final C0M4 A0i = ECF.A0V(this, 66710);
    public final C0M4 A0u = C271818c.A00(65570);
    public final C0M4 A0V = AbstractC44811L6q.A0D();
    public final C0M4 A0d = C271918d.A00(131170);
    public final C0M4 A0b = C271818c.A00(131478);
    public final C0M4 A0f = C271918d.A00(66038);
    public final C0M4 A0h = AbstractC36436HSr.A0X();
    public final C0M4 A0P = C271818c.A00(67365);
    public final C48250Mxy A0k = new C48250Mxy(this);
    public final N1S A0l = new N1S(this);
    public final MMk A0p = new C46211LtP(this, 2);
    public final OY4 A0o = new C49551NqS(this, 1);
    public final OZR A0n = new C49550NqR(this, 1);
    public final Mxz A0m = new Mxz(this);
    public boolean A0K = false;
    public final C48026MsJ A0r = new C48026MsJ();
    public final C0M4 A0e = C271918d.A00(131282);
    public final C0M4 A0W = AbstractC93744aC.A0F();
    public String A0C = "";
    public String A0B = "";
    public int A01 = 0;
    public int A00 = 0;
    public final InterfaceC50407ORi A0q = new C49553NqU(this);

    public static C37931kS A03(C46193Lt3 c46193Lt3, EnumC46611MHt enumC46611MHt, NPK npk) {
        npk.A0E(enumC46611MHt, null);
        C37931kS c37931kS = (C37931kS) c46193Lt3.A0R.get();
        Preconditions.checkNotNull(c46193Lt3.A03);
        return c37931kS;
    }

    public static void A04(C46193Lt3 c46193Lt3) {
        c46193Lt3.A09 = AbstractC36435HSq.A0s(672).A0G(c46193Lt3.requireActivity(), c46193Lt3.A1X() == MGO.A06 ? C0RG.A01 : C0RG.A00);
        if (((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02).A0L || C83933vB.A01(c46193Lt3.requireActivity().getIntent())) {
            return;
        }
        ((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02).A0L = true;
        c46193Lt3.A09.A02(c46193Lt3.A0q);
    }

    public static void A05(C46193Lt3 c46193Lt3) {
        if (TextUtils.isEmpty(c46193Lt3.A0C)) {
            return;
        }
        c46193Lt3.A0C = "";
        c46193Lt3.A1d();
    }

    public static void A06(C46193Lt3 c46193Lt3, String str, String str2) {
        String strA04 = ((C30841Pv) c46193Lt3.A0u.get()).A04(C1QL.A2U);
        if (strA04 == null) {
            strA04 = "";
        }
        AccountRecoverySearchAccountMethodParams accountRecoverySearchAccountMethodParams = new AccountRecoverySearchAccountMethodParams("", str2, str, strA04);
        FragmentActivity activity = c46193Lt3.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new OBI(accountRecoverySearchAccountMethodParams, c46193Lt3));
        }
    }

    public static void A07(C46193Lt3 c46193Lt3, String str, String str2, String str3, boolean z) {
        String str4 = str;
        c46193Lt3.A1a();
        AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02;
        String str5 = accountLoginSegueCredentials.A0H;
        boolean z2 = false;
        if (str5 != null && !str5.isEmpty()) {
            z2 = true;
        }
        int i = 0;
        if (z2) {
            str4 = str5;
            if (str5 == null) {
                return;
            }
        }
        if (z) {
            i = accountLoginSegueCredentials.A00 + 1;
            accountLoginSegueCredentials.A00 = i;
        }
        N2V n2v = c46193Lt3.A09;
        if (n2v != null) {
            C48300Mys c48300Mys = n2v.A01;
            c48300Mys.A00("regular_login_attempt");
            ECF.A0y(c48300Mys.A01).flowAnnotate(c48300Mys.A00, "NULL_CREDENTIAL", "");
        }
        Integer num = C0RG.A01;
        if (str3.equals("one_click_login_account_login")) {
            num = C0RG.A0P;
        }
        if (c46193Lt3.A0O.booleanValue()) {
            num = C0RG.A0N;
        }
        PasswordCredentials passwordCredentials = new PasswordCredentials(num, str4, str2, str3, i);
        if (c46193Lt3.A1X() != MGO.A06) {
            c46193Lt3.A0M.A06(passwordCredentials, "action_auth_with_credentials", 2132017811);
        } else {
            c46193Lt3.A0L.A05(AbstractC44814L6t.A07(passwordCredentials), "action_auth_with_credentials", 2132017811);
        }
    }

    private boolean A08(Intent intent) {
        if (intent == null || intent.getData() == null) {
            return false;
        }
        C0M4 c0m4 = this.A0w;
        C83923vA c83923vA = (C83923vA) c0m4.get();
        if (!((C4BJ) C272118f.A01(66262)).BYw() || !c83923vA.A04(intent)) {
            return false;
        }
        C83923vA c83923vA2 = (C83923vA) c0m4.get();
        Preconditions.checkNotNull(this.A03);
        String strBGI = C18N.A0Q(c83923vA2.A01).BGI(AbstractC37941kT.A09, null);
        C83923vA c83923vA3 = (C83923vA) c0m4.get();
        Preconditions.checkNotNull(this.A03);
        String strA03 = c83923vA3.A03();
        String queryParameter = intent.getData().getQueryParameter("token");
        String queryParameter2 = intent.getData().getQueryParameter("blob");
        A1f();
        if (TextUtils.isEmpty(strA03) || TextUtils.isEmpty(queryParameter) || !strA03.equals(queryParameter)) {
            return false;
        }
        C37931kS c37931kS = (C37931kS) this.A0R.get();
        Preconditions.checkNotNull(this.A03);
        c37931kS.A07(EnumC46611MHt.A1R);
        NOy nOy = this.A0N;
        EnumC46586MGt enumC46586MGt = EnumC46586MGt.A01;
        BrowserToNativeSSOCredentials browserToNativeSSOCredentials = new BrowserToNativeSSOCredentials();
        browserToNativeSSOCredentials.A02 = strBGI;
        browserToNativeSSOCredentials.A01 = queryParameter2;
        browserToNativeSSOCredentials.A00 = enumC46586MGt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nOy.A06(browserToNativeSSOCredentials, "action_auth_with_browser_to_native_sso", 2132017811);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0153  */
    @Override // p000X.AbstractC46194Lt4, p000X.AbstractC44967LEr, p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        int i;
        EnumC46585MGs enumC46585MGsValueOf;
        super.A1S(bundle);
        this.A03 = ECJ.A09(this);
        this.A0O = (Boolean) AbstractC272018e.A05(101244);
        this.A08 = (C47920MqV) AbstractC272018e.A05(131445);
        this.A0A = (C34201GCe) AbstractC272018e.A05(101298);
        int iA00 = C44955LEa.A00((C44955LEa) this.A0e.get(), MJG.A0X);
        C0M4 c0m4 = this.A0S;
        AbstractC44810L6p.A0J(c0m4).A0Q("login_form_load", "gatekeeper", iA00);
        AbstractC44810L6p.A0J(c0m4).A0Q("login_form_load", "mobile_config", iA00);
        NPK npkA0J = AbstractC44810L6p.A0J(c0m4);
        C62112rg c62112rgA00 = NPK.A00(npkA0J);
        if (c62112rgA00.isSampled()) {
            HashMap mapA0w = AnonymousClass001.A0w();
            NPK.A05(npkA0J, mapA0w);
            AbstractC44813L6s.A0z(c62112rgA00, EnumC46611MHt.A0y.name, mapA0w);
        }
        C0M4 c0m42 = this.A0j;
        C50e c50eA13 = AbstractC36435HSq.A13(c0m42);
        Mxz mxz = this.A0m;
        synchronized (c50eA13) {
            C47990Mrf c47990Mrf = new C47990Mrf(mxz, c50eA13);
            c50eA13.A04.put(mxz, c47990Mrf);
            HashSet hashSet = ((C110765Hj) c50eA13.A01.get()).A00.A09;
            synchronized (hashSet) {
                hashSet.add(c47990Mrf);
            }
            c50eA13.A05.add(mxz);
        }
        Bundle bundle2 = this.mArguments;
        Context context = getContext();
        if (context != null) {
            if (bundle2 != null) {
                String strA00 = AbstractC56223RyW.A00(15);
                if (bundle2.containsKey(strA00)) {
                    String string = bundle2.getString(strA00);
                    if (AbstractC29281Ij.A0A(string) || ((enumC46585MGsValueOf = EnumC46585MGs.valueOf(string)) != EnumC46585MGs.A0A && enumC46585MGsValueOf != EnumC46585MGs.A08 && enumC46585MGsValueOf != EnumC46585MGs.A0D && enumC46585MGsValueOf != EnumC46585MGs.A02)) {
                        AbstractC36435HSq.A13(c0m42).A0E("login_on_create");
                        C48648NEk c48648NEk = (C48648NEk) this.A0X.get();
                        C0M4 c0m43 = this.A0Y;
                        boolean zA0G = AbstractC36435HSq.A13(((C41758Jn3) c0m43.get()).A04).A0G();
                        switch (((C41758Jn3) c0m43.get()).A02().intValue()) {
                            case 0:
                                i = 1;
                                break;
                            case 1:
                                i = 2;
                                break;
                            case 2:
                                i = 3;
                                break;
                            case 3:
                                i = 4;
                                break;
                            default:
                                i = 5;
                                break;
                        }
                        c48648NEk.A01(EnumC40074Izo.A0D, "msgr_login_page", null, i, ((C41758Jn3) c0m43.get()).A01(), false, zA0G);
                    }
                }
            }
            this.A04 = C271918d.A00(132702);
            OY4 oy4 = this.A0o;
            C46210LtO c46210LtO = new C46210LtO(context, oy4);
            MMk mMk = this.A0p;
            NOy nOy = new NOy(this, ((AbstractC44967LEr) this).A01, c46210LtO, mMk, "auth_password", "auth_operation", "passwordCredentials", true);
            NOy.A03(nOy);
            this.A0M = nOy;
            NOy nOy2 = new NOy(this, ((AbstractC44967LEr) this).A01, new C46210LtO(context, oy4), mMk, "auth_switch_accounts", "account_switch_operation", "passwordCredentials", true);
            NOy.A03(nOy2);
            this.A0L = nOy2;
            NOy nOy3 = new NOy(this, ((AbstractC44967LEr) this).A01, new C46210LtO(context, oy4), mMk, "auth_switch_accounts", "account_switch_native_sso_operation", "nativeSSO", true);
            NOy.A03(nOy3);
            this.A0N = nOy3;
            NOy nOy4 = new NOy(this, ((AbstractC44967LEr) this).A01, AbstractC44967LEr.A01(this), mMk, "account_recovery_search_account", "auto_identification_device_email_search_account", "accountRecoverySearchAccountParamsKey", true);
            NOy.A03(nOy4);
            this.A05 = nOy4;
            if (A08(requireActivity().getIntent())) {
                return;
            }
            C4MP c4mp = (C4MP) this.A0s.get();
            FbUserSession fbUserSession = this.A03;
            Context contextRequireContext = requireContext();
            C48250Mxy c48250Mxy = this.A0k;
            AbstractC272018e.A0F(c4mp);
            try {
                C48639NDr c48639NDr = new C48639NDr();
                c48639NDr.A02 = C271918d.A00(67704);
                c48639NDr.A06 = ECK.A0N();
                c48639NDr.A03 = C271918d.A00(98420);
                c48639NDr.A04 = C271918d.A00(115364);
                c48639NDr.A01 = fbUserSession;
                c48639NDr.A00 = contextRequireContext;
                c48639NDr.A05 = C271918d.A00(49243);
                c48639NDr.A07 = c48250Mxy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A07 = c48639NDr;
                c0m4.get();
                if (A1X() == MGO.A06) {
                    A04(this);
                }
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        N2V n2v;
        super.onActivityResult(i, i2, intent);
        if (i != 55 || (n2v = this.A09) == null || intent == null) {
            return;
        }
        n2v.A01(i2);
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1958646807);
        super.onDestroy();
        AbstractC36435HSq.A13(this.A0j).A0D(this.A0m);
        this.A0K = false;
        C0DX.A08(-2004605959, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(230583356);
        super.onResume();
        this.A02 = C18P.A0D(this.A0t);
        this.A0G = true;
        this.A0H = true;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = activity.getIntent();
            String stringExtra = intent.getStringExtra(AbstractC76793hO.A00(172));
            if (C83933vB.A01(intent)) {
                String queryParameter = (intent.getData() == null || intent.getData().getQueryParameter("n") == null) ? "" : intent.getData().getQueryParameter("n");
                String strA00 = C83933vB.A00(intent);
                A1f();
                A07(this, strA00, queryParameter, "one_click_login_account_login", false);
                this.A0I = true;
            } else if ("auth_type_nonce".equals(stringExtra)) {
                A1g();
            } else if (!A08(intent)) {
                if ("auth_type_native_sso".equals(stringExtra)) {
                    A1h();
                } else if (intent.hasExtra("is_msite_sso_eligible") && intent.getBooleanExtra("is_msite_sso_eligible", false)) {
                    intent.removeExtra("is_msite_sso_eligible");
                    A1i(EnumC46611MHt.A1B);
                } else if (intent.hasExtra("is_msite_sso_uri")) {
                    C0M4 c0m4 = this.A0v;
                    C83943vC c83943vC = (C83943vC) c0m4.get();
                    Preconditions.checkNotNull(this.A03);
                    if (c83943vC.A00(intent.getStringExtra("is_msite_sso_uri"), intent)) {
                        intent.removeExtra("is_msite_sso_uri");
                        Object obj = c0m4.get();
                        Context context = getContext();
                        if (context != null) {
                            HT8 ht8 = new HT8(context);
                            ht8.A05(2132027640);
                            DialogInterfaceOnClickListenerC48749NQv.A02(ht8, obj, 13, 2132021613);
                            ht8.A0K(false);
                            AbstractC22355AkG.A17(ht8);
                        }
                        AbstractC44810L6p.A0K(this.A0S).A0N(EnumC46611MHt.A10, "", "", "", "");
                    }
                }
            }
        }
        if (C18N.A0Q(this.A0W).Ac7(JK7.A0A, false)) {
            A1d();
        }
        C0DX.A08(-1128520406, iA02);
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onStop() {
        C37931kS c37931kSA03;
        EnumC46611MHt enumC46611MHt;
        int iA02 = C0DX.A02(1515369395);
        super.onStop();
        AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) ((AbstractC44967LEr) this).A02;
        if (accountLoginSegueCredentials.A00 == 0) {
            boolean zA0A = AbstractC29281Ij.A0A(accountLoginSegueCredentials.A0A);
            boolean zA0A2 = AbstractC29281Ij.A0A(((AccountLoginSegueCredentials) ((AbstractC44967LEr) this).A02).A0D);
            NPK npkA0J = AbstractC44810L6p.A0J(this.A0S);
            FbUserSession fbUserSession = this.A03;
            if (zA0A) {
                Preconditions.checkNotNull(fbUserSession);
                if (zA0A2) {
                    c37931kSA03 = A03(this, EnumC46611MHt.A2k, npkA0J);
                    enumC46611MHt = EnumC46611MHt.A00;
                } else {
                    c37931kSA03 = A03(this, EnumC46611MHt.A2m, npkA0J);
                    enumC46611MHt = EnumC46611MHt.A03;
                }
            } else {
                Preconditions.checkNotNull(fbUserSession);
                if (zA0A2) {
                    c37931kSA03 = A03(this, EnumC46611MHt.A2n, npkA0J);
                    enumC46611MHt = EnumC46611MHt.A04;
                } else {
                    c37931kSA03 = A03(this, EnumC46611MHt.A2l, npkA0J);
                    enumC46611MHt = EnumC46611MHt.A01;
                }
            }
            c37931kSA03.A08(enumC46611MHt, this.A02);
        }
        C0DX.A08(1036142143, iA02);
    }
}
