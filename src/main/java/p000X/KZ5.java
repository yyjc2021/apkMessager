package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Random;

/* loaded from: classes8.dex */
public final class KZ5 implements Runnable {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForFreemiumController$1";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C55W A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public KZ5(Activity activity, FbUserSession fbUserSession, C55W c55w, String str, boolean z) {
        this.A02 = c55w;
        this.A01 = fbUserSession;
        this.A04 = z;
        this.A03 = str;
        this.A00 = activity;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:263:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        String strA00;
        boolean z;
        String str;
        String str2;
        FbUserSession fbUserSession = this.A01;
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341998182604920L);
        C55W c55w = this.A02;
        boolean z2 = this.A04;
        String str3 = this.A03;
        C0M4 c0m4 = c55w.A0B;
        C36881iW c36881iW = (C36881iW) c0m4.get();
        C0M4 c0m42 = c55w.A01;
        boolean zA1Z = AbstractC36438HSt.A1Z(c0m42);
        boolean z3 = false;
        if (!z2 ? !zA1Z : zA1Z) {
            z3 = true;
        }
        C39296IlU c39296IlUA00 = JG2.A00(c36881iW, "ZeroOlympusOptin", str3, z2, z3);
        Activity activity = this.A00;
        if (z2) {
            c39296IlUA00.BiQ("data_balance_detected");
            boolean zA0R = AbstractC93734aB.A0S(c0m42).A0R();
            if (!zA1X) {
                if (!zA0R) {
                    str = "user_already_in_paid";
                } else {
                    if (AbstractC93734aB.A0t(c55w.A03).A05("freemium_models_free_to_paid_transition_interstitial")) {
                        c39296IlUA00.ARE("free_to_paid_interstitial_flow_start");
                        try {
                            activity.runOnUiThread(new KX8(activity, fbUserSession, c55w));
                            return;
                        } catch (Exception e) {
                            C18960nH.A0J(C55W.A0D, "Failed to show Free to Paid interstitial: %s", e);
                            return;
                        }
                    }
                    str = null;
                }
                c39296IlUA00.ARE(str);
                return;
            }
            if (zA0R) {
                C0M4 c0m43 = c55w.A03;
                if (AbstractC93734aB.A0t(c0m43).A05("freemium_models_free_to_paid_transition_interstitial")) {
                    c39296IlUA00.BiQ("free_to_paid_interstitial_flow_start");
                    try {
                        activity.runOnUiThread(new KX8(activity, fbUserSession, c55w));
                    } catch (Exception e2) {
                        C18960nH.A0J(C55W.A0D, "Failed to show Free to Paid interstitial: %s", e2);
                    }
                }
                if (AbstractC93734aB.A0t(c0m43).A05("zero_balance_auto_switch")) {
                    ((C55T) c55w.A05.get()).A01(activity, fbUserSession, c39296IlUA00);
                } else {
                    str2 = null;
                }
            } else {
                str2 = "user_already_in_paid";
            }
            c39296IlUA00.ARE(str2);
        } else {
            c39296IlUA00.BiQ("zero_balance_detected");
            C4A5 c4a5A03 = C1CO.A03();
            String strA04 = C36881iW.A04(c0m4);
            C0M4 c0m44 = c55w.A07;
            String string = ((C57422hk) c0m44.get()).A00().toString();
            String strA0v = AbstractC36438HSt.A0v(c0m44);
            boolean zA03 = ((C59282m8) c55w.A04.get()).A03();
            boolean zA0Q = C24750yX.A0Q(0, strA04, string);
            c39296IlUA00.A5J("detected_carrier_id", strA04);
            c39296IlUA00.A5J("detected_network_key", string);
            c39296IlUA00.A5J("detected_network_type", strA0v);
            c39296IlUA00.A03("detected_is_unknown_state", zA03);
            C0M4 c0m45 = c55w.A03;
            boolean zA05 = AbstractC93734aB.A0t(c0m45).A05("optin_group_interstitial");
            if (!zA05 || C18N.A1X(c4a5A03, 72341998182801531L)) {
                boolean zA06 = AbstractC93734aB.A0t(c0m45).A06("autoflex_to_olympus_transition_nux");
                boolean z4 = false;
                if (zA05) {
                    boolean z5 = C18N.A1X(c4a5A03, 72341998182801531L);
                    if (!zA06) {
                        boolean z6 = z5;
                        if (!AbstractC36438HSt.A1Z(c0m42) && !z6) {
                            AbstractC93734aB.A0S(c0m42).A0M(c39296IlUA00, "switch_to_free_mode");
                            z4 = true;
                        }
                        if (zA06) {
                            ((JXG) c55w.A08.get()).A00(activity, fbUserSession, "autoflex_to_olympus_transition_nux", C36881iW.A04(c0m4), C18N.A0b(c0m4).A0G(C36881iW.A02(), ""), C18N.A0b(c0m4).A0C(AbstractC41861sQ.A00()), c39296IlUA00.Aup());
                            strA00 = "autoflex_to_freemium_transition";
                        } else if (z5) {
                            C41622Jkc c41622Jkc = (C41622Jkc) c55w.A09.get();
                            C4A5 c4a5A032 = C1CO.A03();
                            if (((InterfaceC76493fQ) c41622Jkc.A03.get()).BVX() && C18N.A1X(c4a5A032, 72341998182932605L)) {
                                strA00 = "pending_new_res_optin";
                            } else {
                                c39296IlUA00.ARE("optin_flow_start");
                                int iNextInt = new Random().nextInt(Integer.MAX_VALUE) + 1;
                                C0M4 c0m46 = c41622Jkc.A02;
                                C18N.A0V(c0m46).markerStartForE2E(238954909, iNextInt, c39296IlUA00.Aup());
                                C18N.A0V(c0m46).markerAnnotate(238954909, iNextInt, "product", "zorp");
                                C18N.A0V(c0m46).markerPoint(238954909, iNextInt, "zorp_optin_flow_started");
                                String strAup = c39296IlUA00.Aup();
                                C0M4 c0m47 = c41622Jkc.A01;
                                C41771sF c41771sF = (C41771sF) c0m47.get();
                                synchronized (c41771sF) {
                                    z = c41771sF.A0M;
                                }
                                if (z || !C18N.A1X(C1CO.A08(), 36310632789115943L)) {
                                    C41622Jkc.A00(fbUserSession, c41622Jkc, strAup, iNextInt);
                                } else {
                                    C18N.A0V(c0m46).markerPoint(238954909, iNextInt, "waiting_for_ca");
                                    C42706KIa c42706KIa = new C42706KIa(fbUserSession, c41622Jkc, strAup, iNextInt);
                                    synchronized (c41622Jkc) {
                                        if (c41622Jkc.A00) {
                                            c42706KIa.onCancel();
                                        } else {
                                            ((C41771sF) c0m47.get()).A0M(new KII(c42706KIa, c41622Jkc, zA0Q ? 1 : 0));
                                            c41622Jkc.A00 = zA0Q;
                                        }
                                    }
                                }
                                if (!zA1X) {
                                }
                            }
                        } else if (z4) {
                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                            if (mobileConfigUnsafeContext.Ac4(72341998182342773L)) {
                                ((C55T) c55w.A05.get()).A03(fbUserSession, c39296IlUA00);
                            } else if (!mobileConfigUnsafeContext.Ac4(72341998182408310L) && !AbstractC93734aB.A0t(c0m45).A05(C18M.A00(93))) {
                                strA00 = null;
                            } else if (AbstractC93734aB.A0t(c0m45).A07(C55W.A0E) && mobileConfigUnsafeContext.Ac4(72341998183129214L)) {
                                strA00 = "fup_feature_enabled";
                            } else {
                                boolean zAc4 = mobileConfigUnsafeContext.Ac4(72341998182670457L);
                                C28991He c28991HeA0N = C18O.A0N();
                                C0M4 c0m48 = c55w.A02;
                                if (C18N.A0Q(c0m48).Ac7(C18N.A0T(c28991HeA0N.A0B), false) || C18O.A06(C18N.A0Q(c0m48), C18N.A0T(c28991HeA0N.A0O)) <= C18P.A0D(c55w.A00) || zAc4) {
                                    c39296IlUA00.BiQ(AbstractC93724aA.A00(1591));
                                    c39296IlUA00.BiQ(AbstractC93724aA.A00(1735));
                                    C4A5 c4a5A033 = C1CO.A03();
                                    if (((InterfaceC76493fQ) c55w.A0A.get()).D8b(fbUserSession) && C18N.A1X(c4a5A033, 72341998182735994L)) {
                                        strA00 = AbstractC93724aA.A00(1420);
                                    } else {
                                        try {
                                            activity.runOnUiThread(new KZ6(activity, fbUserSession, new K9U(c55w, C18N.A1X(c4a5A033, 72341998182867068L)), c39296IlUA00, c55w));
                                        } catch (Exception e3) {
                                            c39296IlUA00.ATB("show_dialog_error", null);
                                            C18960nH.A0J(C55W.A0D, "Failed to show Freemium ZBD Dialog on Zero Balance: %s", e3);
                                        }
                                    }
                                } else {
                                    strA00 = "in_zbd_cooldown";
                                }
                            }
                            if (!zA1X) {
                                return;
                            }
                        } else {
                            strA00 = "user_already_in_free";
                        }
                        c39296IlUA00.ARE(strA00);
                        if (!zA1X) {
                        }
                    }
                }
            }
        }
        ((C55T) c55w.A05.get()).A02(activity, z2);
    }
}
