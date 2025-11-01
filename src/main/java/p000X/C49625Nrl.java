package p000X;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.informationidentify.activity.PIIActivity;
import com.facebook.messenger.app.update.InAppUpdater;
import com.facebook.messenger.bugreporter.bottomsheet.MessengerBugReporterConsentFlowBottomSheetDialogFragment;
import com.facebook.messenger.bugreporter.bottomsheet.MessengerBugReporterMenuBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import kotlin.enums.EnumEntries;

/* renamed from: X.Nrl */
/* loaded from: classes9.dex */
public final class C49625Nrl implements S2B {

    /* renamed from: $t */
    public final int f2904$t;
    public final Object A00;

    public C49625Nrl(MessengerBugReporterMenuBottomSheetDialogFragment messengerBugReporterMenuBottomSheetDialogFragment, int i) {
        this.f2904$t = i;
        switch (i) {
            case 3:
            case 4:
                this.A00 = messengerBugReporterMenuBottomSheetDialogFragment;
                break;
            default:
                this.A00 = messengerBugReporterMenuBottomSheetDialogFragment;
                break;
        }
    }

    @Override // p000X.S2B
    public void onClick(View view) {
        C48703NLp c48703NLpA0L;
        String str;
        FbUserSession fbUserSession;
        MessengerBugReporterMenuBottomSheetDialogFragment messengerBugReporterMenuBottomSheetDialogFragment;
        LSs lSs;
        switch (this.f2904$t) {
            case 0:
                PIIActivity pIIActivity = (PIIActivity) this.A00;
                View currentFocus = pIIActivity.getCurrentFocus();
                if (currentFocus != null) {
                    pIIActivity.A04.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
                }
                boolean z = pIIActivity.A0Q;
                ScrollView scrollView = pIIActivity.A05;
                if (z) {
                    scrollView.setVerticalScrollBarEnabled(false);
                    C0A7 c0a7A0F = ECF.A0F(pIIActivity.A06);
                    c0a7A0F.A0L(pIIActivity.A06.A0a("nux"));
                    c0a7A0F.A06();
                    C48095MtZ c48095MtZ = (C48095MtZ) pIIActivity.A0c.get();
                    FbUserSession fbUserSession2 = pIIActivity.A07;
                    AnonymousClass066.A00(fbUserSession2);
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "", "user_id");
                    C45410LdT c45410LdT = new C45410LdT();
                    GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c45410LdT).A00, "input");
                    NLV.A00(c48095MtZ.A01, c45410LdT).A02("pii_nux_mutation_start", null);
                    C5LB c5lbA0b = AbstractC36439HSu.A0b(c48095MtZ.A02);
                    C1OB c1obA02 = C1O9.A02(fbUserSession2);
                    C99824lL c99824lL = new C99824lL(c45410LdT);
                    AbstractC93734aB.A1N(c99824lL, 628899357744450L);
                    c5lbA0b.A04(LWn.A00(c48095MtZ, 4), c1obA02.A04(c99824lL), "nux_status_mutation");
                    pIIActivity.A0Q = false;
                    C0A7 c0a7A0F2 = ECF.A0F(pIIActivity.A06);
                    c0a7A0F2.A0S(pIIActivity.A0C, String.valueOf(pIIActivity.A01), R.id._name_removed__res_0x7f0b08ef);
                    c0a7A0F2.A06();
                    LithoView lithoView = pIIActivity.A0A;
                    lithoView.A10(pIIActivity.A3F(lithoView.A0A, pIIActivity.A01 >= pIIActivity.A02 - 1));
                    return;
                }
                if (!scrollView.isVerticalScrollBarEnabled()) {
                    pIIActivity.A05.setVerticalScrollBarEnabled(true);
                }
                LSs lSs2 = (LSs) pIIActivity.A06.A0a(String.valueOf(pIIActivity.A01));
                pIIActivity.A0C = lSs2;
                if (lSs2 == null || !lSs2.A1Y()) {
                    return;
                }
                HashMap map = pIIActivity.A0f;
                LM7 lm7 = pIIActivity.A0C.A04;
                if (lm7 == null) {
                    C24750yX.A0O("adapter");
                    throw C0RU.createAndThrow();
                }
                map.putAll(AbstractC165607oQ.A0y(lm7.A07));
                if (pIIActivity.A01 < pIIActivity.A02 - 1) {
                    pIIActivity.A3K(true);
                    if (!((C48174MvI) pIIActivity.A0a.get()).A05 || (lSs = pIIActivity.A0C) == null) {
                        return;
                    }
                    lSs.A06 = true;
                    String str2 = pIIActivity.A0I;
                    C58462jc c58462jc = pIIActivity.A08;
                    int i = pIIActivity.A01;
                    int i2 = pIIActivity.A02;
                    lSs.A05 = str2;
                    lSs.A02 = c58462jc;
                    lSs.A00 = i;
                    lSs.A01 = i2;
                    return;
                }
                pIIActivity.A0G.setVisibility(0);
                LithoView lithoView2 = pIIActivity.A0A;
                C41681s6 c41681s6 = lithoView2.A0A;
                BX2 bx2A05 = C25414BwE.A05(c41681s6);
                FbUserSession fbUserSession3 = pIIActivity.A07;
                AnonymousClass066.A00(fbUserSession3);
                C25414BwE c25414BwE = bx2A05.A01;
                c25414BwE.A02 = fbUserSession3;
                BitSet bitSet = bx2A05.A02;
                bitSet.set(1);
                c25414BwE.A00 = pIIActivity.A00;
                bitSet.set(0);
                bx2A05.A01.A05 = c41681s6.A0P(2132030509);
                bx2A05.A02.set(3);
                bx2A05.A01.A01 = ((C45761zk) pIIActivity.A0Y.get()).A04(EnumC34131dQ.A4n);
                bx2A05.A01.A04 = ECF.A0v(pIIActivity.A0X);
                BitSet bitSet2 = bx2A05.A02;
                bitSet2.set(2);
                AbstractC88894Cm.A02(bitSet2, bx2A05.A03);
                bx2A05.A0D();
                lithoView2.A10(bx2A05.A01);
                String strA00 = C48730NNz.A00(C0RG.A00, pIIActivity.A0L, pIIActivity.A0K, pIIActivity.A0H, map, pIIActivity.A0g, pIIActivity.A03);
                if (pIIActivity.A0B != C3jX.A08) {
                    C49399NnR c49399NnR = new C49399NnR();
                    GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, pIIActivity.A0H, "form_id"), c49399NnR.A01, "input");
                    NLV.A00(pIIActivity.A0Z, c49399NnR).A02("pii_submission_metadata_query_start", null);
                    FbUserSession fbUserSession4 = pIIActivity.A07;
                    AnonymousClass066.A00(fbUserSession4);
                    C1OB c1obA022 = C1O9.A02(fbUserSession4);
                    C84793wt c84793wt = (C84793wt) c49399NnR.ACR();
                    c84793wt.A04 = 0L;
                    c84793wt.A0F(false);
                    c84793wt.A03.A01 = RequestPriority.INTERACTIVE;
                    AbstractC93734aB.A1N(c84793wt, 628899357744450L);
                    AbstractC36439HSu.A0b(pIIActivity.A0e).A04(new C45185LWf(strA00, pIIActivity, 0), c1obA022.A03(c84793wt), "messenger_PII_metadata_query");
                    return;
                }
                String strA09 = new Gson().A09(map, map.getClass());
                if (strA09 != null) {
                    pIIActivity.A0W.get();
                    FbUserSession fbUserSession5 = pIIActivity.A07;
                    AnonymousClass066.A00(fbUserSession5);
                    C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, pIIActivity.A0H, "pii_form_id");
                    C06T.A00(c06tA0Q2, strA09, "question_answer_pairs");
                    C06T.A00(c06tA0Q2, "", "recipient_id");
                    C1OB c1obA023 = C1O9.A02(fbUserSession5);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0U, "input");
                    c1obA023.A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45616Lgx.class, "BizInboxFormSubmitActionGraphQLMutation", null, "input", "fbandroid", -1805033635, 384, 1303039571L, 1303039571L, false, true)));
                    pIIActivity.finish();
                    return;
                }
                return;
            case 1:
                C46226LuE.A00((C46226LuE) this.A00);
                return;
            case 2:
                MessengerBugReporterConsentFlowBottomSheetDialogFragment messengerBugReporterConsentFlowBottomSheetDialogFragment = (MessengerBugReporterConsentFlowBottomSheetDialogFragment) this.A00;
                Activity activityA1J = messengerBugReporterConsentFlowBottomSheetDialogFragment.A1J();
                if (activityA1J != null) {
                    Preconditions.checkNotNull(messengerBugReporterConsentFlowBottomSheetDialogFragment.A02, "mSource null. OnCreate() should guarantee not null.");
                    N3P n3p = new N3P();
                    n3p.A00(activityA1J);
                    n3p.A01(messengerBugReporterConsentFlowBottomSheetDialogFragment.A02);
                    n3p.A00 = messengerBugReporterConsentFlowBottomSheetDialogFragment.A00;
                    n3p.A0C = true;
                    n3p.A0U = ((FbUserSessionImpl) ((C19p) messengerBugReporterConsentFlowBottomSheetDialogFragment.A08.get()).A02()).A04;
                    n3p.A02(false);
                    List list = messengerBugReporterConsentFlowBottomSheetDialogFragment.A04;
                    if (list != null) {
                        n3p.A0R = list;
                        n3p.A0W = true;
                    }
                    NE8 ne8 = new NE8(n3p);
                    messengerBugReporterConsentFlowBottomSheetDialogFragment.A05 = false;
                    ((C52W) messengerBugReporterConsentFlowBottomSheetDialogFragment.A07.get()).A0C(ne8);
                    messengerBugReporterConsentFlowBottomSheetDialogFragment.A0z();
                    C48703NLp.A01(AbstractC44810L6p.A0L(messengerBugReporterConsentFlowBottomSheetDialogFragment.A03), "include_logs", "button_tapped");
                    return;
                }
                return;
            case 3:
                MessengerBugReporterMenuBottomSheetDialogFragment messengerBugReporterMenuBottomSheetDialogFragment2 = (MessengerBugReporterMenuBottomSheetDialogFragment) this.A00;
                if (view != null) {
                    AnonymousClass066.A00(messengerBugReporterMenuBottomSheetDialogFragment2.A00);
                    if (C18N.A1X(C1CO.A08(), 36314725877949187L)) {
                        InAppUpdater inAppUpdater = (InAppUpdater) messengerBugReporterMenuBottomSheetDialogFragment2.A02.get();
                        Activity activityA1J2 = messengerBugReporterMenuBottomSheetDialogFragment2.A1J();
                        C24750yX.A0G(activityA1J2, 0);
                        inAppUpdater.A01.AZW().A03(new C49906O3o(new ED7(49, activityA1J2, inAppUpdater), 3), C41O.A00);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((C09Z) this.A00).A0z();
                return;
            case 5:
                MessengerBugReporterMenuBottomSheetDialogFragment messengerBugReporterMenuBottomSheetDialogFragment3 = (MessengerBugReporterMenuBottomSheetDialogFragment) this.A00;
                Activity activityA1J3 = messengerBugReporterMenuBottomSheetDialogFragment3.A1J();
                if (activityA1J3 == null) {
                    C18960nH.A0E("MessengerBugReporterMenuBottomSheetDialogFragment", "onClick report ignored since context is null");
                    CallerContext callerContext = MessengerBugReporterMenuBottomSheetDialogFragment.A0K;
                    c48703NLpA0L = AbstractC44810L6p.A0L(messengerBugReporterMenuBottomSheetDialogFragment3.A01);
                    fbUserSession = messengerBugReporterMenuBottomSheetDialogFragment3.A00;
                    AnonymousClass066.A00(fbUserSession);
                    str = "context";
                    C48703NLp.A01(c48703NLpA0L, "report_a_problem", AbstractC10760Rg.A0Z("button_tapped_failed_", str));
                    return;
                }
                if (messengerBugReporterMenuBottomSheetDialogFragment3.A0H != null && messengerBugReporterMenuBottomSheetDialogFragment3.A0H.A06 != null && messengerBugReporterMenuBottomSheetDialogFragment3.getActivity() != null && C18N.A1X(C18N.A0N(MessengerBugReporterMenuBottomSheetDialogFragment.A0J), 36322435343403905L)) {
                    MessengerBugReporterMenuBottomSheetDialogFragment.A06(activityA1J3, messengerBugReporterMenuBottomSheetDialogFragment3.A0H.A06, messengerBugReporterMenuBottomSheetDialogFragment3);
                    return;
                }
                Preconditions.checkNotNull(messengerBugReporterMenuBottomSheetDialogFragment3.A0H, "params null. OnResume() should guarantee not null.");
                C48703NLp c48703NLpA0L2 = AbstractC44810L6p.A0L(messengerBugReporterMenuBottomSheetDialogFragment3.A01);
                AnonymousClass066.A00(messengerBugReporterMenuBottomSheetDialogFragment3.A00);
                C48703NLp.A01(c48703NLpA0L2, "report_a_problem", "button_tapped");
                C48666NFs c48666NFs = (C48666NFs) messengerBugReporterMenuBottomSheetDialogFragment3.A03.get();
                FbUserSession fbUserSession6 = messengerBugReporterMenuBottomSheetDialogFragment3.A00;
                AnonymousClass066.A00(fbUserSession6);
                if (C18N.A1X(C1CO.A0B(fbUserSession6, 0), 2342157735090660092L) || C48666NFs.A00(c48666NFs)) {
                    FragmentActivity activity = messengerBugReporterMenuBottomSheetDialogFragment3.getActivity();
                    if (activity == null) {
                        C18960nH.A0E("MessengerBugReporterMenuBottomSheetDialogFragment", "onClick report ignored since fragmentActivity is null");
                        c48703NLpA0L = AbstractC44810L6p.A0L(messengerBugReporterMenuBottomSheetDialogFragment3.A01);
                        AnonymousClass066.A00(messengerBugReporterMenuBottomSheetDialogFragment3.A00);
                        str = "activity";
                        C48703NLp.A01(c48703NLpA0L, "report_a_problem", AbstractC10760Rg.A0Z("button_tapped_failed_", str));
                        return;
                    }
                    C0X0 c0x0BH4 = activity.BH4();
                    MessengerBugReporterConsentFlowBottomSheetDialogFragment messengerBugReporterConsentFlowBottomSheetDialogFragment2 = new MessengerBugReporterConsentFlowBottomSheetDialogFragment();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putSerializable(Property.SYMBOL_Z_ORDER_SOURCE, messengerBugReporterMenuBottomSheetDialogFragment3.A0H.A05);
                    bundleA0G.putLong("flow_start_time_ms", messengerBugReporterMenuBottomSheetDialogFragment3.A0H.A00);
                    bundleA0G.putParcelableArrayList("screenshots", AnonymousClass001.A0v(messengerBugReporterMenuBottomSheetDialogFragment3.A0H.A0R));
                    messengerBugReporterConsentFlowBottomSheetDialogFragment2.setArguments(bundleA0G);
                    C0A7 c0a7A0F3 = ECF.A0F(c0x0BH4);
                    c0a7A0F3.A0R(messengerBugReporterConsentFlowBottomSheetDialogFragment2, "rageshake_consent_flow");
                    c0a7A0F3.A06();
                } else {
                    ((C52W) messengerBugReporterMenuBottomSheetDialogFragment3.A07.get()).A0C(messengerBugReporterMenuBottomSheetDialogFragment3.A0H);
                }
                messengerBugReporterMenuBottomSheetDialogFragment3.A05 = false;
                messengerBugReporterMenuBottomSheetDialogFragment3.A0z();
                return;
            case 6:
                messengerBugReporterMenuBottomSheetDialogFragment = (MessengerBugReporterMenuBottomSheetDialogFragment) this.A00;
                if (messengerBugReporterMenuBottomSheetDialogFragment.A1J() != null) {
                    CallerContext callerContext2 = MessengerBugReporterMenuBottomSheetDialogFragment.A0K;
                    ((C48309Mz2) messengerBugReporterMenuBottomSheetDialogFragment.A06.get()).A00("native_sandbox_selector_clicked", "native_sandbox_selector", AnonymousClass001.A0w());
                    return;
                }
                C18960nH.A0E("MessengerBugReporterMenuBottomSheetDialogFragment", "onClick report ignored since context is null");
                CallerContext callerContext3 = MessengerBugReporterMenuBottomSheetDialogFragment.A0K;
                c48703NLpA0L = AbstractC44810L6p.A0L(messengerBugReporterMenuBottomSheetDialogFragment.A01);
                fbUserSession = messengerBugReporterMenuBottomSheetDialogFragment.A00;
                AnonymousClass066.A00(fbUserSession);
                str = "context";
                C48703NLp.A01(c48703NLpA0L, "report_a_problem", AbstractC10760Rg.A0Z("button_tapped_failed_", str));
                return;
            default:
                messengerBugReporterMenuBottomSheetDialogFragment = (MessengerBugReporterMenuBottomSheetDialogFragment) this.A00;
                Activity activityA1J4 = messengerBugReporterMenuBottomSheetDialogFragment.A1J();
                C30851Pw c30851PwA0P = AbstractC44812L6r.A0P();
                if (activityA1J4 != null) {
                    CallerContext callerContext4 = MessengerBugReporterMenuBottomSheetDialogFragment.A0K;
                    ((C48309Mz2) messengerBugReporterMenuBottomSheetDialogFragment.A06.get()).A00("native_entrypoint_clicked", "main_menu", AnonymousClass001.A0w());
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("device_id", AbstractC44810L6p.A0j(c30851PwA0P));
                    HashMap mapA01 = C3K5.A01(mapA0w);
                    MJA mja = LG4.A0Y;
                    MJ6 mj6 = LG4.A0a;
                    Integer num = C0RG.A0C;
                    EnumEntries enumEntries = LFq.A01;
                    EnumEntries enumEntries2 = EnumC44982LFw.A01;
                    L7Y.A03(activityA1J4, AbstractC36438HSt.A0a(L7U.A03(mja, mj6, num)), "com.bloks.www.lois.menu.screen", AnonymousClass001.A0t(), AnonymousClass001.A0w(), AnonymousClass001.A0w(), mapA01);
                    return;
                }
                C18960nH.A0E("MessengerBugReporterMenuBottomSheetDialogFragment", "onClick report ignored since context is null");
                CallerContext callerContext32 = MessengerBugReporterMenuBottomSheetDialogFragment.A0K;
                c48703NLpA0L = AbstractC44810L6p.A0L(messengerBugReporterMenuBottomSheetDialogFragment.A01);
                fbUserSession = messengerBugReporterMenuBottomSheetDialogFragment.A00;
                AnonymousClass066.A00(fbUserSession);
                str = "context";
                C48703NLp.A01(c48703NLpA0L, "report_a_problem", AbstractC10760Rg.A0Z("button_tapped_failed_", str));
                return;
        }
    }

    public C49625Nrl(Object obj, int i) {
        this.f2904$t = i;
        this.A00 = obj;
    }
}
