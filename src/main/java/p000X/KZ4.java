package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.picassolike.PicassoLikeViewStub;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KZ4 implements Runnable {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForAutoFlexController$2";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C55T A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public KZ4(Activity activity, FbUserSession fbUserSession, C55T c55t, String str, boolean z) {
        this.A02 = c55t;
        this.A01 = fbUserSession;
        this.A04 = z;
        this.A03 = str;
        this.A00 = activity;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Activity activityA0C;
        String strA00;
        Dialog dialog;
        Dialog dialog2;
        C55T c55t = this.A02;
        FbUserSession fbUserSession = this.A01;
        boolean z = this.A04;
        String str = this.A03;
        C0M4 c0m4 = c55t.A0D;
        C36881iW c36881iW = (C36881iW) c0m4.get();
        C0M4 c0m42 = c55t.A02;
        boolean zA1Z = AbstractC36438HSt.A1Z(c0m42);
        boolean z2 = false;
        if (!z ? !zA1Z : zA1Z) {
            if (AbstractC93754aD.A0C(c0m42) != null && (z || !AbstractC93734aB.A0t(c55t.A03).A05(C18M.A00(93)))) {
                z2 = true;
            }
        }
        C39296IlU c39296IlUA00 = JG2.A00(c36881iW, "ZeroAutoFlexOptin", str, z, z2);
        if (z) {
            c39296IlUA00.BiQ("data_balance_detected");
            activityA0C = AbstractC93754aD.A0C(c0m42);
            if (activityA0C != null) {
                C0M4 c0m43 = c55t.A03;
                if (AbstractC93734aB.A0t(c0m43).A06("flex_to_autoflex_transition_nux")) {
                    c39296IlUA00.ARE("flex_autoflex_transition_flow_start");
                    ((JWM) c55t.A06.get()).A00(C36881iW.A04(c0m4));
                    ((C42024Ju1) c55t.A0B.get()).A0A(fbUserSession, activityA0C);
                } else if (!AbstractC36438HSt.A1Z(c0m42)) {
                    strA00 = "user_already_in_paid";
                } else if (AbstractC93734aB.A0t(c0m43).A05("autoflex_free_to_paid_interstitial")) {
                    C0M4 c0m44 = c55t.A01;
                    C41704Jm7 c41704Jm7 = (C41704Jm7) c0m44.get();
                    if (C18P.A0D(c41704Jm7.A03) - C18O.A06(C18N.A0Q(c41704Jm7.A05), C18N.A0T(C18O.A0N().A0b)) > C18N.A0B(C1CO.A08(), 36592399807546182L) * 86400000) {
                        c39296IlUA00.ARE("free_to_paid_interstitial_flow_start");
                        C41704Jm7 c41704Jm72 = (C41704Jm7) c0m44.get();
                        synchronized (c41704Jm72) {
                            Activity activityA0C2 = AbstractC93754aD.A0C(c41704Jm72.A04);
                            if (activityA0C2 != null) {
                                AtomicBoolean atomicBoolean = c41704Jm72.A0C;
                                if (!atomicBoolean.get() && ((dialog = c41704Jm72.A00) == null || !dialog.isShowing())) {
                                    Resources resources = activityA0C2.getResources();
                                    C0M4 c0m45 = c41704Jm72.A08;
                                    String strA11 = AbstractC36437HSs.A11(resources, fbUserSession, AbstractC36435HSq.A12(c0m45), "autoflex_upgrade_interstitial_dont_ask_again", 2132018935);
                                    String strA112 = AbstractC36437HSs.A11(resources, fbUserSession, AbstractC36435HSq.A12(c0m45), "autoflex_upgrade_interstitial_desc", 2132018934);
                                    String strA113 = AbstractC36437HSs.A11(resources, fbUserSession, AbstractC36435HSq.A12(c0m45), "autoflex_upgrade_interstitial_title", 2132018936);
                                    String strA114 = AbstractC36437HSs.A11(resources, fbUserSession, AbstractC36435HSq.A12(c0m45), "autoflex_upgrade_interstitial_confirm", 2132018933);
                                    String strA115 = AbstractC36437HSs.A11(resources, fbUserSession, AbstractC36435HSq.A12(c0m45), "autoflex_upgrade_interstitial_cancel", 2132018932);
                                    C37322HnZ c37322HnZ = new C37322HnZ(activityA0C2);
                                    c37322HnZ.A02 = strA11;
                                    View viewInflate = ECH.A06(c37322HnZ).inflate(C01932._name_removed__res_0x7f1e0821, c37322HnZ);
                                    c37322HnZ.A00 = (CheckBox) viewInflate.findViewById(R.id._name_removed__res_0x7f0b18c8);
                                    TextView textViewA0B = AbstractC165607oQ.A0B(viewInflate, R.id._name_removed__res_0x7f0b120b);
                                    c37322HnZ.A01 = textViewA0B;
                                    textViewA0B.setText(c37322HnZ.A02);
                                    c37322HnZ.A00.setChecked(false);
                                    int iA00 = DialogC37024HhJ.A00(activityA0C2, 0);
                                    JXT jxt = new JXT(new ContextThemeWrapper(activityA0C2, DialogC37024HhJ.A00(activityA0C2, iA00)));
                                    jxt.A0C = strA112;
                                    DialogInterfaceOnClickListenerC42083JvC dialogInterfaceOnClickListenerC42083JvC = new DialogInterfaceOnClickListenerC42083JvC(1, fbUserSession, c41704Jm72, c37322HnZ);
                                    jxt.A0F = strA114;
                                    jxt.A05 = dialogInterfaceOnClickListenerC42083JvC;
                                    DialogInterfaceOnClickListenerC42081JvA dialogInterfaceOnClickListenerC42081JvA = new DialogInterfaceOnClickListenerC42081JvA(activityA0C2, c41704Jm72, 6);
                                    jxt.A0D = strA115;
                                    jxt.A02 = dialogInterfaceOnClickListenerC42081JvA;
                                    jxt.A0H = false;
                                    String strA0B = C18N.A0b(c41704Jm72.A0B).A0B(C36881iW.A02());
                                    C37331Hnt c37331Hnt = new C37331Hnt(activityA0C2);
                                    c37331Hnt.A02 = AbstractC36436HSr.A0c();
                                    c37331Hnt.A03 = (K4U) AbstractC272018e.A05(114832);
                                    c37331Hnt.A04 = Collections.newSetFromMap(new ConcurrentHashMap());
                                    AbstractC165607oQ.A0B(ECH.A06(c37331Hnt).inflate(C01932._name_removed__res_0x7f1e0822, c37331Hnt), R.id._name_removed__res_0x7f0b18ca).setText(strA113);
                                    ImageView imageViewA0Q = AbstractC36436HSr.A0Q(c37331Hnt, R.id._name_removed__res_0x7f0b05f3);
                                    c37331Hnt.A01 = imageViewA0Q;
                                    imageViewA0Q.setImageDrawable(((C45801zo) c37331Hnt.A02.get()).A01(C01892.fb_ic_cross_filled_24, -7829368));
                                    c37331Hnt.A01.setVisibility(0);
                                    K07.A01(c37331Hnt.A01, c37331Hnt, 95);
                                    View viewA00 = ((PicassoLikeViewStub) c37331Hnt.requireViewById(R.id._name_removed__res_0x7f0b18c9)).A00();
                                    c37331Hnt.A00 = viewA00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c41704Jm72.A01 = c37331Hnt;
                                    viewA00.getLayoutParams().height = AbstractC36435HSq.A0J(c37331Hnt.getResources(), C01882._name_removed__res_0x7f190092);
                                    View view = c37331Hnt.A00;
                                    C18P.A1I(view, strA0B);
                                    AbstractC1286864n.A01(C0C4.A04(strA0B), view, HTG.A01(InterfaceC84623wX.A07, AbstractC165607oQ.A0E()), K4U.A00);
                                    C37331Hnt c37331Hnt2 = c41704Jm72.A01;
                                    jxt.A07 = c37331Hnt2;
                                    jxt.A09 = c37322HnZ;
                                    c37331Hnt2.A01.setVisibility(8);
                                    c41704Jm72.A00 = AbstractC40404JCv.A00(jxt, iA00);
                                    if (!atomicBoolean.get() && (dialog2 = c41704Jm72.A00) != null && !dialog2.isShowing()) {
                                        activityA0C2.runOnUiThread(new RunnableC42977KTd(c41704Jm72));
                                    }
                                }
                            }
                        }
                    } else if (AbstractC93734aB.A0t(c0m43).A05("zero_balance_auto_switch")) {
                        c55t.A01(activityA0C, fbUserSession, c39296IlUA00);
                    } else {
                        strA00 = null;
                    }
                }
            } else {
                strA00 = AbstractC44809L6o.A00(96);
            }
            c39296IlUA00.ARE(strA00);
        } else {
            C0M4 c0m46 = c55t.A03;
            if (AbstractC93734aB.A0t(c0m46).A05(C18M.A00(93))) {
                strA00 = "incorrect_controller";
            } else {
                c39296IlUA00.BiQ("zero_balance_detected");
                activityA0C = AbstractC93754aD.A0C(c0m42);
                if (activityA0C != null) {
                    if (AbstractC93734aB.A0t(c0m46).A06("flex_to_autoflex_transition_nux")) {
                        c39296IlUA00.ARE("flex_autoflex_transition_flow_start");
                        C0M4 c0m47 = c55t.A06;
                        ((JWM) c0m47.get()).A00(C36881iW.A04(c0m4));
                        JWM jwm = (JWM) c0m47.get();
                        AbstractC93744aC.A0O(jwm.A01).flowMarkPoint(jwm.A00, "switch_to_free");
                        AbstractC93734aB.A0S(c0m42).A0M(null, AbstractC41811sK.A00(C0RG.A0I));
                        if (C18N.A1X(C18N.A0N(c55t.A04), 36310632776205239L)) {
                            c0m42.get();
                            activityA0C.getApplicationContext();
                        }
                        ((C42024Ju1) c55t.A0B.get()).A0A(fbUserSession, activityA0C);
                    } else if (AbstractC36438HSt.A1Z(c0m42)) {
                        strA00 = "user_already_in_free";
                    } else if (!AbstractC93734aB.A0t(c0m46).A05("optin_group_interstitial")) {
                        c55t.A03(fbUserSession, c39296IlUA00);
                    } else if (((InterfaceC76493fQ) c55t.A0C.get()).BVX()) {
                        strA00 = "pending_new_res_optin";
                    } else {
                        c39296IlUA00.ARE("optin_flow_start");
                        int iNextInt = new Random().nextInt(Integer.MAX_VALUE) + 1;
                        C0M4 c0m48 = c55t.A05;
                        C18N.A0V(c0m48).markerStartForE2E(238954909, iNextInt, String.valueOf(iNextInt));
                        C18N.A0V(c0m48).markerAnnotate(238954909, iNextInt, "product", "autoflex");
                        C18N.A0V(c0m48).markerPoint(238954909, iNextInt, "autoflex_optin_flow_started");
                        ((C41704Jm7) c55t.A01.get()).A01(fbUserSession, c39296IlUA00.Aup(), iNextInt);
                    }
                }
            }
            c39296IlUA00.ARE(strA00);
        }
        c55t.A02(this.A00, z);
    }
}
