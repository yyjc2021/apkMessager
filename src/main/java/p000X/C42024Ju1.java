package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.Ju1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42024Ju1 {
    public float A00;
    public L0J A01;
    public C41661JlK A02;
    public DialogC37889Hzf A03;
    public DialogC39079Ifq A04;
    public ListenableFuture A05;
    public Object A06;
    public String A07;
    public WeakReference A08;
    public C21L A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A0I;
    public final C0M4 A0J;
    public final C0M4 A0K;
    public final C0M4 A0L;
    public final C0M4 A0M;
    public final C0M4 A0N;
    public final C0M4 A0O;
    public final C0M4 A0P;
    public final C84883x4 A0Q;
    public final QuickPerformanceLogger A0R;
    public final C40691qE A0S;
    public final Boolean A0T;

    public C42024Ju1(int i) {
    }

    public static void A00(Context context, DialogInterface.OnCancelListener onCancelListener, C1GB c1gb, C42024Ju1 c42024Ju1, boolean z) {
        LithoView lithoViewA0h = AbstractC36438HSt.A0h(c1gb, AbstractC22352AkD.A0L(context));
        AbstractC36437HSs.A1J(lithoViewA0h, -1, -2);
        DialogC39079Ifq dialogC39079Ifq = c42024Ju1.A04;
        if (dialogC39079Ifq != null) {
            dialogC39079Ifq.setContentView(lithoViewA0h);
            DialogC39079Ifq dialogC39079Ifq2 = c42024Ju1.A04;
            if (z) {
                dialogC39079Ifq2.setCancelable(true);
                c42024Ju1.A04.setOnCancelListener(onCancelListener);
            } else {
                dialogC39079Ifq2.setCancelable(false);
                c42024Ju1.A04.setOnCancelListener(null);
            }
        }
    }

    public static void A01(Context context, FbUserSession fbUserSession, C42024Ju1 c42024Ju1, String str) {
        ((TG1) c42024Ju1.A0G.get()).A01(fbUserSession, new KIT(context, fbUserSession, c42024Ju1, str), "upsell_carrier_page");
    }

    public static void A02(Context context, L0J l0j, L6X l6x, C42024Ju1 c42024Ju1, Object obj, String str, boolean z) {
        DialogC39079Ifq dialogC39079Ifq = c42024Ju1.A04;
        if (dialogC39079Ifq != null && dialogC39079Ifq.isShowing()) {
            C0M4 c0m4 = c42024Ju1.A0F;
            if (C18N.A1X(C18N.A0N(c0m4), 36320150420668449L) || c42024Ju1.A04(context, (InterfaceC90164Io) c0m4.get(), str, true)) {
                c42024Ju1.A04.dismiss();
                c42024Ju1.A07 = null;
            }
        }
        if (context != null) {
            C0NH c0nhA0I = C18N.A0I(c42024Ju1.A0C);
            C5ER c5er = new C5ER(context);
            DialogC39079Ifq dialogC39079Ifq2 = new DialogC39079Ifq(c5er, DialogC37024HhJ.A00(c5er, 0));
            dialogC39079Ifq2.A02 = AbstractC93734aB.A1C(l0j);
            dialogC39079Ifq2.A01 = obj;
            dialogC39079Ifq2.A00 = c0nhA0I;
            c42024Ju1.A04 = dialogC39079Ifq2;
            dialogC39079Ifq2.setCancelable(z);
            if (C18N.A1X(C18N.A0N(c42024Ju1.A0F), 36310632782955490L)) {
                c42024Ju1.A04.setCanceledOnTouchOutside(z);
            }
            if (z) {
                c42024Ju1.A04.setOnCancelListener(new DialogInterfaceOnCancelListenerC42078Jv7(l6x, c42024Ju1, 4));
                c42024Ju1.A04.setOnDismissListener(new DialogInterfaceOnDismissListenerC42103JvW(c42024Ju1, 10));
            }
            c42024Ju1.A04.show();
        }
    }

    public static void A03(L6X l6x, Boolean bool) {
        if (l6x != null) {
            l6x.BiQ(l6x.AuG());
            l6x.A5J("interstitial_type_view", bool.booleanValue() ? "bottom_sheet" : "regular");
        }
    }

    private boolean A04(Context context, InterfaceC90164Io interfaceC90164Io, String str, boolean z) {
        DialogC39079Ifq dialogC39079Ifq = this.A04;
        if (dialogC39079Ifq != null) {
            Context context2 = dialogC39079Ifq.getContext();
            if (context2 instanceof ContextThemeWrapper) {
                Context contextA0R = AbstractC36435HSq.A0R(context2);
                if (contextA0R instanceof C5ER) {
                    Context contextA0R2 = AbstractC36435HSq.A0R(contextA0R);
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164Io;
                    if (mobileConfigUnsafeContext.Ac4(z ? 36315748079249677L : 36315748079184140L) && ((this.A0S.A05("freemium_models") || !mobileConfigUnsafeContext.Ac4(36315748079315214L)) && (("zero_fup_interstitial".equals(str) || !mobileConfigUnsafeContext.Ac4(36315748079380751L)) && contextA0R2 != context))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean A05(String str) {
        return str != null && Arrays.asList(C18M.A00(491), "semi_free_messenger_placeholder", C18M.A00(48), C18M.A00(487), C18M.A00(483), C18M.A00(116), C18M.A00(54), C18M.A00(23), "semi_free_messenger_received_interstitial", C18M.A00(439), "upload_audio_interstitial", "upload_video_interstitial", C18M.A00(29), C18M.A00(47)).contains(str);
    }

    public void A06() {
        if (this.A0T.booleanValue()) {
            C21L c21l = this.A09;
            if (c21l == null) {
                c21l = (C21L) C272118f.A01(65995);
                this.A09 = c21l;
            }
            WeakReference weakReference = this.A08;
            if (weakReference != null && weakReference.get() != null) {
                c21l.A04((Context) weakReference.get(), "1881512908878279");
            }
        }
        DialogC39079Ifq dialogC39079Ifq = this.A04;
        if (dialogC39079Ifq != null) {
            dialogC39079Ifq.dismiss();
        }
        DialogC37889Hzf dialogC37889Hzf = this.A03;
        if (dialogC37889Hzf != null) {
            dialogC37889Hzf.dismiss();
        }
        this.A01 = null;
        this.A06 = null;
        this.A08 = null;
        this.A07 = null;
    }

    public void A07(Context context, FbUserSession fbUserSession, L0J l0j, L6X l6x) {
        String strA00 = C18M.A00(187);
        this.A08 = AbstractC93734aB.A1C(context);
        this.A01 = l0j;
        this.A06 = null;
        C0M4 c0m4 = this.A0F;
        if (C18N.A1X(C18N.A0N(c0m4), 36315748079053066L)) {
            A01(context, fbUserSession, this, strA00);
            return;
        }
        if (C18N.A1X(C1CO.A03(), 72339726145030750L)) {
            A03(l6x, true);
            this.A02.A01(context, null, l0j, l6x, null, strA00, true);
            return;
        }
        A03(l6x, C18N.A0g());
        A02(context, l0j, l6x, this, null, strA00, true);
        boolean zA1X = C18N.A1X(C18N.A0N(c0m4), 2342153641992324030L);
        if (l6x != null) {
            l6x.BiQ(l6x.Ajw());
        }
        ((TG1) this.A0G.get()).A01(fbUserSession, new KIV(context, fbUserSession, l6x, this, strA00, 1, zA1X), "upsell_dialog_flow");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08(Context context, L0J l0j, L6X l6x, Object obj, String str) {
        boolean z;
        Set setSynchronizedSet;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72342659607307258L);
        boolean zA1X2 = C18N.A1X(C1CO.A03(), 72342659607372795L);
        if (!zA1X) {
            this.A08 = AbstractC93734aB.A1C(context);
        }
        if (!zA1X2) {
            this.A01 = l0j;
            this.A06 = obj;
        }
        C40799JSz c40799JSz = (C40799JSz) this.A0K.get();
        if (AbstractC93734aB.A0t(c40799JSz.A02).A05("special_pricing_interstitial_suppression")) {
            String strBGI = C18N.A0Q(c40799JSz.A01).BGI(C18N.A0T(C18O.A0N().A0W), "");
            if (AbstractC29281Ij.A0A(strBGI)) {
                setSynchronizedSet = AnonymousClass001.A0x();
                if (setSynchronizedSet.contains(Integer.valueOf(Integer.parseInt(C36881iW.A04(c40799JSz.A03))))) {
                }
            } else {
                try {
                    setSynchronizedSet = Collections.synchronizedSet((Set) C37991kY.A00().A0N(new C39304Ilp(c40799JSz), strBGI));
                } catch (IOException e) {
                    C18960nH.A0H("ZeroDialogSuppressionManager", "Error de-serializing carrier id set", e);
                    C18N.A0I(c40799JSz.A00).DBH(AbstractC36439HSu.A0J("ZeroDialogSuppressionManager-DeserializeCarrierIDSetError", e.getMessage(), e));
                }
                if (setSynchronizedSet.contains(Integer.valueOf(Integer.parseInt(C36881iW.A04(c40799JSz.A03))))) {
                    if (C18N.A1X(C1CO.A03(), 72341998183194751L) && C18N.A0Q(this.A0D).Ac7(C18N.A0T(((C28991He) this.A0N.get()).A0A), false)) {
                        String strA04 = AbstractC36435HSq.A12(this.A0J).A04(fbUserSessionA0N, "upsell_purchase_success_description_v2", "Your data is currently being updated, this may take a few minutes");
                        Activity activityA0C = AbstractC93754aD.A0C(this.A0A);
                        if (activityA0C != null) {
                            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(activityA0C);
                            C41693Jlu c41693JluA00 = AbstractC40386JCd.A00(c41681s6A0L);
                            I10 i10A00 = AbstractC40385JCc.A00(c41681s6A0L);
                            C24750yX.A0G(strA04, 0);
                            i10A00.A04.A02 = strA04;
                            c41693JluA00.A00 = i10A00;
                            C41693Jlu.A00(c41693JluA00, "ZeroNativeTemplateDialogController");
                            return;
                        }
                        return;
                    }
                    boolean zA1X3 = C18N.A1X(C1CO.A08(), 36310632787543061L);
                    DialogC39079Ifq dialogC39079Ifq = this.A04;
                    if (dialogC39079Ifq != null && dialogC39079Ifq.A05(zA1X3)) {
                        C0M4 c0m4 = this.A0F;
                        if (!A04(context, (InterfaceC90164Io) c0m4.get(), str, false)) {
                            if (l6x != null) {
                                l6x.A5J("shown_feature_key", this.A07);
                                l6x.ARE(l6x.AuC());
                            }
                            if (!C18N.A1X(C18N.A0N(c0m4), 36310632783807467L)) {
                                return;
                            }
                        }
                    }
                    if (zA1X) {
                        this.A08 = AbstractC93734aB.A1C(context);
                    }
                    if (zA1X2) {
                        this.A01 = l0j;
                        this.A06 = obj;
                    }
                    C0M4 c0m42 = this.A0F;
                    boolean zA1X4 = C18N.A1X(C18N.A0N(c0m42), 36315748078987529L);
                    boolean zA1X5 = C18N.A1X(C18N.A0N(c0m42), 36315748079118603L);
                    if ("zero_fup_interstitial".equals(str)) {
                        if (zA1X5) {
                            A01(context, fbUserSessionA0N, this, str);
                        }
                    } else if (zA1X4) {
                        A01(context, fbUserSessionA0N, this, str);
                        return;
                    }
                    if (C18N.A1X(C1CO.A03(), 72339726145030750L)) {
                        A03(l6x, true);
                        this.A02.A01(context, new Jv5(this, 5), l0j, l6x, obj, str, false);
                        return;
                    }
                    if (str.equals("zero_fup_interstitial")) {
                        z = AbstractC93734aB.A0t(this.A0E).A05("freemium_non_dismissible_fup_interstitial") ? false : true;
                    }
                    A03(l6x, false);
                    A02(context, l0j, l6x, this, obj, str, z);
                    if (l6x != null) {
                        l6x.BiQ(l6x.Ajw());
                    }
                    ((TG1) this.A0G.get()).A01(fbUserSessionA0N, new KIV(context, fbUserSessionA0N, l6x, this, str, 1, z), "upsell_dialog_flow");
                    return;
                }
                if (l6x != null) {
                    l6x.ARE(l6x.AuH());
                }
            }
        }
        if (zA1X2) {
            if (l0j != null) {
                l0j.BxF(obj);
            }
        } else {
            L0J l0j2 = this.A01;
            Object obj2 = this.A06;
            if (l0j2 != null) {
                l0j2.BxF(obj2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(Context context, L0J l0j, Object obj, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        if (Arrays.asList(C18M.A00(439), "upload_video_interstitial", "upload_audio_interstitial", C18M.A00(54), C18M.A00(29), C18M.A00(47)).contains(str)) {
            QuickPerformanceLogger quickPerformanceLogger = this.A0R;
            quickPerformanceLogger.markerStart(238949909);
            quickPerformanceLogger.markerAnnotate(238949909, "interstitial_type", str);
        }
        this.A08 = AbstractC93734aB.A1C(context);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        C0M4 c0m4 = this.A0O;
        C57261Sjt c57261SjtA09 = AbstractC36435HSq.A13(c0m4).A09(fbUserSessionA0N, "upsell_dialog_flow");
        if (c57261SjtA09 != null) {
            z = TextUtils.isEmpty(c57261SjtA09.A02) ? false : true;
        }
        C0M4 c0m42 = this.A0D;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
        C0M4 c0m43 = this.A0N;
        if (!fbSharedPreferencesA0Q.BGI(C18N.A0T(((C28991He) c0m43.get()).A0L), XplatRemoteAsset.UNKNOWN).equals(AbstractC93724aA.A00(1173)) || str == null) {
            z2 = false;
        } else {
            z2 = true;
            if (!str.equals("semi_free_messenger_placeholder")) {
            }
        }
        boolean zA05 = AbstractC93734aB.A0t(this.A0E).A05("auto_messenger_do_not_bypass_interstitial");
        if ((!z || z2) && !zA05) {
            l0j.BxF(obj);
            if (A05(str)) {
                QuickPerformanceLogger quickPerformanceLogger2 = this.A0R;
                quickPerformanceLogger2.markerPoint(238949909, "bypass_placeholder");
                quickPerformanceLogger2.markerEnd(238949909, (short) 2);
                return;
            }
            return;
        }
        this.A01 = l0j;
        this.A06 = obj;
        if (str == null || !str.equals("zero_fup_interstitial")) {
            z3 = C18N.A1X(C18N.A0N(this.A0F), 36310632781120461L) ? false : true;
        }
        DialogC39079Ifq dialogC39079Ifq = this.A04;
        if (dialogC39079Ifq != null && dialogC39079Ifq.isShowing() && C18N.A1X(C18N.A0N(this.A0F), 36310632782889953L)) {
            if (A05(str)) {
                QuickPerformanceLogger quickPerformanceLogger3 = this.A0R;
                quickPerformanceLogger3.markerPoint(238949909, "screen_already_visible");
                quickPerformanceLogger3.markerEnd(238949909, (short) 3);
                return;
            }
            return;
        }
        boolean zEquals = str.equals(C18M.A00(491));
        if (C18N.A1X(C1CO.A03(), 72339726145030750L)) {
            this.A02.A01(context, null, l0j, null, obj, str, zEquals);
            return;
        }
        A02(context, l0j, null, this, obj, str, z3);
        Boolean boolValueOf = Boolean.valueOf(z3);
        String strBGI = C18N.A0Q(c0m42).BGI(C18N.A0T(((C28991He) c0m43.get()).A0L), XplatRemoteAsset.UNKNOWN);
        C57261Sjt c57261SjtA092 = AbstractC36435HSq.A13(c0m4).A09(fbUserSessionA0N, "upsell_dialog_flow");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        AbstractC36437HSs.A1P(graphQlQueryParamSetA0U, this.A0Q);
        graphQlQueryParamSetA0U.A06("feature_key", str);
        graphQlQueryParamSetA0U.A06("encrypted_subno", c57261SjtA092 != null ? c57261SjtA092.A02 : "");
        graphQlQueryParamSetA0U.A06(TraceFieldType.NetworkType, AbstractC36438HSt.A0v(this.A0M));
        graphQlQueryParamSetA0U.A06("zbd_state", strBGI);
        C84783ws c84783ws = new C84783ws(I7R.class, null, "FetchZeroNTMessengerInterstitialQuery", null, "fbandroid", null, -1694054075, 0, 2049975882L, 2049975882L, false, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6 = new C1F6();
        ECG.A1R(c1f6, -338181066);
        ECG.A1R(c1f6, 109250890);
        ECG.A1R(c1f6, 1735518709);
        c1f6.build();
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        C1E6.A0C(this.A0I, new C45192LWm(fbUserSessionA0N, boolValueOf, context, this, str, 6), AbstractC36439HSu.A0O(fbUserSessionA0N, c84793wtA07).A03(c84793wtA07));
    }

    public void A0A(FbUserSession fbUserSession, Context context) {
        this.A08 = AbstractC93734aB.A1C(context);
        AbstractC93734aB.A0t(this.A0E).A01("flex_to_autoflex_transition_nux");
        K9O k9o = new K9O(this);
        DialogC37889Hzf dialogC37889Hzf = this.A03;
        if (dialogC37889Hzf != null) {
            dialogC37889Hzf.dismiss();
        }
        C0NH c0nhA0I = C18N.A0I(this.A0C);
        DialogC37889Hzf dialogC37889Hzf2 = new DialogC37889Hzf(context, 0);
        dialogC37889Hzf2.A01 = k9o;
        dialogC37889Hzf2.A00 = c0nhA0I;
        this.A03 = dialogC37889Hzf2;
        dialogC37889Hzf2.setContentView(C01932._name_removed__res_0x7f1e082c);
        this.A03.setCancelable(true);
        this.A03.setCanceledOnTouchOutside(true);
        View viewFindViewById = this.A03.findViewById(R.id._name_removed__res_0x7f0b02e7);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        this.A03.show();
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        AbstractC36437HSs.A1P(graphQlQueryParamSetA0U, this.A0Q);
        C84783ws c84783ws = new C84783ws(I7M.class, null, "FetchFlexAutoFlexTransitionNuxQuery", null, "fbandroid", null, 1202264009, 0, 800804990L, 800804990L, false, true);
        AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        AbstractC93754aD.A1B(c84793wtA07, false);
        C85303yD c85303yDA03 = AbstractC36439HSu.A0O(fbUserSession, c84793wtA07).A03(c84793wtA07);
        C1E6.A0C(this.A0I, new HXI(context, fbUserSession, this, 12), c85303yDA03);
        JWM jwm = (JWM) this.A0H.get();
        AbstractC93744aC.A0O(jwm.A01).flowMarkPoint(jwm.A00, "nt_fetch_start");
    }

    public C42024Ju1() {
        this.A0I = ECG.A0B();
        this.A0C = AbstractC93744aC.A0G();
        this.A0E = AbstractC36436HSr.A0Z();
        this.A0S = (C40691qE) C272118f.A01(16674);
        this.A0O = C271818c.A00(49240);
        this.A0K = C271818c.A00(115156);
        this.A0M = AbstractC22352AkD.A0J(FbInjector.A00(), 16826);
        this.A0H = C271818c.A00(115176);
        this.A0B = C271818c.A00(115173);
        this.A0D = AbstractC93744aC.A0F();
        this.A0G = C271918d.A00(163977);
        this.A0P = AbstractC36437HSs.A0g();
        this.A0A = AbstractC36436HSr.A0d();
        this.A0N = C271918d.A00(69206);
        this.A0J = AbstractC36436HSr.A0b();
        this.A0L = C271818c.A00(99700);
        this.A0R = (QuickPerformanceLogger) C272118f.A01(16494);
        this.A0Q = (C84883x4) C272118f.A01(81950);
        this.A05 = null;
        this.A04 = null;
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        this.A0F = c273418wA0b;
        this.A08 = null;
        this.A07 = null;
        this.A00 = -1.0f;
        this.A0T = AbstractC22353AkE.A0q(C18N.A1X((InterfaceC88924Cq) C273418w.A0D(c273418wA0b), 36320090290929666L));
        this.A02 = new C41661JlK();
    }
}
