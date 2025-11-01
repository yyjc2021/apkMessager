package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueAutoIdentificationOauthContinueAs;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCredentials;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueNewSSOInstagram;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegSoftMatchLogin;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSO;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSmartlock;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueTwoFacAuth;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.runtimepermissions.RequestPermissionsConfig;

/* renamed from: X.NqS */
/* loaded from: classes9.dex */
public final class C49551NqS implements OY4 {

    /* renamed from: $t */
    public final int f2895$t;
    public final Object A00;

    public C49551NqS(Object obj, int i) {
        this.f2895$t = i;
        this.A00 = obj;
    }

    @Override // p000X.OY4
    public void BuJ(String str, String str2, String str3) {
        AbstractC44967LEr abstractC44967LEr;
        int i = this.f2895$t;
        Object obj = this.A00;
        switch (i) {
            case 0:
                AbstractC44967LEr abstractC44967LEr2 = (AbstractC44967LEr) obj;
                AccountLoginSegueAutoIdentificationOauthContinueAs accountLoginSegueAutoIdentificationOauthContinueAs = (AccountLoginSegueAutoIdentificationOauthContinueAs) abstractC44967LEr2.A02;
                accountLoginSegueAutoIdentificationOauthContinueAs.A05 = str2;
                accountLoginSegueAutoIdentificationOauthContinueAs.A04 = str3;
                abstractC44967LEr = abstractC44967LEr2;
                break;
            case 1:
                C46193Lt3 c46193Lt3 = (C46193Lt3) obj;
                C28051Cd c28051Cd = C46193Lt3.A0x;
                ((C2OL) c46193Lt3.A0T.get()).A01(str);
                ((C48390N2d) c46193Lt3.A0b.get()).A02((short) 3);
                AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02;
                accountLoginSegueCredentials.A08 = str2;
                accountLoginSegueCredentials.A07 = str3;
                abstractC44967LEr = c46193Lt3;
                break;
            case 2:
                AbstractC44967LEr abstractC44967LEr3 = (AbstractC44967LEr) obj;
                AccountLoginSegueNewSSOInstagram accountLoginSegueNewSSOInstagram = (AccountLoginSegueNewSSOInstagram) abstractC44967LEr3.A02;
                accountLoginSegueNewSSOInstagram.A04 = str2;
                accountLoginSegueNewSSOInstagram.A03 = str3;
                abstractC44967LEr = abstractC44967LEr3;
                break;
            case 3:
                AbstractC44967LEr abstractC44967LEr4 = (AbstractC44967LEr) obj;
                AccountLoginSegueRegSoftMatchLogin accountLoginSegueRegSoftMatchLogin = (AccountLoginSegueRegSoftMatchLogin) abstractC44967LEr4.A02;
                accountLoginSegueRegSoftMatchLogin.A04 = str2;
                accountLoginSegueRegSoftMatchLogin.A03 = str3;
                abstractC44967LEr = abstractC44967LEr4;
                break;
            case 4:
                AbstractC44967LEr abstractC44967LEr5 = (AbstractC44967LEr) obj;
                AccountLoginSegueSSO accountLoginSegueSSO = (AccountLoginSegueSSO) abstractC44967LEr5.A02;
                accountLoginSegueSSO.A03 = str2;
                accountLoginSegueSSO.A02 = str3;
                abstractC44967LEr = abstractC44967LEr5;
                break;
            case 5:
                AbstractC44967LEr abstractC44967LEr6 = (AbstractC44967LEr) obj;
                AccountLoginSegueSmartlock accountLoginSegueSmartlock = (AccountLoginSegueSmartlock) abstractC44967LEr6.A02;
                accountLoginSegueSmartlock.A03 = str2;
                accountLoginSegueSmartlock.A02 = str3;
                abstractC44967LEr = abstractC44967LEr6;
                break;
            default:
                AbstractC44967LEr abstractC44967LEr7 = (AbstractC44967LEr) obj;
                AccountLoginSegueTwoFacAuth accountLoginSegueTwoFacAuth = (AccountLoginSegueTwoFacAuth) abstractC44967LEr7.A02;
                accountLoginSegueTwoFacAuth.A02 = str2;
                accountLoginSegueTwoFacAuth.A01 = str3;
                abstractC44967LEr = abstractC44967LEr7;
                break;
        }
        abstractC44967LEr.A1b(EnumC46585MGs.A04);
    }

    @Override // p000X.OY4
    public boolean CDH(String str) {
        switch (this.f2895$t) {
            case 1:
                C46193Lt3 c46193Lt3 = (C46193Lt3) this.A00;
                C28051Cd c28051Cd = C46193Lt3.A0x;
                C0M4 c0m4 = c46193Lt3.A0T;
                ((C2OL) c0m4.get()).A01(str);
                AbstractC44810L6p.A0J(c46193Lt3.A0S).A0E(EnumC46611MHt.A1l, null);
                ((C48390N2d) c46193Lt3.A0b.get()).A02((short) 3);
                N2V n2v = c46193Lt3.A09;
                if (n2v != null) {
                    n2v.A01.A00("bad_identifier");
                }
                c46193Lt3.A00++;
                c46193Lt3.A0E = true;
                c46193Lt3.A0C = "";
                if (c46193Lt3.getContext() == null || c46193Lt3.A00 != 1 || c46193Lt3.A07 == null || !((C34331dm) c46193Lt3.A0P.get()).A03(c46193Lt3.A03, 9)) {
                    ((C2OL) c0m4.get()).A01("Contact Point Error");
                    Context context = c46193Lt3.getContext();
                    if (context != null) {
                        C41804Jnv c41804Jnv = new C41804Jnv(context);
                        c41804Jnv.A03(2132024890);
                        c41804Jnv.A02(2132024889);
                        DialogInterfaceOnClickListenerC48749NQv.A03(c41804Jnv, this, 9, 2132021613);
                        c41804Jnv.A0C(false);
                        AbstractC44810L6p.A1E(c41804Jnv);
                    }
                } else {
                    C48639NDr c48639NDr = c46193Lt3.A07;
                    FbUserSession fbUserSession = c46193Lt3.A03;
                    Context context2 = c46193Lt3.getContext();
                    if (((C51p) c48639NDr.A05.get()).A00(context2).BRh("android.permission.READ_CONTACTS")) {
                        C41804Jnv c41804Jnv2 = new C41804Jnv(context2);
                        c41804Jnv2.A03(2132018871);
                        c41804Jnv2.A0A(AbstractC10760Rg.A0b(context2.getString(2132018867), context2.getString(2132018868), '\n'));
                        c41804Jnv2.A05(new NQZ(fbUserSession, c48639NDr, 1), 2132018869);
                        c41804Jnv2.A04(null, 2132018870);
                        C48639NDr.A00(c48639NDr).A02(C0RG.A0N);
                        c41804Jnv2.A01();
                    } else {
                        C51q c51qA00 = ((C51p) c48639NDr.A05.get()).A00(context2);
                        C6F3 c6f3 = new C6F3();
                        c6f3.A00 = 3;
                        c6f3.A03 = context2.getString(2132018871);
                        c6f3.A00(AbstractC10760Rg.A0b(context2.getString(2132018867), context2.getString(2132018868), '\n'));
                        c6f3.A02 = ((C5EU) c48639NDr.A02.get()).getTransformation(context2.getString(2132018870), null).toString();
                        c6f3.A05 = true;
                        RequestPermissionsConfig requestPermissionsConfig = new RequestPermissionsConfig(c6f3);
                        C48639NDr.A00(c48639NDr).A02(C0RG.A00);
                        c51qA00.AHe(requestPermissionsConfig, new M0o(fbUserSession, c48639NDr, 0), new String[]{"android.permission.READ_CONTACTS"});
                    }
                }
                c46193Lt3.A1d();
                return true;
            case 2:
                C46187Lsx.A03((C46187Lsx) this.A00, str);
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0172, code lost:
    
        p000X.AbstractC44810L6p.A0J(r5).A0E(p000X.EnumC46611MHt.A1p, null);
        r7.A0D = r27.A09;
        p000X.C46193Lt3.A05(r7);
        r7.A1a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0187, code lost:
    
        if (r2.A00 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x018f, code lost:
    
        if (r2.A06(r2.A02, true, true) != false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0191, code lost:
    
        p000X.OZR.A00(r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0195  */
    @Override // p000X.OY4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean CJH(LoginErrorData loginErrorData, String str) {
        boolean z;
        C48669NFw c48669NFw;
        Integer num;
        switch (this.f2895$t) {
            case 1:
                C46193Lt3 c46193Lt3 = (C46193Lt3) this.A00;
                C28051Cd c28051Cd = C46193Lt3.A0x;
                C0M4 c0m4 = c46193Lt3.A0T;
                ((C2OL) c0m4.get()).A01(str);
                C0M4 c0m42 = c46193Lt3.A0S;
                AbstractC44810L6p.A0J(c0m42).A0E(EnumC46611MHt.A2F, "login_form_");
                ((C48390N2d) c46193Lt3.A0b.get()).A02((short) 3);
                C0M4 c0m43 = c46193Lt3.A0U;
                C48669NFw c48669NFw2 = (C48669NFw) c0m43.get();
                C0M4 c0m44 = c48669NFw2.A01.A00;
                c48669NFw2.A00 = ((UserFlowLogger) c0m44.get()).generateNewFlowId(823211716);
                UserFlowLogger userFlowLogger = (UserFlowLogger) c0m44.get();
                long j = c48669NFw2.A00;
                long j2 = C48669NFw.A02;
                UserFlowConfig userFlowConfig = new UserFlowConfig("messenger_contact_point_login_funnel", false);
                userFlowConfig.mTtlMs = j2;
                userFlowLogger.flowStartIfNotOngoing(j, userFlowConfig);
                C48669NFw c48669NFw3 = (C48669NFw) c0m43.get();
                Integer num2 = C0RG.A00;
                c48669NFw3.A01(num2);
                N2V n2v = c46193Lt3.A09;
                boolean z2 = false;
                if (n2v != null) {
                    n2v.A01.A00("bad_password");
                }
                if (c46193Lt3.A0I) {
                    c46193Lt3.A0I = false;
                    View view = c46193Lt3.mView;
                    if (view != null) {
                        C40986JaG.A00(view, c46193Lt3.getString(2132023187)).A01();
                    }
                    N2V n2v2 = c46193Lt3.A09;
                    if (n2v2 != null) {
                        n2v2.A02(c46193Lt3.A0q);
                    }
                } else {
                    c46193Lt3.A01++;
                    c46193Lt3.A0F = true;
                    c46193Lt3.A0C = str;
                    c46193Lt3.A1d();
                }
                String str2 = ((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02).A0A;
                FragmentActivity activity = c46193Lt3.getActivity();
                if (activity != null) {
                    z = c46193Lt3.A01 == 1;
                }
                HTL htlA0H = AbstractC44810L6p.A0H(c46193Lt3.A0g);
                FbUserSession fbUserSession = c46193Lt3.A03;
                OZR ozr = c46193Lt3.A0n;
                Integer num3 = C0RG.A0j;
                NNZ nnzA0F = htlA0H.A0F(activity, fbUserSession, ozr, num3, num2, str2, str, null);
                if (z) {
                    nnzA0F.A03();
                }
                AccountCandidateModel accountCandidateModel = loginErrorData.A01;
                if (accountCandidateModel != null) {
                    ((C48669NFw) c0m43.get()).A01(C0RG.A01);
                    accountCandidateModel.A03();
                    if (!AbstractC44813L6s.A0S(accountCandidateModel.A04).isEmpty() || !accountCandidateModel.A01().isEmpty()) {
                        ((C48669NFw) c0m43.get()).A01(C0RG.A0C);
                        z2 = true;
                    }
                }
                if (z) {
                    if (nnzA0F.A05()) {
                        if (c46193Lt3.A1X() == MGO.A06) {
                            break;
                        } else {
                            break;
                        }
                    }
                    if (nnzA0F.A05() && AbstractC44810L6p.A1U(loginErrorData.A04)) {
                        AbstractC44810L6p.A0J(c0m42).A0E(EnumC46611MHt.A28, null);
                        if (c46193Lt3.A0F) {
                            c46193Lt3.A0F = false;
                            c46193Lt3.A1d();
                        }
                        C46193Lt3.A05(c46193Lt3);
                        c48669NFw = (C48669NFw) c0m43.get();
                        num = C0RG.A0N;
                    }
                    c48669NFw.A01(num);
                    nnzA0F.A04();
                } else if (z2) {
                    AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02;
                    accountLoginSegueCredentials.A02 = loginErrorData;
                    accountLoginSegueCredentials.A0B = str;
                    ((C48669NFw) c0m43.get()).A01(num3);
                    c46193Lt3.A1b(EnumC46585MGs.A0Q);
                } else if (z && nnzA0F.A05() && loginErrorData.A0A) {
                    AbstractC44810L6p.A0J(c0m42).A0E(EnumC46611MHt.A1k, null);
                    if (c46193Lt3.A0F) {
                        c46193Lt3.A0F = false;
                        c46193Lt3.A1d();
                    }
                    C46193Lt3.A05(c46193Lt3);
                    c48669NFw = (C48669NFw) c0m43.get();
                    num = C0RG.A0Y;
                    c48669NFw.A01(num);
                    nnzA0F.A04();
                } else {
                    c46193Lt3.A0F = true;
                    c46193Lt3.A0C = "";
                    c46193Lt3.A1d();
                    ((C2OL) c0m4.get()).A01("Password Error");
                    Context context = c46193Lt3.getContext();
                    if (context != null) {
                        C41804Jnv c41804Jnv = new C41804Jnv(context);
                        c41804Jnv.A03(2132024900);
                        c41804Jnv.A02(2132024899);
                        DialogInterfaceOnClickListenerC48749NQv.A03(c41804Jnv, this, 10, 2132021613);
                        c41804Jnv.A0C(false);
                        AbstractC44810L6p.A1E(c41804Jnv);
                    }
                }
                c46193Lt3.A0Q.get();
                return true;
            case 2:
                C46187Lsx.A03((C46187Lsx) this.A00, str);
                return false;
            case 3:
                C46190Lt0 c46190Lt0 = (C46190Lt0) this.A00;
                c46190Lt0.A04 = true;
                c46190Lt0.A03 = str;
                c46190Lt0.A1d();
                return true;
            default:
                return false;
        }
    }

    @Override // p000X.OY4
    public boolean Cbs(LoginErrorData loginErrorData, String str, String str2, boolean z) {
        AbstractC44967LEr abstractC44967LEr;
        switch (this.f2895$t) {
            case 0:
                AbstractC44967LEr abstractC44967LEr2 = (AbstractC44967LEr) this.A00;
                AccountLoginSegueAutoIdentificationOauthContinueAs accountLoginSegueAutoIdentificationOauthContinueAs = (AccountLoginSegueAutoIdentificationOauthContinueAs) abstractC44967LEr2.A02;
                accountLoginSegueAutoIdentificationOauthContinueAs.A02 = loginErrorData;
                accountLoginSegueAutoIdentificationOauthContinueAs.A06 = str2;
                accountLoginSegueAutoIdentificationOauthContinueAs.A07 = str;
                accountLoginSegueAutoIdentificationOauthContinueAs.A09 = z;
                abstractC44967LEr = abstractC44967LEr2;
                break;
            case 1:
                C46193Lt3 c46193Lt3 = (C46193Lt3) this.A00;
                C28051Cd c28051Cd = C46193Lt3.A0x;
                ((C2OL) c46193Lt3.A0T.get()).A01(str2);
                ((C48390N2d) c46193Lt3.A0b.get()).A02((short) 3);
                AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02;
                accountLoginSegueCredentials.A02 = loginErrorData;
                accountLoginSegueCredentials.A0B = str2;
                accountLoginSegueCredentials.A0C = str;
                accountLoginSegueCredentials.A0K = z;
                abstractC44967LEr = c46193Lt3;
                break;
            case 2:
                AbstractC44967LEr abstractC44967LEr3 = (AbstractC44967LEr) this.A00;
                AccountLoginSegueNewSSOInstagram accountLoginSegueNewSSOInstagram = (AccountLoginSegueNewSSOInstagram) abstractC44967LEr3.A02;
                accountLoginSegueNewSSOInstagram.A00 = loginErrorData;
                accountLoginSegueNewSSOInstagram.A05 = str2;
                accountLoginSegueNewSSOInstagram.A06 = str;
                accountLoginSegueNewSSOInstagram.A07 = z;
                abstractC44967LEr = abstractC44967LEr3;
                break;
            case 3:
                AbstractC44967LEr abstractC44967LEr4 = (AbstractC44967LEr) this.A00;
                AccountLoginSegueRegSoftMatchLogin accountLoginSegueRegSoftMatchLogin = (AccountLoginSegueRegSoftMatchLogin) abstractC44967LEr4.A02;
                accountLoginSegueRegSoftMatchLogin.A00 = loginErrorData;
                accountLoginSegueRegSoftMatchLogin.A05 = str2;
                accountLoginSegueRegSoftMatchLogin.A06 = str;
                accountLoginSegueRegSoftMatchLogin.A0C = z;
                abstractC44967LEr = abstractC44967LEr4;
                break;
            case 4:
                AbstractC44967LEr abstractC44967LEr5 = (AbstractC44967LEr) this.A00;
                AccountLoginSegueSSO accountLoginSegueSSO = (AccountLoginSegueSSO) abstractC44967LEr5.A02;
                accountLoginSegueSSO.A00 = loginErrorData;
                accountLoginSegueSSO.A04 = str2;
                accountLoginSegueSSO.A05 = str;
                accountLoginSegueSSO.A07 = z;
                abstractC44967LEr = abstractC44967LEr5;
                break;
            case 5:
                AbstractC44967LEr abstractC44967LEr6 = (AbstractC44967LEr) this.A00;
                AccountLoginSegueSmartlock accountLoginSegueSmartlock = (AccountLoginSegueSmartlock) abstractC44967LEr6.A02;
                accountLoginSegueSmartlock.A00 = loginErrorData;
                accountLoginSegueSmartlock.A05 = str2;
                accountLoginSegueSmartlock.A06 = str;
                accountLoginSegueSmartlock.A08 = z;
                abstractC44967LEr = abstractC44967LEr6;
                break;
            default:
                return false;
        }
        abstractC44967LEr.A1b(EnumC46585MGs.A0T);
        return true;
    }
}
