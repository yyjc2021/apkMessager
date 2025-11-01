package com.facebook.messaging.accountlogin;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.endtoend.EndToEnd;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCheckpoint;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueClearCheckpoint;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCredentials;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueLogout;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSilent;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueTOSAcceptance;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueTwoFacAuth;
import com.facebook.messaging.universallinks.receiver.InstallReferrerFetchJobIntentService;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import org.json.JSONException;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC36434HSp;
import p000X.AbstractC37941kT;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractServiceC21140rA;
import p000X.AnonymousClass000;
import p000X.AnonymousClass066;
import p000X.C02S;
import p000X.C056302e;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C104804vY;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1Y5;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C28051Cd;
import p000X.C37931kS;
import p000X.C40701qF;
import p000X.C41351rP;
import p000X.C44818L6z;
import p000X.C46762MOq;
import p000X.C47685MmV;
import p000X.C47879Mpo;
import p000X.C47919MqU;
import p000X.C48251My1;
import p000X.C48310Mz3;
import p000X.C82503sC;
import p000X.C83923vA;
import p000X.C83933vB;
import p000X.C83943vC;
import p000X.C93774aF;
import p000X.EnumC46585MGs;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC50408ORj;
import p000X.InterfaceC50460OTs;
import p000X.InterfaceC83553uI;
import p000X.MGO;
import p000X.MQZ;
import p000X.MjI;
import p000X.Mo7;
import p000X.NM3;
import p000X.OBH;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class AccountLoginActivity extends FbFragmentActivity implements InterfaceC50460OTs, InterfaceC33671cR, InterfaceC83553uI, InterfaceC50408ORj {
    public C02S A00;
    public C0M4 A01;
    public C0M4 A02;
    public C47919MqU A03;
    public NM3 A04;
    public AccountLoginSegueBase A05;
    public AccountLoginSegueBase A06;
    public C46762MOq A07;
    public MGO A08;
    public EnumC46585MGs A09;
    public EnumC46585MGs A0A;
    public MigColorScheme A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C37931kS A0J;
    public C104804vY A0K;
    public InterfaceC12750aj A0L;
    public final C0M4 A0M = C271818c.A00(131476);
    public final C0M4 A0P = AbstractC93744aC.A0G();
    public final C0M4 A0O = C271818c.A00(68502);
    public final C0M4 A0N = C271818c.A00(148438);

    /* renamed from: com.facebook.messaging.accountlogin.AccountLoginActivity$3 */
    public final class ResultReceiverC01063 extends ResultReceiver {
        public final /* synthetic */ AccountLoginActivity A00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResultReceiverC01063(Handler handler, AccountLoginActivity accountLoginActivity) {
            super(handler);
            accountLoginActivity = accountLoginActivity;
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i, Bundle bundle) {
            if (i == -1) {
                bundle.getString("extra_referrer_uri");
                super.onReceiveResult(i, bundle);
            }
        }
    }

    public static Intent A1A(Context context, MGO mgo, String str, String str2, String str3, boolean z) {
        Intent intentA0E = C18N.A0E(context, AccountLoginActivity.class);
        intentA0E.putExtra("flow_type", mgo);
        intentA0E.putExtra("recovered_account", (Parcelable) null);
        intentA0E.putExtra("recovered_dbl_enabled", false);
        intentA0E.putExtra("entry_point", str);
        intentA0E.putExtra("is_msite_sso_eligible", z);
        intentA0E.putExtra("is_msite_sso_uri", str2);
        intentA0E.putExtra("target_user_id", str3);
        return intentA0E;
    }

    public static Intent A1B(Context context, String str) {
        return A1A(context, MGO.A02, str, null, null, false);
    }

    @NeverInline
    public static Intent A1C(Context context, String str, String str2, boolean z) {
        return A1A(context, MGO.A03, str, str2, null, z);
    }

    public static void A1D(AccountLoginActivity accountLoginActivity) {
        accountLoginActivity.A0B = LightColorScheme.A00();
        Window window = accountLoginActivity.getWindow();
        if (window == null) {
            C18N.A0I(accountLoginActivity.A0P).DBI("AccountLoginActivity", "getWindow is null");
            return;
        }
        C18P.A11(window.getDecorView(), accountLoginActivity.A0B);
        AbstractC272018e.A05(49152);
        C93774aF.A01(window, accountLoginActivity.A0B.BHB(), accountLoginActivity.A0B.BHB());
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C37931kS c37931kS = this.A0J;
        AnonymousClass066.A00(c37931kS);
        c37931kS.A0A(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0047  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A30(Intent intent) {
        super.A30(intent);
        C0M4 c0m4 = this.A0I;
        AnonymousClass066.A00(c0m4);
        c0m4.get();
        if (!C83923vA.A01(intent) && ((!intent.hasExtra("is_msite_sso_eligible") || !AbstractC44811L6q.A1Z("is_msite_sso_eligible", intent)) && !C83933vB.A01(intent))) {
            if (intent.hasExtra("is_msite_sso_uri")) {
                C83943vC c83943vC = (C83943vC) AbstractC44810L6p.A0d(this.A0F);
                A2g();
                if (!c83943vC.A00(intent.getStringExtra("is_msite_sso_uri"), intent)) {
                    if (!intent.getBooleanExtra("bloks_redirect_to_2fa", false) || !intent.getBooleanExtra("TwoFA", false)) {
                        return;
                    }
                }
            }
        }
        setIntent(intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:318:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x03dc  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) throws JSONException {
        AccountLoginSegueBase accountLoginSegueCredentials;
        MGO mgo;
        C0M4 c0m4 = this.A0M;
        AccountSwitchPerfLogger accountSwitchPerfLoggerA08 = AbstractC44810L6p.A08(c0m4);
        A2g();
        AccountSwitchPerfLogger.A01(accountSwitchPerfLoggerA08, "AccountLoginActivityCreated_start");
        super.A31(bundle);
        this.A04 = (NM3) AbstractC272018e.A05(132364);
        this.A00 = AbstractC44812L6r.A0N();
        this.A03 = (C47919MqU) AbstractC272018e.A05(132362);
        this.A0K = (C104804vY) AbstractC272018e.A05(49422);
        this.A0J = (C37931kS) AbstractC272018e.A07(this, 16682);
        this.A02 = C271918d.A00(132380);
        this.A01 = C271918d.A00(16396);
        this.A0G = C271918d.A00(16696);
        this.A0L = new C44818L6z((Object) this, 15);
        this.A0I = C271918d.A00(32884);
        this.A0F = C271918d.A00(32885);
        this.A0H = C271818c.A00(132345);
        C47685MmV c47685MmV = (C47685MmV) C1Y5.A00("com_facebook_messaging_accountlogin_plugins_interfaces_interactions_AccountLoginExitSpec", "All", new Object[0]);
        C46762MOq c46762MOq = new C46762MOq();
        c46762MOq.A00 = c47685MmV;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = c46762MOq;
        setContentView(C01932._name_removed__res_0x7f1e0034);
        AnonymousClass066.A00(this.A00);
        A1D(this);
        Mo7 mo7 = (Mo7) AbstractC44810L6p.A0d(this.A02);
        A2g();
        C0M4 c0m42 = this.A01;
        AnonymousClass066.A00(c0m42);
        ResultReceiverC01063 resultReceiverC01063 = new ResultReceiver(AbstractC93734aB.A0I(c0m42)) { // from class: com.facebook.messaging.accountlogin.AccountLoginActivity.3
            public final /* synthetic */ AccountLoginActivity A00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResultReceiverC01063(Handler handler, AccountLoginActivity this) {
                super(handler);
                accountLoginActivity = this;
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i, Bundle bundle2) {
                if (i == -1) {
                    bundle2.getString("extra_referrer_uri");
                    super.onReceiveResult(i, bundle2);
                }
            }
        };
        C0M4 c0m43 = mo7.A00.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m43);
        C28051Cd c28051Cd = MjI.A00;
        if (!fbSharedPreferencesA0R.Ac7(c28051Cd, false)) {
            AbstractC22359AkK.A1Q(C18P.A0U(c0m43), c28051Cd);
            Intent intentA0E = C18N.A0E(this, InstallReferrerFetchJobIntentService.class);
            intentA0E.putExtra("extra_result_receiver", resultReceiverC01063);
            AbstractServiceC21140rA.A01(this, intentA0E, InstallReferrerFetchJobIntentService.class);
        }
        AbstractC272018e.A05(115611);
        EndToEnd.isRunningEndToEndTest();
        this.A0C = getIntent() == null ? null : AbstractC44811L6q.A0X(this, "entry_point");
        C0M4 c0m44 = this.A0G;
        AnonymousClass066.A00(c0m44);
        c0m44.get();
        A2g();
        C41351rP.A00(true, this.A0C);
        this.A08 = MGO.A03;
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("flow_type") && intent.getSerializableExtra("flow_type") != null) {
            this.A08 = (MGO) intent.getSerializableExtra("flow_type");
        }
        C104804vY c104804vY = this.A0K;
        AnonymousClass066.A00(c104804vY);
        c104804vY.A00(A2g(), "app_install");
        if (EndToEnd.isRunningEndToEndTest() && getIntent() != null && this.A0C == null) {
            getIntent().putExtra("entry_point", "entry_point_app_start");
        }
        if (bundle == null || bundle.isEmpty()) {
            NM3 nm3 = this.A04;
            AnonymousClass066.A00(nm3);
            nm3.A02(A2g());
            MGO mgo2 = this.A08;
            MGO mgo3 = MGO.A05;
            NM3 nm32 = this.A04;
            AnonymousClass066.A00(nm32);
            A2g();
            AbstractC93744aC.A0O(nm32.A03).flowAnnotate(nm32.A00, "regular", mgo2 == mgo3 ? "logged_in_silent_login" : "logged_out_login_registration");
            if (!TextUtils.isEmpty(this.A0C)) {
                NM3 nm33 = this.A04;
                AnonymousClass066.A00(nm33);
                A2g();
                AbstractC93744aC.A0O(nm33.A03).flowAnnotate(nm33.A00, "regular", this.A0C);
            }
            C37931kS c37931kS = this.A0J;
            AnonymousClass066.A00(c37931kS);
            A2g();
            AbstractC93754aD.A1A((InterfaceC17960lN) c37931kS.A03.get(), C18P.A0V(c37931kS.A04), AbstractC37941kT.A0C);
            if (getIntent() != null && ((mgo = this.A08) == MGO.A02 || mgo == MGO.A04)) {
                accountLoginSegueCredentials = new AccountLoginSegueLogout();
            } else if (this.A08 != MGO.A06) {
                C0M4 c0m45 = this.A0I;
                AnonymousClass066.A00(c0m45);
                c0m45.get();
                if (C83923vA.A01(getIntent())) {
                    accountLoginSegueCredentials = new AccountLoginSegueCredentials();
                } else if (!C47879Mpo.A01 && EndToEnd.isRunningEndToEndTest() && !TextUtils.isEmpty(EndToEnd.A01("fb.e2e.e2e_username", true, false)) && !TextUtils.isEmpty(EndToEnd.A01("fb.e2e.e2e_password", true, false))) {
                    C47879Mpo c47879Mpo = (C47879Mpo) C272118f.A01(132366);
                    C47879Mpo.A01 = true;
                    String strA01 = EndToEnd.A01("fb.e2e.e2e_username", true, false);
                    String strA012 = EndToEnd.A01("fb.e2e.e2e_password", true, false);
                    Context context = c47879Mpo.A00;
                    if (context != null) {
                        Log.w(AnonymousClass000.A00(95), String.format("Using headless E2E login, user: %s, password: %s", strA01, strA012));
                        AbstractC165607oQ.A1G(context, "Using headless E2E login", 0);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A2g();
                    AccountLoginSegueCredentials accountLoginSegueCredentials2 = new AccountLoginSegueCredentials(EnumC46585MGs.A07, false);
                    accountLoginSegueCredentials2.A05 = C271818c.A00(132345);
                    accountLoginSegueCredentials2.A09 = "";
                    accountLoginSegueCredentials2.A00 = 0;
                    accountLoginSegueCredentials2.A0A = strA01;
                    accountLoginSegueCredentials2.A0D = strA012;
                    accountLoginSegueCredentials2.A0G = strA01;
                    accountLoginSegueCredentials2.A0F = strA012;
                    accountLoginSegueCredentials2.A0E = "e2e_headless_login";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    accountLoginSegueCredentials = accountLoginSegueCredentials2;
                } else if (!intent.getBooleanExtra(AbstractC36434HSp.A00(100), false)) {
                    InterfaceC12750aj interfaceC12750aj = this.A0L;
                    AnonymousClass066.A00(interfaceC12750aj);
                    if (C18P.A1Y(interfaceC12750aj)) {
                        accountLoginSegueCredentials = new AccountLoginSegueSilent();
                    } else if (!C83933vB.A01(getIntent())) {
                        Intent intent2 = getIntent();
                        boolean z = false;
                        if (intent2.getBooleanExtra("bloks_redirect_to_2fa", false) && intent2.getBooleanExtra("TwoFA", false)) {
                            z = true;
                        }
                        Intent intent3 = getIntent();
                        if (z) {
                            String stringExtra = intent3.getStringExtra("2fa_checkpoints_payload_error");
                            LoginErrorData loginErrorDataA00 = LoginErrorData.A00(stringExtra);
                            boolean z2 = false;
                            if (stringExtra == null) {
                                C18960nH.A02(LoginErrorData.class, "Null CAA TwoFac error response");
                            } else {
                                try {
                                    z2 = LoginErrorData.A02(stringExtra).getBoolean("error_should_update_two_factor_content");
                                } catch (JSONException e) {
                                    C18960nH.A05(LoginErrorData.class, "JSON Exception", e);
                                }
                            }
                            A2g();
                            String string = "";
                            if (stringExtra == null) {
                                C18960nH.A02(LoginErrorData.class, "Null CAA TwoFac error response");
                            } else {
                                try {
                                    string = LoginErrorData.A02(stringExtra).getString("error_message");
                                } catch (JSONException e2) {
                                    C18960nH.A05(LoginErrorData.class, "JSON Exception", e2);
                                }
                            }
                            if (TextUtils.isEmpty(string) || z2) {
                                string = "";
                                if (stringExtra == null) {
                                    C18960nH.A02(LoginErrorData.class, "Null CAA TwoFac error response");
                                } else {
                                    try {
                                        string = LoginErrorData.A02(stringExtra).getString(C18M.A00(1256));
                                    } catch (JSONException e3) {
                                        C18960nH.A05(LoginErrorData.class, "JSON Exception", e3);
                                        string = "";
                                    }
                                }
                            }
                            A2g();
                            String string2 = "";
                            if (stringExtra == null) {
                                C18960nH.A02(LoginErrorData.class, "Null CAA TwoFac error response");
                            } else {
                                try {
                                    string2 = LoginErrorData.A02(stringExtra).getString("error_user_title");
                                } catch (JSONException e4) {
                                    C18960nH.A05(LoginErrorData.class, "JSON Exception", e4);
                                }
                            }
                            String string3 = "";
                            if (stringExtra == null) {
                                C18960nH.A02(LoginErrorData.class, "Null CAA TwoFac error response");
                            } else {
                                try {
                                    string3 = LoginErrorData.A02(stringExtra).getString("uid");
                                } catch (JSONException e5) {
                                    C18960nH.A05(LoginErrorData.class, "JSON Exception", e5);
                                }
                            }
                            ((C48310Mz3) AbstractC272018e.A05(132361)).A00(loginErrorDataA00);
                            accountLoginSegueCredentials = new AccountLoginSegueTwoFacAuth(loginErrorDataA00, string3, "", string2, string, z2);
                        } else if (!intent3.getBooleanExtra("bloks_redirect_to_2fa", false) || intent3.getBooleanExtra("TwoFA", false)) {
                            accountLoginSegueCredentials = new AccountLoginSegueTOSAcceptance();
                        } else {
                            LoginErrorData loginErrorDataA002 = LoginErrorData.A00(getIntent().getStringExtra("2fa_checkpoints_payload_error"));
                            String str = loginErrorDataA002.A07;
                            String str2 = loginErrorDataA002.A03;
                            AccountLoginSegueCheckpoint accountLoginSegueCheckpoint = new AccountLoginSegueCheckpoint(EnumC46585MGs.A04, true);
                            accountLoginSegueCheckpoint.A02 = str;
                            accountLoginSegueCheckpoint.A01 = str2;
                            accountLoginSegueCheckpoint.A03 = true;
                            accountLoginSegueCredentials = accountLoginSegueCheckpoint;
                        }
                    }
                }
            }
            accountLoginSegueCredentials.A06(A2g(), this);
            AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(c0m4), "AccountLoginActivityFlowStart");
        }
        AccountSwitchPerfLogger accountSwitchPerfLoggerA082 = AbstractC44810L6p.A08(c0m4);
        A2g();
        AccountSwitchPerfLogger.A01(accountSwitchPerfLoggerA082, "AccountLoginActivityCreated_end");
        this.A0O.get();
        if (C40701qF.A00(this, A2g())) {
            ((C82503sC) this.A0N.get()).A06();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(this.A0M), "AccountLoginActivityLaunched_end");
        super.A32(bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x00ac, code lost:
    
        if (r0.A00 != null) goto L118;
     */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        MQZ mqz;
        MQZ mqz2;
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            if ((A2g() == null || ((FbUserSessionImpl) A2g()).A04) && i2 != 0) {
                if (i2 == -1) {
                    if (intent == null || intent.getStringExtra("fragment_title") == null || !intent.getStringExtra("fragment_title").equals("Facebook")) {
                        C0M4 c0m4 = this.A0H;
                        if (c0m4 != null && (mqz = ((C48251My1) c0m4.get()).A00) != null && mqz.A01 != null && (mqz2 = ((C48251My1) this.A0H.get()).A00) != null && mqz2.A00 != null) {
                            MQZ mqz3 = ((C48251My1) this.A0H.get()).A00;
                            String str = mqz3 == null ? null : mqz3.A01;
                            MQZ mqz4 = ((C48251My1) this.A0H.get()).A00;
                            String str2 = mqz4 == null ? null : mqz4.A00;
                            AccountLoginSegueClearCheckpoint accountLoginSegueClearCheckpoint = new AccountLoginSegueClearCheckpoint(EnumC46585MGs.A05, true);
                            accountLoginSegueClearCheckpoint.A01 = str;
                            accountLoginSegueClearCheckpoint.A00 = str2;
                            accountLoginSegueClearCheckpoint.A06(A2g(), this);
                            return;
                        }
                        C0M4 c0m42 = this.A0H;
                        if (c0m42 != null) {
                            MQZ mqz5 = ((C48251My1) c0m42.get()).A00;
                            if (mqz5 != null) {
                                if (mqz5.A01 == null) {
                                }
                            }
                            MQZ mqz6 = ((C48251My1) this.A0H.get()).A00;
                            if (mqz6 != null) {
                            }
                        }
                    }
                }
            }
            onBackPressed();
            return;
        }
        Fragment fragmentA0X = BH4().A0X(R.id._name_removed__res_0x7f0b08f6);
        if (fragmentA0X != null) {
            fragmentA0X.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-2049540887);
        super.onPause();
        this.A0D = false;
        C0DX.A07(1527579235, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(676766142);
        super.onResume();
        this.A0D = true;
        if (this.A0E) {
            this.A0E = false;
            EnumC46585MGs enumC46585MGs = this.A0A;
            if (enumC46585MGs != null) {
                runOnUiThread(new OBH(this, enumC46585MGs));
                this.A0A = null;
            }
        }
        ((C056302e) C272118f.A01(66309)).A00("logged_out_bloks_playground_toggle");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0DX.A07(1799943965, iA00);
    }
}
