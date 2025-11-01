package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.zero.messenger.free.AutoMessengerSwitchToPaidDialog;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import java.lang.ref.WeakReference;

/* renamed from: X.2Aw */
/* loaded from: classes2.dex */
public final class C48292Aw implements C45K {
    public WeakReference A00;
    public final C273418w A07 = C273518x.A00(16825);
    public final C273418w A01 = C273518x.A00(131160);
    public final C273418w A06 = C273318u.A00(16396);
    public final C273418w A04 = C273518x.A00(16691);
    public final C273418w A08 = C273318u.A00(115075);
    public final C273418w A05 = C273518x.A00(131141);
    public final C273418w A03 = C273518x.A00(65663);
    public final QuickPerformanceLogger A0A = (QuickPerformanceLogger) C272118f.A01(16494);
    public final C273418w A02 = C273518x.A00(98397);
    public final C273418w A09 = C273318u.A00(65997);

    private final void A00(String str) {
        C28991He c28991He = (C28991He) AbstractC272018e.A05(69206);
        C48c c48cA0A = C273418w.A0A(this.A03);
        c48cA0A.CkF(C18N.A0T(c28991He.A0n), str);
        c48cA0A.CkB(C18N.A0T(c28991He.A0o), C273418w.A00(this.A01) + 900000);
        c48cA0A.commit();
    }

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        final Context context2;
        String str2;
        Activity activityA0B;
        C24750yX.A0H(enumC57432hl, 0, context);
        if (C273418w.A0D(this.A05) == C02P.A0Q) {
            final FbUserSession fbUserSessionA05 = C1BN.A05(context);
            if (!((ZeroBalancePingController) C273418w.A0D(this.A07)).A08(fbUserSessionA05)) {
                A00("disabled");
                return;
            }
            if (enumC57432hl.equals(EnumC57432hl.FULL_BALANCE)) {
                String strBGH = C273418w.A0B(this.A03).BGH(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0n));
                if (strBGH == null) {
                    strBGH = XplatRemoteAsset.UNKNOWN;
                }
                if (!strBGH.equals("has_balance") && ((C40691qE) C273418w.A0D(this.A04)).A05("auto_messenger_switch_to_paid_dialog") && (activityA0B = ((AbstractC90794Lp) C273418w.A0D(this.A02)).A0B()) != null && (activityA0B instanceof FragmentActivity)) {
                    C0X0 c0x0BH4 = ((FragmentActivity) activityA0B).BH4();
                    C24750yX.A0C(c0x0BH4);
                    String strA0G = ((C36881iW) C273418w.A0D(this.A09)).A0G(C1O2.NORMAL, "");
                    C24750yX.A0C(strA0G);
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString(AbstractC36434HSp.A00(31), strA0G);
                    AutoMessengerSwitchToPaidDialog autoMessengerSwitchToPaidDialog = new AutoMessengerSwitchToPaidDialog();
                    autoMessengerSwitchToPaidDialog.setArguments(bundleA0G);
                    autoMessengerSwitchToPaidDialog.A0x(c0x0BH4, "ReconsiderDialog");
                }
                A00("has_balance");
                C0M4 c0m4 = this.A04.A00;
                if (((C40691qE) c0m4.get()).A05("product_auto_messenger") || ((C40691qE) c0m4.get()).A05("product_semi_auto_messenger")) {
                    C0M4 c0m42 = this.A02.A00;
                    if (((AbstractC90794Lp) c0m42.get()).A0R()) {
                        ((AbstractC90794Lp) c0m42.get()).A09(C0RG.A0E);
                        return;
                    }
                    return;
                }
                return;
            }
            A00("zero_balance");
            C0M4 c0m43 = this.A04.A00;
            if (((C40691qE) c0m43.get()).A05("product_auto_messenger") || ((C40691qE) c0m43.get()).A05("product_semi_auto_messenger")) {
                C0M4 c0m44 = this.A02.A00;
                if (!((AbstractC90794Lp) c0m44.get()).A0R()) {
                    ((AbstractC90794Lp) c0m44.get()).A0M(null, AbstractC41811sK.A00(C0RG.A0F));
                }
            }
            if (((C40691qE) c0m43.get()).A05("messenger_zero_balance_detection_upsell")) {
                C28991He c28991He = (C28991He) AbstractC272018e.A05(69206);
                C0M4 c0m45 = this.A03.A00;
                if (!C18N.A1W(C18N.A0R(c0m45), C18N.A0T(c28991He.A0B))) {
                    FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m45);
                    C0K4 c0k4 = c28991He.A0k;
                    long jA06 = C18O.A06(fbSharedPreferencesA0R, C18N.A0T(c0k4));
                    C0M4 c0m46 = this.A01.A00;
                    if (jA06 >= C18P.A0F(c0m46)) {
                        return;
                    }
                    C48c c48cA0U = C18P.A0U(c0m45);
                    c48cA0U.CkB(C18N.A0T(c0k4), C18P.A0F(c0m46) + (C18N.A08(C1CO.A08(), 36595552313543485L) * 60000));
                    c48cA0U.commit();
                }
                WeakReference weakReference = this.A00;
                if (weakReference == null || (context2 = (Context) weakReference.get()) == null || C18P.A1P(66281)) {
                    return;
                }
                QuickPerformanceLogger quickPerformanceLogger = this.A0A;
                quickPerformanceLogger.markerStart(238949909);
                quickPerformanceLogger.markerAnnotate(238949909, AbstractC36434HSp.A00(112), "zbd");
                try {
                    ((Handler) C273418w.A0D(this.A06)).post(new Runnable() { // from class: X.3ZR
                        public static final String __redex_internal_original_name = "ZeroBalanceResultForMessengerController$handleZeroBalanceScenario$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            Context context3 = context2;
                            final C48292Aw c48292Aw = this;
                            c48292Aw.A0A.markerPoint(238949909, "showing_interstitial");
                            C41719JmP c41719JmP = (C41719JmP) C273418w.A0D(c48292Aw.A08);
                            final FbUserSession fbUserSession = fbUserSessionA05;
                            c41719JmP.A00(context3, new L0J() { // from class: X.3R0
                                public static final String __redex_internal_original_name = "ZeroBalanceResultForMessengerController$handleZeroBalanceScenario$1$1";

                                @Override // p000X.L0J
                                public void Bt5() {
                                }

                                @Override // p000X.L0J
                                public void BxF(Object obj) {
                                    if (C18N.A1X(C1CO.A08(), 36314077337034825L)) {
                                        ((AbstractC90794Lp) C273418w.A0D(c48292Aw.A02)).A09(C0RG.A0P);
                                    }
                                }
                            }, null, "messenger_zero_balance_detection_upsell");
                        }
                    });
                } catch (RuntimeException unused) {
                    str2 = "runtime_exception";
                    quickPerformanceLogger.markerPoint(238949909, str2);
                    quickPerformanceLogger.markerEnd(238949909, (short) 3);
                } catch (Exception unused2) {
                    str2 = "general_exception";
                    quickPerformanceLogger.markerPoint(238949909, str2);
                    quickPerformanceLogger.markerEnd(238949909, (short) 3);
                }
            }
        }
    }
}
