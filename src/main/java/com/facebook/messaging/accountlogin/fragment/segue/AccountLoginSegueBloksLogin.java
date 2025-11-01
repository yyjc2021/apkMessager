package com.facebook.messaging.accountlogin.fragment.segue;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.analytics.ttrc.surface.maa.event.LaunchCAAStartupScreen;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44809L6o;
import p000X.AbstractC47637Mlg;
import p000X.AbstractC48517N8k;
import p000X.AbstractC85643yp;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1ON;
import p000X.C1YB;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C36537HXq;
import p000X.C3K5;
import p000X.C41681Jlg;
import p000X.C43231KbI;
import p000X.C44955LEa;
import p000X.C49946O5f;
import p000X.C50c;
import p000X.C50d;
import p000X.C85633yo;
import p000X.C85863zD;
import p000X.ECF;
import p000X.ECG;
import p000X.EnumC44982LFw;
import p000X.EnumC46585MGs;
import p000X.HXU;
import p000X.InterfaceC50460OTs;
import p000X.JSS;
import p000X.JXA;
import p000X.L7U;
import p000X.L7Y;
import p000X.LFq;
import p000X.LG4;
import p000X.MJ6;
import p000X.MJA;
import p000X.MJG;
import p000X.NNI;
import p000X.RunnableC43042KVq;

/* loaded from: classes8.dex */
public final class AccountLoginSegueBloksLogin extends AccountLoginSegueBase {
    public int A00;
    public NNI A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;

    public AccountLoginSegueBloksLogin() {
        super(EnumC46585MGs.A03, true);
        this.A00 = 1;
        this.A03 = ECG.A0M();
        this.A02 = C271818c.A00(16437);
        this.A04 = C271918d.A00(16430);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A00(FbUserSession fbUserSession, AccountLoginSegueBloksLogin accountLoginSegueBloksLogin, InterfaceC50460OTs interfaceC50460OTs) throws PackageManager.NameNotFoundException {
        AccountLoginActivity accountLoginActivity = (AccountLoginActivity) interfaceC50460OTs;
        accountLoginSegueBloksLogin.A01 = (NNI) AbstractC272018e.A07(accountLoginActivity, 115613);
        HXU.A00(accountLoginActivity);
        C85863zD c85863zD = (C85863zD) AbstractC272018e.A05(115611);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        HashMap mapA00 = AbstractC48517N8k.A00(accountLoginActivity, fbUserSession, fbSharedPreferencesA0W, accountLoginActivity.A0C);
        String strA0e = C18O.A0e();
        mapA00.put("qpl_join_id", strA0e);
        mapA00.put("disable_auto_login", Boolean.valueOf(fbSharedPreferencesA0W.Ac7(AbstractC47637Mlg.A0D, false)));
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        AbstractC85643yp.A00(quickPerformanceLogger, new C85633yo(strA0e, true), TimeUnit.NANOSECONDS, 896612552, 0, -1L, true);
        Activity activity = (Activity) interfaceC50460OTs;
        quickPerformanceLogger.markerAnnotate(896612552, "is_from_account_switcher", activity.getIntent().getBooleanExtra("caa_add_account_flow", false));
        if (C85863zD.A00(c85863zD, false) >= 0) {
            String strA00 = MJG.A0T.A00(C85863zD.A00(c85863zD, true));
            C24750yX.A0C(strA00);
            mapA00.put("layered_homepage_experiment_group", strA00);
            quickPerformanceLogger.markerAnnotate(896612552, "layered_design_experiment_group", strA00);
        }
        C0M4 c0m4 = c85863zD.A01.A00;
        C44955LEa c44955LEa = (C44955LEa) c0m4.get();
        MJG mjg = MJG.A0P;
        int iA03 = c44955LEa.A03(mjg, true);
        String str = iA03 != 0 ? iA03 != 1 ? iA03 != 2 ? "" : "nonrecursive_interstitial_v4" : "recursive_interstitial_v4" : "control_v4";
        if (!str.isEmpty()) {
            int iA032 = ((C44955LEa) c0m4.get()).A03(mjg, false);
            mapA00.put("use_auto_login_interstitial", Boolean.valueOf(iA032 == 1 || iA032 == 2));
            mapA00.put("disable_recursive_auto_login_interstitial", Boolean.valueOf(((C44955LEa) c0m4.get()).A03(mjg, true) == 2));
            mapA00.put("auto_login_interstitial_experiment_group_name", str);
            quickPerformanceLogger.markerAnnotate(896612552, "m4a_auto_login_interstitial_v1", str);
        }
        if (C18N.A1X(C18N.A0N(accountLoginSegueBloksLogin.A03), 18310678238615635L)) {
            ((JXA) C28231Dh.A01(accountLoginActivity, 115614)).A01(fbUserSession, "maa_fbmsgr_fallback_login_screen_behavior.always_show_fallback_screen is on");
        } else if (interfaceC50460OTs instanceof Activity) {
            String strBGH = fbSharedPreferencesA0W.BGH(C1YB.A01);
            fbSharedPreferencesA0W.BGH(C1YB.A00);
            if (activity.getIntent().getBooleanExtra("flow_from_fb4a_redirect", false)) {
                activity.getIntent().removeExtra("flow_from_fb4a_redirect");
                mapA00.put("deeplink_auto_login_credential_type", AbstractC44809L6o.A00(413));
            }
            C50d c50dA00 = C50c.A00(accountLoginActivity);
            if (c50dA00.A01 && c50dA00.A02) {
                MJA mja = LG4.A0Y;
                MJ6 mj6 = LG4.A0a;
                Integer num = C0RG.A0C;
                LFq lFq = LFq.A04;
                EnumC44982LFw enumC44982LFw = EnumC44982LFw.A05;
                C49946O5f c49946O5fA0a = AbstractC36438HSt.A0a(L7U.A03(mja, mj6, num));
                C36537HXq c36537HXq = new C36537HXq(null, 13784, 10);
                c36537HXq.A06.put(45, "CAA_OXYGEN_PRELOADS_TERMS_OF_SERVICE_SCREEN");
                HashMap mapA01 = C3K5.A01(mapA00);
                HashMap mapA0w = AnonymousClass001.A0w();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                c36537HXq.A0K();
                L7Y.A00(accountLoginActivity, c49946O5fA0a, c36537HXq, null, null, "com.bloks.www.caa.login.oxygen_preloads_terms_of_service", "CAA_OXYGEN_PRELOADS_TERMS_OF_SERVICE_SCREEN", arrayListA0t, mapA0w2, mapA0w, mapA01, 719983200, 32, false);
            } else {
                AbstractC29281Ij.A0A(strBGH);
                C41681Jlg c41681Jlg = (C41681Jlg) C28231Dh.A01(accountLoginActivity, 115612);
                boolean booleanExtra = activity.getIntent().getBooleanExtra("caa_add_account_flow", false);
                Context context = c41681Jlg.A00;
                if (context instanceof FragmentActivity) {
                    Activity activity2 = (Activity) context;
                    View viewA0B = ECF.A0B(activity2);
                    C24750yX.A0C(viewA0B);
                    if (viewA0B instanceof FrameLayout) {
                        if (!c41681Jlg.A03) {
                            C41681Jlg.A00(c41681Jlg);
                        }
                        if (booleanExtra) {
                            activity2.overridePendingTransition(0, 0);
                        }
                        JSS jss = c41681Jlg.A01;
                        FrameLayout frameLayout = (FrameLayout) viewA0B;
                        C24750yX.A0G(frameLayout, 0);
                        jss.A01.post(new RunnableC43042KVq(frameLayout, jss, false));
                    }
                }
                accountLoginSegueBloksLogin.A00 = 2;
                if (accountLoginSegueBloksLogin.A01 == null) {
                    accountLoginSegueBloksLogin.A01 = (NNI) AbstractC272018e.A07(accountLoginActivity, 115613);
                }
                if (interfaceC50460OTs instanceof FragmentActivity) {
                    QuickPerformanceLogger quickPerformanceLogger2 = (QuickPerformanceLogger) C272118f.A01(16494);
                    quickPerformanceLogger2.markerPoint(896612552, "client_data_fetch_start");
                    accountLoginSegueBloksLogin.A01.A03(accountLoginActivity, fbUserSession, null, new C43231KbI(1, accountLoginActivity, fbUserSession, accountLoginSegueBloksLogin, interfaceC50460OTs, quickPerformanceLogger2, mapA00));
                }
            }
        }
        C1ON.A00().Cjl(new LaunchCAAStartupScreen());
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public int A02() {
        return this.A00;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        return null;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public boolean A06(FbUserSession fbUserSession, InterfaceC50460OTs interfaceC50460OTs) throws PackageManager.NameNotFoundException {
        ((MobileConfigUnsafeContext) C18N.A0N(this.A03)).Ac4(18311069080508932L);
        A00(fbUserSession, this, interfaceC50460OTs);
        return true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
