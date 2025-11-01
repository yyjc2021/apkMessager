package com.facebook.zero.service;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.facebook.zero.common.util.CarrierAndSimMccMnc;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10200Or;
import p000X.AbstractC10760Rg;
import p000X.AbstractC158517c5;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36434HSp;
import p000X.AbstractC41861sQ;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass498;
import p000X.C0CS;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C1F6;
import p000X.C1O2;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C28051Cd;
import p000X.C28991He;
import p000X.C33651cP;
import p000X.C34067G3b;
import p000X.C36881iW;
import p000X.C40691qE;
import p000X.C41712JmH;
import p000X.C41771sF;
import p000X.C42033JuD;
import p000X.C43288KcI;
import p000X.C48c;
import p000X.C57422hk;
import p000X.C64352vo;
import p000X.C7IB;
import p000X.C7IC;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C84883x4;
import p000X.G3a;
import p000X.H8K;
import p000X.HQV;
import p000X.InterfaceC76493fQ;
import p000X.InterfaceC90234Iy;
import p000X.JXG;
import p000X.KIJ;
import p000X.KJL;
import p000X.MDo;

/* loaded from: classes4.dex */
public final class ZeroInterstitialEligibilityManager extends AbstractC158517c5 {
    public static final String A0J = AbstractC10760Rg.A0Z("ZeroInterstitialEligibilityManager", ".ZeroOptin");
    public static final List A0K = ImmutableList.m420of((Object) "flex_to_olympus_transition_nux", (Object) "autoflex_to_olympus_transition_nux", (Object) "transition_out_from_olympus_nux_to_flex", (Object) "transition_out_from_olympus_nux_to_auto_flex", (Object) "zorp_to_new_res_transition", (Object) "new_res_to_zorp_transition", (Object) "show_transition_screen", (Object) "transition_to_zorp_flex_nux", (Object) "zorp_flex_to_flex_transition_nux", (Object) "transition_from_f_af_to_videos_in_zorp");
    public ListenableFuture A00;
    public final Context A01;
    public final C0M4 A02;
    public final C0M4 A03 = new C271818c(65727);
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A0I;

    public ZeroInterstitialEligibilityManager() {
        this.A0I = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 16826);
        this.A0F = new C271818c(16825);
        this.A0D = new C271818c(65725);
        this.A04 = new C271818c(65663);
        this.A0A = new C271818c(16674);
        this.A0E = new C271818c(16421);
        this.A08 = new C271818c(101306);
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A05 = new C271818c(16702);
        this.A07 = new C271818c(115179);
        this.A02 = new C271818c(131160);
        this.A06 = new C271918d(65997);
        this.A0H = new C271818c(99698);
        this.A0B = new C271818c(115182);
        this.A0G = new C271818c(99699);
        this.A0C = new C271818c(16676);
        this.A09 = new C271818c(147462);
    }

    public static C84793wt A00(GraphQlQueryParamSet graphQlQueryParamSet, C84783ws c84783ws) {
        c84783ws.A00 = graphQlQueryParamSet;
        C1F6 c1f6 = new C1F6();
        c1f6.A08(-338181066);
        c1f6.A08(1735518709);
        c1f6.A08(109250890);
        c1f6.build();
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        C24750yX.A0F(c84793wtA00);
        return c84793wtA00;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r13v0 com.facebook.zero.service.ZeroInterstitialEligibilityManager) */
    /* JADX WARN: Removed duplicated region for block: B:101:0x018b A[Catch: all -> 0x022c, TryCatch #0 {, blocks: (B:64:0x0002, B:66:0x0013, B:68:0x001c, B:70:0x0028, B:72:0x0034, B:73:0x0047, B:75:0x004e, B:77:0x005a, B:78:0x0070, B:79:0x0076, B:81:0x008b, B:82:0x00a2, B:84:0x00c9, B:88:0x00dd, B:90:0x00ef, B:91:0x00fa, B:93:0x012e, B:106:0x01e8, B:107:0x0206, B:109:0x020c, B:110:0x021c, B:102:0x01be, B:104:0x01d6, B:105:0x01df, B:97:0x013b, B:98:0x015b, B:101:0x018b, B:99:0x017e), top: B:116:0x0002, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d6 A[Catch: all -> 0x022c, TryCatch #0 {, blocks: (B:64:0x0002, B:66:0x0013, B:68:0x001c, B:70:0x0028, B:72:0x0034, B:73:0x0047, B:75:0x004e, B:77:0x005a, B:78:0x0070, B:79:0x0076, B:81:0x008b, B:82:0x00a2, B:84:0x00c9, B:88:0x00dd, B:90:0x00ef, B:91:0x00fa, B:93:0x012e, B:106:0x01e8, B:107:0x0206, B:109:0x020c, B:110:0x021c, B:102:0x01be, B:104:0x01d6, B:105:0x01df, B:97:0x013b, B:98:0x015b, B:101:0x018b, B:99:0x017e), top: B:116:0x0002, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020c A[Catch: all -> 0x022c, LOOP:0: B:107:0x0206->B:109:0x020c, LOOP_END, TryCatch #0 {, blocks: (B:64:0x0002, B:66:0x0013, B:68:0x001c, B:70:0x0028, B:72:0x0034, B:73:0x0047, B:75:0x004e, B:77:0x005a, B:78:0x0070, B:79:0x0076, B:81:0x008b, B:82:0x00a2, B:84:0x00c9, B:88:0x00dd, B:90:0x00ef, B:91:0x00fa, B:93:0x012e, B:106:0x01e8, B:107:0x0206, B:109:0x020c, B:110:0x021c, B:102:0x01be, B:104:0x01d6, B:105:0x01df, B:97:0x013b, B:98:0x015b, B:101:0x018b, B:99:0x017e), top: B:116:0x0002, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013b A[Catch: all -> 0x022c, TRY_LEAVE, TryCatch #0 {, blocks: (B:64:0x0002, B:66:0x0013, B:68:0x001c, B:70:0x0028, B:72:0x0034, B:73:0x0047, B:75:0x004e, B:77:0x005a, B:78:0x0070, B:79:0x0076, B:81:0x008b, B:82:0x00a2, B:84:0x00c9, B:88:0x00dd, B:90:0x00ef, B:91:0x00fa, B:93:0x012e, B:106:0x01e8, B:107:0x0206, B:109:0x020c, B:110:0x021c, B:102:0x01be, B:104:0x01d6, B:105:0x01df, B:97:0x013b, B:98:0x015b, B:101:0x018b, B:99:0x017e), top: B:116:0x0002, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A01(ZeroInterstitialEligibilityManager zeroInterstitialEligibilityManager, String str, String str2, String str3, boolean z) {
        C0M4 c0m4;
        Context context;
        Intent intentAu8;
        JSONObject jSONObjectA15;
        JSONObject jSONObjectA152;
        Iterator itA12;
        C41712JmH c41712JmH;
        synchronized (zeroInterstitialEligibilityManager) {
            if (!((InterfaceC76493fQ) zeroInterstitialEligibilityManager.A0C.get()).BVX() && !str3.equals("bookmark") && (AbstractC36434HSp.A00(261).equals(str2) || AbstractC36434HSp.A00(262).equals(str2))) {
                ((ZeroBalancePingController) zeroInterstitialEligibilityManager.A0F.get()).A07(C18M.A00(523));
            } else if (!AbstractC29281Ij.A09(str)) {
                if (!AbstractC93734aB.A0O(zeroInterstitialEligibilityManager.A0D).A0J()) {
                    c41712JmH = (C41712JmH) zeroInterstitialEligibilityManager.A07.get();
                    C41712JmH.A00(c41712JmH).flowEndFail(c41712JmH.A00, "optin_display_error_user_not_in_app", "The App is in the background");
                } else if (((C57422hk) zeroInterstitialEligibilityManager.A0I.get()).A02().equals("none")) {
                    c41712JmH = (C41712JmH) zeroInterstitialEligibilityManager.A07.get();
                    C41712JmH.A00(c41712JmH).flowEndFail(c41712JmH.A00, "optin_display_error_no_network", "No network");
                } else {
                    C28991He c28991HeA0N = C18O.A0N();
                    C28051Cd c28051CdA0T = C18N.A0T(c28991HeA0N.A0s);
                    C0M4 c0m42 = zeroInterstitialEligibilityManager.A04;
                    long jAxM = C18N.A0Q(c0m42).AxM(c28051CdA0T, 0L);
                    C0M4 c0m43 = zeroInterstitialEligibilityManager.A02;
                    boolean zA1S = AbstractC93754aD.A1S((C18P.A0D(c0m43) > (jAxM + 86400000) ? 1 : (C18P.A0D(c0m43) == (jAxM + 86400000) ? 0 : -1)));
                    FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
                    C0K4 c0k4 = c28991HeA0N.A0C;
                    boolean zAc7 = fbSharedPreferencesA0Q.Ac7(C18N.A0T(c0k4), false);
                    if (!zA1S || z) {
                        if (zAc7) {
                        }
                        C48c c48cA0V = C18P.A0V(c0m42);
                        c48cA0V.CkB(c28051CdA0T, C18P.A0D(c0m43));
                        c48cA0V.commit();
                        c0m4 = zeroInterstitialEligibilityManager.A08;
                        HQV hqv = (HQV) c0m4.get();
                        context = zeroInterstitialEligibilityManager.A01;
                        intentAu8 = hqv.Au8(context, str);
                        if (!((C41771sF) zeroInterstitialEligibilityManager.A05.get()).A0R(C1BN.A01(), C18M.A00(509)) || str3.equals("bookmark")) {
                            String str4 = A0J;
                            intentAu8 = ((HQV) c0m4.get()).Au8(context, AbstractC10760Rg.A0Z(C33651cP.A1C, C18M.A00(223)));
                            jSONObjectA15 = AnonymousClass001.A15();
                            jSONObjectA152 = AnonymousClass001.A15();
                            try {
                                jSONObjectA15.put("analytics_module", "zero_optin_interstitial");
                                jSONObjectA15.put("pull-to-refresh-enabled", false);
                                jSONObjectA15.put("hide-search-field", true);
                                jSONObjectA15.put("hide-navbar", true);
                                jSONObjectA152.put("entry_point", str3);
                            } catch (JSONException unused) {
                                C18N.A0I(zeroInterstitialEligibilityManager.A03).DBI(str4, "Unable to construct NT screen params.");
                            }
                            if (intentAu8 != null) {
                                intentAu8.putExtra(MDo.__redex_internal_original_name, C42033JuD.A02("/zero/fb/optin/dialtone_optin/")).putExtra("q", C42033JuD.A02(jSONObjectA152.toString())).putExtra("a", C42033JuD.A02(jSONObjectA15.toString()));
                                intentAu8.putExtra(AbstractC36434HSp.A00(421), false);
                                C18N.A1I(C18P.A0V(c0m42), C18N.A0T(((AnonymousClass498) AbstractC272018e.A05(69207)).A09), false);
                                if (z) {
                                    intentAu8.putExtra("location", "bookmark");
                                }
                                intentAu8.addFlags(268435456);
                                AbstractC10200Or.A09(context, intentAu8);
                            }
                            C41712JmH c41712JmH2 = (C41712JmH) zeroInterstitialEligibilityManager.A07.get();
                            C43288KcI c43288KcI = new C43288KcI(zeroInterstitialEligibilityManager, str2, str);
                            PointEditor pointEditorMarkPointWithEditor = C41712JmH.A00(c41712JmH2).markPointWithEditor(c41712JmH2.A00, "optin_display_error_invalid_uri");
                            itA12 = AnonymousClass001.A12(c43288KcI);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                pointEditorMarkPointWithEditor.addPointData(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                            }
                            pointEditorMarkPointWithEditor.markerEditingCompleted();
                            C41712JmH.A00(c41712JmH2).flowEndSuccess(c41712JmH2.A00);
                            c41712JmH2.A00 = 0L;
                        } else {
                            if (intentAu8 == null) {
                                C41712JmH c41712JmH22 = (C41712JmH) zeroInterstitialEligibilityManager.A07.get();
                                C43288KcI c43288KcI2 = new C43288KcI(zeroInterstitialEligibilityManager, str2, str);
                                PointEditor pointEditorMarkPointWithEditor2 = C41712JmH.A00(c41712JmH22).markPointWithEditor(c41712JmH22.A00, "optin_display_error_invalid_uri");
                                itA12 = AnonymousClass001.A12(c43288KcI2);
                                while (itA12.hasNext()) {
                                }
                                pointEditorMarkPointWithEditor2.markerEditingCompleted();
                                C41712JmH.A00(c41712JmH22).flowEndSuccess(c41712JmH22.A00);
                                c41712JmH22.A00 = 0L;
                            }
                            C18N.A1I(C18P.A0V(c0m42), C18N.A0T(((AnonymousClass498) AbstractC272018e.A05(69207)).A09), false);
                            if (z) {
                            }
                            intentAu8.addFlags(268435456);
                            AbstractC10200Or.A09(context, intentAu8);
                        }
                    } else if (!zAc7) {
                        ((C41712JmH) zeroInterstitialEligibilityManager.A07.get()).A01("optin_interstitial_already_seen_within_one_day");
                    }
                    C18P.A0V(c0m42).putBoolean(C18N.A0T(c0k4), false);
                    C48c c48cA0V2 = C18P.A0V(c0m42);
                    c48cA0V2.CkB(c28051CdA0T, C18P.A0D(c0m43));
                    c48cA0V2.commit();
                    c0m4 = zeroInterstitialEligibilityManager.A08;
                    HQV hqv2 = (HQV) c0m4.get();
                    context = zeroInterstitialEligibilityManager.A01;
                    intentAu8 = hqv2.Au8(context, str);
                    if (((C41771sF) zeroInterstitialEligibilityManager.A05.get()).A0R(C1BN.A01(), C18M.A00(509))) {
                        String str42 = A0J;
                        intentAu8 = ((HQV) c0m4.get()).Au8(context, AbstractC10760Rg.A0Z(C33651cP.A1C, C18M.A00(223)));
                        jSONObjectA15 = AnonymousClass001.A15();
                        jSONObjectA152 = AnonymousClass001.A15();
                        jSONObjectA15.put("analytics_module", "zero_optin_interstitial");
                        jSONObjectA15.put("pull-to-refresh-enabled", false);
                        jSONObjectA15.put("hide-search-field", true);
                        jSONObjectA15.put("hide-navbar", true);
                        jSONObjectA152.put("entry_point", str3);
                        if (intentAu8 != null) {
                        }
                        C41712JmH c41712JmH222 = (C41712JmH) zeroInterstitialEligibilityManager.A07.get();
                        C43288KcI c43288KcI22 = new C43288KcI(zeroInterstitialEligibilityManager, str2, str);
                        PointEditor pointEditorMarkPointWithEditor22 = C41712JmH.A00(c41712JmH222).markPointWithEditor(c41712JmH222.A00, "optin_display_error_invalid_uri");
                        itA12 = AnonymousClass001.A12(c43288KcI22);
                        while (itA12.hasNext()) {
                        }
                        pointEditorMarkPointWithEditor22.markerEditingCompleted();
                        C41712JmH.A00(c41712JmH222).flowEndSuccess(c41712JmH222.A00);
                        c41712JmH222.A00 = 0L;
                    }
                }
                c41712JmH.A00 = 0L;
            }
        }
    }

    public final synchronized void A02(Context context, String str, String str2) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C0M4 c0m4 = this.A0A;
        if (!(((C40691qE) c0m4.get()).A06("dialtone_optin") ? C18P.A1Q(114732) : ((C40691qE) c0m4.get()).A06("optin_group_interstitial"))) {
            if (!((C40691qE) c0m4.get()).A06("autoflex_jumpstart_nux")) {
                if (!((C40691qE) c0m4.get()).A06("flex_optout_nux")) {
                    if (((C40691qE) c0m4.get()).A05("zorp_res_user")) {
                        ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36310632784135151L);
                    }
                    C40691qE c40691qE = (C40691qE) c0m4.get();
                    Iterator it = A0K.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String str3 = (String) it.next();
                        if (c40691qE.A06(str3)) {
                            if (str3 != null) {
                                boolean zA1X = C18N.A1X(C1CO.A08(), 36310632790098993L);
                                boolean zA1X2 = C18N.A1X(C1CO.A08(), 36310632790164530L);
                                if (zA1X) {
                                    KIJ kij = new KIJ(fbUserSessionA06, this, str3, str2);
                                    C1O2 c1o2A00 = AbstractC41861sQ.A00();
                                    C0M4 c0m42 = this.A05;
                                    ((C41771sF) c0m42.get()).A0M(kij);
                                    ((C41771sF) c0m42.get()).A0O(c1o2A00, "transition_nux_trigger");
                                }
                                if (zA1X2) {
                                    JXG jxg = (JXG) this.A0B.get();
                                    Context contextA00 = FbInjector.A00();
                                    C0M4 c0m43 = this.A06;
                                    jxg.A00(contextA00, fbUserSessionA06, str3, C36881iW.A04(c0m43), ((C36881iW) c0m43.get()).A0G(C36881iW.A02(), ""), ((C36881iW) c0m43.get()).A0C(AbstractC41861sQ.A00()), str2);
                                }
                            }
                        }
                    }
                } else {
                    G3a g3a = (G3a) this.A0G.get();
                    Context contextA002 = FbInjector.A00();
                    if (!AbstractC93734aB.A0S(g3a.A01).A0R() && !g3a.A00.getAndSet(true)) {
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        graphQlQueryParamSetA0U.A06(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, "flex_optout_nux");
                        graphQlQueryParamSetA0U.A01(((C84883x4) g3a.A03.get()).A00(), "nt_context");
                        C84793wt c84793wtA00 = A00(graphQlQueryParamSetA0U, new C84783ws(C7IB.class, null, "FetchZeroFlexOptoutNuxQuery", null, "fbandroid", null, -1817361256, 0, 2515122402L, 2515122402L, false, true));
                        C1OB c1ob = (C1OB) C1C7.A04(fbUserSessionA06, 16586);
                        AbstractC93734aB.A1N(c84793wtA00, 453586272481763L);
                        C1E6.A0E(new H8K(6, contextA002, fbUserSessionA06, g3a), c1ob.A06(c84793wtA00), (Executor) C272118f.A01(16436));
                    }
                }
            } else {
                C34067G3b c34067G3b = (C34067G3b) this.A0H.get();
                Context contextA003 = FbInjector.A00();
                if (!c34067G3b.A00.getAndSet(true)) {
                    GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U2.A01(((C84883x4) c34067G3b.A03.get()).A00(), "nt_context");
                    C84793wt c84793wtA002 = A00(graphQlQueryParamSetA0U2, new C84783ws(C7IC.class, null, "ZeroJumpstartNuxIntentQuery", null, "fbandroid", null, -1793549142, 0, 692383488L, 692383488L, false, true));
                    C1OB c1ob2 = (C1OB) C1C7.A04(fbUserSessionA06, 16586);
                    AbstractC93734aB.A1N(c84793wtA002, 453586272481763L);
                    C1E6.A0C(c34067G3b.A01, new H8K(7, contextA003, fbUserSessionA06, c34067G3b), c1ob2.A06(c84793wtA002));
                }
            }
        } else {
            A03(fbUserSessionA06, false, str);
        }
    }

    public final void A03(FbUserSession fbUserSession, boolean z, String str) throws NumberFormatException {
        C0M4 c0m4 = this.A0A;
        if (AbstractC93734aB.A0t(c0m4).A06("optin_group_interstitial") && AbstractC93734aB.A0t(c0m4).A06("freemium_models") && C18N.A1X(C1CO.A08(), 36310632788067355L)) {
            return;
        }
        if (!str.equals("bookmark") && !str.equals("content_missing")) {
            C28991He c28991HeA0N = C18O.A0N();
            C0M4 c0m42 = this.A04;
            if (!C18N.A0Q(c0m42).Ac7(C18N.A0T(c28991HeA0N.A0C), false)) {
                if (C18P.A0D(this.A02) < C18O.A06(C18N.A0Q(c0m42), C18N.A0T(c28991HeA0N.A0s)) + 86400000) {
                    return;
                }
            }
        }
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        synchronized (this) {
            ListenableFuture listenableFuture = this.A00;
            if (listenableFuture != null) {
                boolean z2 = !listenableFuture.isDone();
                if (z2 && !z) {
                    ((C41712JmH) this.A07.get()).A02("optin_graphql_refetch_aborted");
                    synchronized (this) {
                    }
                    return;
                }
            }
            synchronized (this) {
                ListenableFuture listenableFuture2 = this.A00;
                if (listenableFuture2 != null) {
                    listenableFuture2.cancel(true);
                }
            }
            C0M4 c0m43 = this.A06;
            String strA04 = C36881iW.A04(c0m43);
            String strA0C = ((C36881iW) c0m43.get()).A0C(AbstractC41861sQ.A00());
            if (strA0C == null) {
                strA0C = "";
            }
            C0M4 c0m44 = this.A07;
            C41712JmH c41712JmH = (C41712JmH) c0m44.get();
            if (c41712JmH.A00 != 0) {
                C41712JmH.A00(c41712JmH).flowMarkPoint(c41712JmH.A00, "optin_flow_cancelled", str);
                C41712JmH.A00(c41712JmH).flowEndCancel(c41712JmH.A00, CancelReason.SYSTEM_CANCELLED);
            }
            c41712JmH.A00 = C41712JmH.A00(c41712JmH).generateNewFlowId(238957094);
            C18O.A1I(C41712JmH.A00(c41712JmH), str, c41712JmH.A00, true);
            C41712JmH.A00(c41712JmH).flowAnnotate(c41712JmH.A00, "carrier_id", strA04);
            C41712JmH.A00(c41712JmH).flowAnnotate(c41712JmH.A00, "eligibility_hash", strA0C);
            C28991He c28991HeA0N2 = C18O.A0N();
            C0M4 c0m45 = this.A04;
            if (C18P.A0D(this.A02) < C18N.A0Q(c0m45).AxM(C18N.A0T(c28991HeA0N2.A0p), 0L) + 3600000) {
                String strBGI = C18N.A0Q(c0m45).BGI(C18N.A0T(c28991HeA0N2.A0q), "");
                if ("ZeroDefaultOptin".equals(strBGI)) {
                    boolean zEquals = C18N.A0Q(c0m45).BGI(C18N.A0T(c28991HeA0N2.A0r), "").equals(((C36881iW) c0m43.get()).A09(C1O2.NORMAL));
                    C41712JmH c41712JmH2 = (C41712JmH) c0m44.get();
                    if (zEquals) {
                        c41712JmH2.A02("optin_interstitial_using_cached_data_initiated");
                        A01(this, AbstractC36434HSp.A00(107), strBGI, str, z);
                        return;
                    }
                    c41712JmH2.A01("optin_from_cache_carrier_switch");
                }
            }
            C0M4 c0m46 = this.A0I;
            CarrierAndSimMccMnc carrierAndSimMccMncA00 = ((C57422hk) c0m46.get()).A00();
            C64352vo c64352vo = new C64352vo(135);
            c64352vo.A07(AbstractC76793hO.A00(216), Double.valueOf(C0CS.A07(this.A01.getResources())));
            CarrierAndSimMccMnc.MccMncPair mccMncPair = carrierAndSimMccMncA00.A00;
            c64352vo.A08("carrier_mcc", mccMncPair.A00);
            c64352vo.A08("carrier_mnc", mccMncPair.A01);
            CarrierAndSimMccMnc.MccMncPair mccMncPair2 = carrierAndSimMccMncA00.A01;
            c64352vo.A08("sim_mcc", mccMncPair2.A00);
            c64352vo.A08("sim_mnc", mccMncPair2.A01);
            c64352vo.A08("interface", ((C57422hk) c0m46.get()).A02());
            c64352vo.A0B("is_force_fetch", z);
            C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
            c84793wtA00.A04 = 0L;
            c84793wtA00.A0F(false);
            ((C41712JmH) c0m44.get()).A02("optin_graphql_fetch_started");
            AbstractC93734aB.A1N(c84793wtA00, 453586272481763L);
            SettableFuture settableFutureA06 = c1obA02.A06(c84793wtA00);
            this.A00 = settableFutureA06;
            C1E6.A0C(this.A0E, new KJL(fbUserSession, this, str, z), settableFutureA06);
        }
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        A02(context, "dialtone_state_changed", null);
    }
}
