package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.quicklog.EventBuilder;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* renamed from: X.Nb0 */
/* loaded from: classes9.dex */
public final class MenuItemOnMenuItemClickListenerC48787Nb0 implements MenuItem.OnMenuItemClickListener {
    public final /* synthetic */ BugReportFragment A00;
    public final /* synthetic */ InterfaceC90164Io A01;

    public MenuItemOnMenuItemClickListenerC48787Nb0(BugReportFragment bugReportFragment, InterfaceC90164Io interfaceC90164Io) {
        this.A00 = bugReportFragment;
        this.A01 = interfaceC90164Io;
    }

    /* JADX WARN: Type inference failed for: r1v18, types: [boolean, int] */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        C133746Pz c133746PzA10;
        int i;
        String str;
        Fragment fragmentA0a;
        Fragment fragmentA0a2;
        String str2;
        String strA0k;
        Fragment fragmentA0a3;
        BugReportFragment bugReportFragment = this.A00;
        if (!bugReportFragment.A0B) {
            bugReportFragment.A0B = true;
            long j = bugReportFragment.A03.A06;
            C0M4 c0m4 = bugReportFragment.A0J;
            AbstractC44810L6p.A0B(c0m4).A00(j, "bug_report_form_submit_clicked");
            NMI nmi = (NMI) bugReportFragment.A0H.get();
            String strValueOf = String.valueOf(j);
            FN1 fn1 = bugReportFragment.A03.A0B;
            if (fn1 == null) {
                fn1 = FN1.A08;
            }
            AbstractC44814L6t.A1I(C273418w.A0C(nmi.A00).markEventBuilder(30539800, "submit_button_pressed").annotate("bug_report_id", strValueOf), Property.SYMBOL_Z_ORDER_SOURCE, fn1.description);
            AbstractC1072652a.A00(bugReportFragment.getActivity());
            boolean zA1X = C18N.A1X(AbstractC44814L6t.A0Q(bugReportFragment), 36319553420148104L);
            if (TextUtils.isEmpty(bugReportFragment.A03.A0X) || (str = bugReportFragment.A03.A0X) == null || (zA1X && str.length() < 10)) {
                AbstractC44810L6p.A0B(c0m4).A00(j, "bug_report_form_no_description");
                c133746PzA10 = ECF.A10(bugReportFragment.A0R);
                i = 2132019463;
            } else {
                if (BugReportFragment.A07(bugReportFragment, "report_description_fragment")) {
                    C45042LLk c45042LLk = bugReportFragment.A04;
                    String str3 = (String) c45042LLk.A00.getValue();
                    if (str3 == null || (strA0k = AbstractC93744aC.A0r(str3)) == null) {
                        strA0k = "";
                    }
                    String strA0r = AbstractC93744aC.A0r(c45042LLk.A02);
                    if (strA0r.length() > 0) {
                        StringBuilder sbA0o = AnonymousClass001.A0o(strA0k);
                        sbA0o.append('\n');
                        sbA0o.append('\n');
                        sbA0o.append(strA0r);
                        strA0k = C24750yX.A03(sbA0o);
                    }
                    if (C18N.A1X(AbstractC44814L6t.A0Q(bugReportFragment), 36319553420410250L) && (fragmentA0a3 = bugReportFragment.getChildFragmentManager().A0a("report_description_fragment")) != null) {
                        C37755Hwv c37755Hwv = (C37755Hwv) fragmentA0a3;
                        Set set = c37755Hwv.A00;
                        if (set == null) {
                            str2 = "guidedDescription";
                            C24750yX.A0O(str2);
                            throw C0RU.createAndThrow();
                        }
                        String strA0j = C18O.A0j(", ", set, null);
                        boolean z = c37755Hwv.A01;
                        if (!strA0j.isEmpty()) {
                            strA0k = AbstractC10760Rg.A0k(strA0j, ", ", strA0k);
                        } else if (!z) {
                            AbstractC44810L6p.A0B(c0m4).A00(j, "bug_report_form_no_guided_description");
                            c133746PzA10 = ECF.A10(bugReportFragment.A0R);
                            i = 2132019465;
                        }
                    }
                    bugReportFragment.A03.A0X = strA0k;
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                if (BugReportFragment.A07(bugReportFragment, "problem_tags_fragment") && (fragmentA0a2 = bugReportFragment.getChildFragmentManager().A0a("problem_tags_fragment")) != null) {
                    C37752Hws c37752Hws = (C37752Hws) fragmentA0a2;
                    Set set2 = c37752Hws.A00;
                    if (set2 != null) {
                        if (!set2.isEmpty()) {
                            C48703NLp.A01(AbstractC44810L6p.A0L(bugReportFragment.A0L), "tags_added", "report_state");
                        }
                        Set set3 = c37752Hws.A00;
                        if (set3 != null) {
                            mapA0w.put("bug_classifications_by_user", set3.toString());
                        }
                    }
                    str2 = "taggedProblemsSet";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                FN1 fn12 = bugReportFragment.A03.A0B;
                if (fn12 == null) {
                    fn12 = FN1.A08;
                }
                mapA0w.put(AnonymousClass000.A00(261), fn12.description);
                if (!TextUtils.isEmpty(bugReportFragment.A04.A02)) {
                    mapA0w.put("reproduction_steps_added", "true");
                    C48703NLp.A01(AbstractC44810L6p.A0L(bugReportFragment.A0L), "reproduction_steps_added", "report_state");
                }
                if (BugReportFragment.A07(bugReportFragment, "assign_to_me_fragment") && (fragmentA0a = bugReportFragment.getChildFragmentManager().A0a("assign_to_me_fragment")) != null) {
                    mapA0w.put("Assign_To_Me", ((C37748Hwo) fragmentA0a).A00 ? "Yes" : "No");
                }
                bugReportFragment.A03.A05(mapA0w);
                if (C18N.A1X(AbstractC44814L6t.A0Q(bugReportFragment), 36314021503967267L)) {
                    ECF.A0M(bugReportFragment.A0G).A06(new O7Y(bugReportFragment));
                }
                C0M4 c0m42 = bugReportFragment.A0L;
                C48703NLp.A01(AbstractC44810L6p.A0L(c0m42), "send_report", "button_tapped");
                C48703NLp.A01(AbstractC44810L6p.A0L(c0m42), "async_finalization", String.valueOf(C18N.A1X(this.A01, 36310581239349913L)));
                C48703NLp c48703NLpA0L = AbstractC44810L6p.A0L(c0m42);
                AnonymousClass066.A00(bugReportFragment.A01);
                C48703NLp.A01(c48703NLpA0L, "report_finalization_started", "report_state");
                N19 n19 = (N19) bugReportFragment.A0I.get();
                FbUserSession fbUserSession = bugReportFragment.A01;
                AnonymousClass066.A00(fbUserSession);
                Context contextRequireContext = bugReportFragment.requireContext();
                C48677NGu c48677NGu = bugReportFragment.A03;
                LFk lFkA00 = LFk.A00(this, 4);
                boolean z2 = !C1CO.A0C(36310581239349913L);
                long j2 = c48677NGu.A06;
                C46219Lu4 c46219Lu4 = (C46219Lu4) n19.A05.get();
                c46219Lu4.A02(AbstractC93744aC.A0O(c46219Lu4.A00), "bug_report_creation");
                C0M4 c0m43 = n19.A08;
                if (c0m43.get() != null) {
                    c0m43.get();
                    throw AnonymousClass001.A0R("shouldSanitize");
                }
                boolean zA0C = C1CO.A0C(36310581239349913L);
                NKY nky = (NKY) n19.A04.get();
                AbstractC93744aC.A0O(nky.A00).flowMarkPoint(NKY.A00(nky, j2), "SendBugReport");
                if (TextUtils.isEmpty(c48677NGu.A0X) && TextUtils.isEmpty(c48677NGu.A0M)) {
                    AbstractC44810L6p.A0B(n19.A0C).A00(j2, "bug_report_form_no_description");
                    ECH.A1T(ECF.A10(n19.A0G), 2132019463);
                    c46219Lu4.A06(AbstractC93744aC.A0O(c46219Lu4.A00), "no_description", "report_state");
                    c46219Lu4.A04(AbstractC93744aC.A0O(c46219Lu4.A00), "no_description");
                    return true;
                }
                NMI nmi2 = (NMI) n19.A06.get();
                String strValueOf2 = String.valueOf(j2);
                FN1 fn13 = c48677NGu.A0B;
                if (fn13 == null) {
                    fn13 = FN1.A08;
                }
                EventBuilder eventBuilderAnnotate = C273418w.A0C(nmi2.A00).markEventBuilder(30539800, "finalize_start").annotate(Property.SYMBOL_Z_ORDER_SOURCE, fn13.description).annotate("bug_report_id", strValueOf2);
                String strValueOf3 = String.valueOf(zA0C);
                AbstractC44814L6t.A1I(eventBuilderAnnotate, "async_finalization", strValueOf3);
                C273418w.A0C(nmi2.A00).markerStart(30539782, AbstractC47097McF.A00(strValueOf2), false);
                C0M4 c0m44 = n19.A0C;
                AbstractC44810L6p.A0B(c0m44).A00(j2, "finalize_bug_report");
                C48409N3p c48409N3pA0B = AbstractC44810L6p.A0B(c0m44);
                List list = c48677NGu.A0w;
                c48409N3pA0B.A03(j2, "photos_count", Integer.toString(list == null ? 0 : list.size()));
                C48409N3p c48409N3pA0B2 = AbstractC44810L6p.A0B(c0m44);
                ?? A1S = AnonymousClass001.A1S(c48677NGu.A0J);
                List list2 = c48677NGu.A0z;
                int size = A1S;
                if (list2 != null) {
                    size = A1S + list2.size();
                }
                c48409N3pA0B2.A03(j2, "videos_count", Integer.toString(size));
                if (z2) {
                    n19.A0H = C37430HqV.A05(contextRequireContext.getString(2132019475), -1, 0, false, false);
                    C37430HqV c37430HqV = n19.A0H;
                    FN1 fn14 = FN1.A0D;
                    FN1 fn15 = c48677NGu.A0B;
                    if (fn15 == null) {
                        fn15 = FN1.A08;
                    }
                    String string = contextRequireContext.getString(fn14.equals(fn15) ? 2132031006 : 2132019476);
                    Dialog dialog = c37430HqV.mDialog;
                    if (dialog != null) {
                        dialog.setTitle(string);
                    }
                    c37430HqV.requireArguments().putString("title", string.toString());
                    if (!(contextRequireContext instanceof Activity)) {
                        C37430HqV c37430HqV2 = n19.A0H;
                        Dialog dialog2 = c37430HqV2.mDialog;
                        if (dialog2 != null) {
                            dialog2.getWindow().setType(2038);
                        } else {
                            c37430HqV2.requireArguments().putInt("window_type", 2038);
                        }
                    }
                    C0X0 c0x0A00 = AbstractC47094McC.A00(contextRequireContext);
                    if (c0x0A00 != null) {
                        n19.A0H.A1G(ECF.A0F(c0x0A00), "BugReportSenderProgressDialogFragment", true);
                    }
                }
                AbstractC44810L6p.A0B(c0m44).A03(j2, "async_finalization_enabled", strValueOf3);
                c46219Lu4.A0A("async_finalization", strValueOf3);
                C0M4 c0m45 = n19.A0E;
                C1E6.A0C(c0m45, new C49940O4z(contextRequireContext, fbUserSession, n19, c48677NGu, c46219Lu4, lFkA00, j2, zA0C), L7R.A00((AnonymousClass469) c0m45.get(), c48677NGu, n19, 5));
                if (zA0C) {
                    Intent intentA03 = AbstractC76803hP.A03();
                    intentA03.putExtra("isSendClickedFlag", true);
                    lFkA00.onSuccess(intentA03);
                    return true;
                }
            }
            ECH.A1T(c133746PzA10, i);
            bugReportFragment.A0B = false;
        }
        return true;
    }
}
