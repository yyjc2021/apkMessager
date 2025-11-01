package com.facebook.messaging.neue.nux;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22351AkC;
import p000X.AbstractC272018e;
import p000X.AbstractC28041Cc;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC37941kT;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44813L6s;
import p000X.AbstractC47218MeR;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass223;
import p000X.C08290Eo;
import p000X.C09D;
import p000X.C09a;
import p000X.C0A1;
import p000X.C0B9;
import p000X.C0DB;
import p000X.C0DX;
import p000X.C0Kh;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C120075lL;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1DO;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C28051Cd;
import p000X.C28231Dh;
import p000X.C2CD;
import p000X.C2DT;
import p000X.C30721Ph;
import p000X.C36453HTn;
import p000X.C43411vV;
import p000X.C47698Mmi;
import p000X.C47933Mqk;
import p000X.C48098Mtf;
import p000X.C48136MuO;
import p000X.C48873NcU;
import p000X.C51182Of;
import p000X.InterfaceC75383cx;
import p000X.InterfaceC78293kN;
import p000X.InterfaceC882149b;
import p000X.InterfaceC88614Az;
import p000X.InterfaceC89084Dk;
import p000X.InterfaceC90164Io;
import p000X.LSz;
import p000X.MWR;
import p000X.N3U;
import p000X.NMC;
import p000X.NQE;
import p000X.NfI;
import p000X.O8N;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class NeueNuxActivity extends FbFragmentActivity implements InterfaceC882149b, CallerContextable, InterfaceC75383cx, InterfaceC78293kN {
    public static boolean A0H;
    public static final CallerContext A0I = CallerContext.A0A(NeueNuxActivity.class, "nux", "nux_user_tile");
    public static final C28051Cd A0J;
    public static final C28051Cd A0K;
    public static final Set A0L;
    public static final Set A0M;
    public static final C28051Cd A0N;
    public InterfaceC89084Dk A00;
    public FbUserSession A01;
    public InterfaceC88614Az A02;
    public C2DT A03;
    public C0M4 A04;
    public C0M4 A05;
    public C30721Ph A06;
    public N3U A07;
    public NeueNuxNavigableFragmentController A08;
    public NMC A09;
    public NQE A0A;
    public MWR A0B;
    public C51182Of A0C;
    public Set A0D;
    public boolean A0E;
    public C0M4 A0F;
    public AnonymousClass223 A0G;

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A04;
        A0N = C18N.A0S(c28051Cd, "reached_neue_activity/");
        A0K = C18N.A0S(c28051Cd, "oauth_auto_logged_in/");
        A0J = C18N.A0S(c28051Cd, "is_multi_sso_auto_login/");
        A0M = ImmutableSet.A07("logged_in_password_reset", "low_disk_space_warning_flow", "account_switch_flow", "switch_to_new_partial_acc_flow", "contact_import_flow", "deactivations_flow", "ndx_flow", "ndx_flow_internal", "full_nux_flow", "partial_account_flow", "phone_number_flow", "profile_photo_flow", "workchat_nux_flow", "post_phone_reconfirmation_nux_flow", "contact_import_setting_flow", "contact_import_connections_tab_flow", "contact_import_qp_flow", "encrypted_backups_nux_flow", "sessionless_flow", "caa_login_save_credentials_flow", "notifications_permission_nux_flow", "professional_mode_business_tools_nux_flow", "background_account_notification_nux_flow");
        A0L = ImmutableSet.A05("biim_catalog_flow", "business_rtc_flow", "notifications_permission_nux_flow", "business_rtc_call_summary_flow");
    }

    private void A1A(Intent intent, String str, boolean z, boolean z2) {
        User user = (User) AbstractC272018e.A05(66265);
        String str2 = user.A0a.displayName;
        if (str2 != null) {
            AbstractC47218MeR.A00(new C47933Mqk(intent, this), str2, user.A17, null, z, z2).A0x(BH4(), str);
        }
    }

    public static /* synthetic */ void A1B(View view, C0A1 c0a1) {
        int i = 7;
        C08290Eo c08290Eo = c0a1.A00;
        int i2 = c08290Eo.A0C(7).A03;
        int i3 = c08290Eo.A0C(7).A01;
        int i4 = c08290Eo.A0C(7).A02;
        if (view.getRootWindowInsets() != null && view.getRootWindowInsets().isVisible(8)) {
            i = 8;
        }
        int i5 = c08290Eo.A0C(i).A00;
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(view);
        marginLayoutParamsA0i.topMargin = i2;
        marginLayoutParamsA0i.bottomMargin = i5;
        marginLayoutParamsA0i.leftMargin = i3;
        marginLayoutParamsA0i.rightMargin = i4;
        view.setLayoutParams(marginLayoutParamsA0i);
    }

    private void A1C(String str) {
        C18960nH.A0B(NeueNuxActivity.class, "set flow: %1$s", str);
        if (str != null) {
            if (!(C18P.A1Q(98344) ? A0L : A0M).contains(str)) {
                throw AbstractC10760Rg.A04("Tried to set invalid flow: ", str);
            }
            NQE nqe = this.A0A;
            Preconditions.checkNotNull(this.A01);
            nqe.A0F(str);
        }
    }

    public static boolean A1D(NeueNuxActivity neueNuxActivity) {
        AnonymousClass223 anonymousClass223 = neueNuxActivity.A0G;
        Preconditions.checkNotNull(neueNuxActivity.A01);
        InterfaceC90164Io interfaceC90164IoA06 = anonymousClass223.A06();
        C1DO c1do = C1DO.A07;
        C24750yX.A0D(c1do);
        return C18N.A1V(c1do, interfaceC90164IoA06, 36315726605854709L) && neueNuxActivity.A0G.A0G();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof LSz) {
            ((LSz) fragment).A01 = new NfI(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        super.A30(intent);
        String stringExtra = intent.getStringExtra("flow_param");
        if (!C18P.A1Q(98344) || A0L.contains(stringExtra)) {
            Preconditions.checkNotNull(stringExtra);
            Preconditions.checkArgument(stringExtra.equals(this.A0A.A0A), "NeueNuxActivity was started with a flow parameter that doesn't match the existing one.");
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws Resources.NotFoundException {
        super.A31(bundle);
        this.A01 = AbstractC36438HSt.A0Z(this);
        this.A05 = AbstractC93744aC.A0F();
        this.A0F = AbstractC93744aC.A0G();
        this.A04 = AbstractC93744aC.A0H();
        this.A07 = (N3U) AbstractC272018e.A07(this, 132369);
        this.A09 = (NMC) C272118f.A01(132367);
        this.A0A = (NQE) C28231Dh.A01(this, 132370);
        this.A00 = (InterfaceC89084Dk) AbstractC272018e.A05(66269);
        this.A0C = (C51182Of) C272118f.A01(16782);
        this.A03 = (C2DT) C272118f.A01(32785);
        this.A02 = (InterfaceC88614Az) C272118f.A01(147528);
        this.A0D = AbstractC272018e.A0A(16975);
        this.A0G = (AnonymousClass223) C272118f.A01(67219);
        this.A06 = (C30721Ph) AbstractC272018e.A05(67724);
        FbUserSession fbUserSession = this.A01;
        C47698Mmi c47698Mmi = (C47698Mmi) C1Y5.A00("com_facebook_messaging_neue_nux_plugins_interfaces_interactions_NeueNuxOnBackSpec", "All", new Object[]{fbUserSession});
        MWR mwr = new MWR();
        mwr.A00 = c47698Mmi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = mwr;
        ((C36453HTn) C1C7.A04(fbUserSession, 115244)).A01(this);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(this, 66203);
        Window window = getWindow();
        if (window != null) {
            AbstractC272018e.A05(49152);
            C43411vV.A02(window, migColorScheme.BHB());
        }
        if (bundle != null) {
            this.A0E = bundle.getBoolean("isInitialized", false);
            String string = bundle.getString("flow_param");
            if (string == null) {
                C18960nH.A02(NeueNuxActivity.class, "do not have flow param in savedInstanceState");
                string = AbstractC44811L6q.A0X(this, "flow_param");
                C18960nH.A0B(NeueNuxActivity.class, "try to get flow params from intent %s", string);
            }
            A1C(string);
            this.A0A.A09 = (Class) bundle.getSerializable("currentMilestoneClass");
            this.A0A.A0C = bundle.getString("source_param");
            this.A0A.A0B = bundle.getString("qp_id_param");
        } else {
            String strA0X = AbstractC44811L6q.A0X(this, "flow_param");
            if (strA0X == null) {
                C18960nH.A02(NeueNuxActivity.class, "do not have flow param in intent");
            }
            if (!C0DB.A01(this.A0D)) {
                this.A02.DDo(C0RG.A0C, C0RG.A01, new O8N(this), "notifyNuxStarted");
            }
            A1C(strA0X);
            this.A0A.A0C = AbstractC44811L6q.A0X(this, "source_param");
            this.A0A.A0B = AbstractC44811L6q.A0X(this, "qp_id_param");
            boolean zA06 = this.A09.A06(false);
            NMC nmc = this.A09;
            nmc.A04.flowAnnotate(nmc.A00, "nux_flow", strA0X);
            if (zA06) {
                NMC nmc2 = this.A09;
                nmc2.A04.flowAnnotateWithCrucialData(nmc2.A00, "last_point", strA0X);
            }
        }
        setContentView(C01932._name_removed__res_0x7f1e059d);
        C18P.A11(A2e(R.id._name_removed__res_0x7f0b0cf8), migColorScheme);
        Window window2 = getWindow();
        if (window2 != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                C0Kh.A00(window2, false);
                C0B9.A00(A2e(R.id._name_removed__res_0x7f0b0cf6), new C48873NcU(0));
            } else {
                window2.setSoftInputMode(16);
            }
        }
        NeueNuxNavigableFragmentController neueNuxNavigableFragmentController = (NeueNuxNavigableFragmentController) BH4().A0X(R.id._name_removed__res_0x7f0b0cf6);
        if (neueNuxNavigableFragmentController != null) {
            this.A08 = neueNuxNavigableFragmentController;
        }
        ViewerContext viewerContextAx1 = this.A00.Ax1();
        if (viewerContextAx1 != ViewerContext.A01) {
            String str = viewerContextAx1.mUserId;
            int dimensionPixelSize = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190029);
            this.A03.A0C(C2CD.A00(this.A0C.A04(str, dimensionPixelSize, dimensionPixelSize)), A0I);
        }
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(this.A05);
        C30721Ph c30721Ph = this.A06;
        Preconditions.checkNotNull(this.A01);
        if ("auth_messenger_page_to_admin_account_switch".equals(fbSharedPreferencesA0Q.BGI(c30721Ph.A00(), null))) {
            C120075lL c120075lL = (C120075lL) AbstractC272018e.A07(this, 82453);
            Preconditions.checkNotNull(this.A01);
            c120075lL.A00(null);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC882149b
    public boolean AOM() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC882149b
    public boolean AON() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        N3U n3u;
        String strA00;
        boolean zA0B;
        AbstractC08940Hq.A00(this);
        NeueNuxNavigableFragmentController neueNuxNavigableFragmentController = this.A08;
        if (neueNuxNavigableFragmentController == null || neueNuxNavigableFragmentController.A1X()) {
            n3u = this.A07;
            Preconditions.checkNotNull(this.A01);
            strA00 = AbstractC22351AkC.A00(741);
        } else {
            if (this.A0A.A0H()) {
                C48136MuO c48136MuO = this.A0B.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c48136MuO.A02;
                c1ye.A05("messaging.neue.nux.interactions.NeueNuxOnBackSpec", "onBackPressed");
                try {
                    if (C48136MuO.A00(c48136MuO)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.neue.nux.interactions.mobile.impl.GoToLauncherImpl", "onBackPressed");
                        try {
                            try {
                                Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(12));
                                intentA08.addCategory(AbstractC93724aA.A00(11));
                                intentA08.setFlags(268435456);
                                try {
                                    zA0B = C09a.A00().A06().A0B(this, intentA08);
                                } catch (AndroidRuntimeException unused) {
                                    zA0B = false;
                                }
                                if (zA0B) {
                                    this.A0E = false;
                                    n3u = this.A07;
                                    Preconditions.checkNotNull(this.A01);
                                    strA00 = "blocking_back_press_exit";
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } finally {
                            C18P.A18(c1ye);
                        }
                    }
                    if (this.A0B.A00()) {
                        this.A0E = false;
                        N3U n3u2 = this.A07;
                        Preconditions.checkNotNull(this.A01);
                        N3U.A00(n3u2, "blocking_back_press_exit", null);
                        finishAffinity();
                        return;
                    }
                    return;
                } finally {
                    c1ye.A00();
                }
            }
            super.onBackPressed();
            n3u = this.A07;
            Preconditions.checkNotNull(this.A01);
            strA00 = "non_blocking_back_press_exit";
        }
        N3U.A00(n3u, strA00, null);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1175995394);
        super.onResume();
        if (!C18P.A1Q(66281)) {
            NQE nqe = this.A0A;
            if (nqe.A0H() && !nqe.A0G()) {
                C18N.A0I(this.A0F).DBH(C09D.A00("NeueNuxActivity resumed with NUX already completed t6665272", ""));
                finish();
            }
        }
        C0DX.A07(-1334964137, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("isInitialized", this.A0E);
        bundle.putSerializable("currentMilestoneClass", this.A0A.A09);
        bundle.putString("flow_param", this.A0A.A0A);
        bundle.putString("source_param", this.A0A.A0C);
        bundle.putString("qp_id_param", this.A0A.A0B);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStart() {
        NeueNuxNavigableFragmentController neueNuxNavigableFragmentController;
        NeueNuxNavigableFragmentController neueNuxNavigableFragmentController2;
        int iA00 = C0DX.A00(-65116448);
        super.onStart();
        A0H = true;
        if (!this.A0E) {
            Intent intentA0E = this.A0A.A0E(this.A01, new C48098Mtf(null, null, AbstractC44813L6s.A0J(C18O.A0O(), Integer.toString(2), "nux_variation_test_version"), null));
            if (!A1D(this) && (neueNuxNavigableFragmentController2 = this.A08) != null) {
                LSz.A02(intentA0E, neueNuxNavigableFragmentController2, null);
            }
            this.A0E = true;
            C18N.A1I(C18P.A0V(this.A05), A0N, true);
            String action = intentA0E.getAction();
            Preconditions.checkNotNull(action);
            if (!action.equals("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE")) {
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(this.A05);
                C28051Cd c28051Cd = AbstractC37941kT.A0M;
                boolean zAc7 = fbSharedPreferencesA0Q.Ac7(c28051Cd, false);
                FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(this.A05);
                if (zAc7) {
                    C18N.A1I(fbSharedPreferencesA0Q2.edit(), c28051Cd, false);
                    A1A(intentA0E, "SSO_auto_login_bottom_sheet", false, C18N.A0Q(this.A05).Ac7(A0J, false));
                } else {
                    C28051Cd c28051Cd2 = A0K;
                    if (fbSharedPreferencesA0Q2.Ac7(c28051Cd2, false)) {
                        C18N.A1I(C18P.A0V(this.A05), c28051Cd2, false);
                        A1A(intentA0E, C18M.A00(1930), true, false);
                    } else if (A1D(this) && (neueNuxNavigableFragmentController = this.A08) != null) {
                        LSz.A02(intentA0E, neueNuxNavigableFragmentController, null);
                    }
                }
            }
        }
        C0DX.A07(1555748126, iA00);
    }
}
