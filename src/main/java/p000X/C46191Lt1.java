package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import com.facebook.auth.credentials.TwoFactorCredentials;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueTwoFacAuth;
import com.facebook.proxygen.LigerSamplePolicy;

/* renamed from: X.Lt1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46191Lt1 extends AbstractC46195Lt5 implements CallerContextable {
    public static final String __redex_internal_original_name = "AccountLoginTwoFacAuthFragment";
    public Handler A00;
    public FbUserSession A01;
    public C47919MqU A02;
    public NOy A03;
    public NOy A04;
    public C48310Mz3 A05;
    public NOy A06;
    public C47920MqV A07;
    public C46964MYj A08;
    public final C47735MnK A09 = new C47735MnK(this);
    public final InterfaceC50420ORv A0B = new C49614NrT(this, 2);
    public final MMk A0F = new C46211LtP(this, 16);
    public final OY4 A0E = new C49551NqS(this, 6);
    public final Runnable A0D = new O85(this);
    public final C47741MnQ A0A = new C47741MnQ();
    public final NFA A0C = (NFA) C272118f.A01(132356);
    public final C47230Med A0G = (C47230Med) C272118f.A01(132357);

    public static void A03(C46191Lt1 c46191Lt1) {
        c46191Lt1.A1a();
        AccountLoginSegueTwoFacAuth accountLoginSegueTwoFacAuth = (AccountLoginSegueTwoFacAuth) ((AbstractC44967LEr) c46191Lt1).A02;
        LoginErrorData loginErrorData = accountLoginSegueTwoFacAuth.A00;
        String str = accountLoginSegueTwoFacAuth.A04;
        AnonymousClass066.A00(loginErrorData);
        String strValueOf = String.valueOf(loginErrorData.A00);
        String str2 = ((AccountLoginSegueTwoFacAuth) ((AbstractC44967LEr) c46191Lt1).A02).A03;
        String str3 = loginErrorData.A05;
        TwoFactorCredentials twoFactorCredentials = new TwoFactorCredentials(str, C0RG.A0I, str2);
        twoFactorCredentials.A02 = strValueOf;
        twoFactorCredentials.A01 = str2;
        twoFactorCredentials.A00 = str3;
        if (c46191Lt1.A1X() != MGO.A06) {
            c46191Lt1.A03.A06(twoFactorCredentials, "action_auth_two_fac_with_code", 2132017811);
        } else {
            c46191Lt1.A06.A05(AbstractC44814L6t.A07(twoFactorCredentials), "action_auth_two_fac_with_code", 2132017811);
        }
    }

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) throws PackageManager.NameNotFoundException {
        super.A1S(bundle);
        this.A01 = ECJ.A09(this);
        this.A05 = (C48310Mz3) AbstractC272018e.A05(132361);
        this.A07 = (C47920MqV) AbstractC272018e.A05(131445);
        this.A00 = (Handler) AbstractC272018e.A05(16396);
        this.A08 = (C46964MYj) AbstractC272018e.A07(requireContext(), 132358);
        this.A02 = (C47919MqU) AbstractC272018e.A05(132362);
        this.A08.A01(this.A01, C0RG.A0C);
        Context contextRequireContext = requireContext();
        OY4 oy4 = this.A0E;
        C46210LtO c46210LtO = new C46210LtO(contextRequireContext, oy4);
        MMk mMk = this.A0F;
        NOy nOy = new NOy(this, ((AbstractC44967LEr) this).A01, c46210LtO, mMk, "auth_password", "auth_operation", "passwordCredentials", false);
        NOy.A03(nOy);
        this.A03 = nOy;
        NOy nOy2 = new NOy(this, ((AbstractC44967LEr) this).A01, new C46210LtO(requireContext(), oy4), mMk, "auth_switch_accounts", "auth_operation_account_switch", "passwordCredentials", false);
        NOy.A03(nOy2);
        this.A06 = nOy2;
        NOy nOy3 = new NOy(this, null, null, mMk, "check_approved_machine", "poll_operation", "checkApprovedMachineParams", false);
        NOy.A03(nOy3);
        this.A04 = nOy3;
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1960451764);
        super.onDestroy();
        C46964MYj c46964MYj = this.A08;
        AnonymousClass066.A00(c46964MYj);
        c46964MYj.A00();
        C0DX.A08(1281240063, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1168820015);
        super.onPause();
        this.A0C.A00(this.A0B);
        C0DX.A08(-215503233, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(833623657);
        super.onResume();
        NFA nfa = this.A0C;
        String str = nfa.A01;
        nfa.A01 = null;
        if (str != null) {
            ((AccountLoginSegueTwoFacAuth) ((AbstractC44967LEr) this).A02).A03 = str;
            A03(this);
        } else {
            InterfaceC50420ORv interfaceC50420ORv = this.A0B;
            C24750yX.A0G(interfaceC50420ORv, 0);
            nfa.A00 = interfaceC50420ORv;
        }
        C0DX.A08(-435976577, iA02);
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(953845053);
        super.onStart();
        Handler handler = this.A00;
        AnonymousClass066.A00(handler);
        handler.postDelayed(this.A0D, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        C0DX.A08(-1159529736, iA02);
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-1817177757);
        super.onStop();
        Handler handler = this.A00;
        AnonymousClass066.A00(handler);
        handler.removeCallbacks(this.A0D);
        C0DX.A08(-905967551, iA02);
    }
}
