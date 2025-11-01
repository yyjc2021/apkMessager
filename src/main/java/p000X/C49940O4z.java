package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.core.model.BugReport;
import com.facebook.common.build.BuildConstants;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.O4z */
/* loaded from: classes9.dex */
public final class C49940O4z implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ N19 A03;
    public final /* synthetic */ C48677NGu A04;
    public final /* synthetic */ C46219Lu4 A05;
    public final /* synthetic */ C4LW A06;
    public final /* synthetic */ boolean A07;

    public C49940O4z(Context context, FbUserSession fbUserSession, N19 n19, C48677NGu c48677NGu, C46219Lu4 c46219Lu4, C4LW c4lw, long j, boolean z) {
        this.A03 = n19;
        this.A00 = j;
        this.A04 = c48677NGu;
        this.A07 = z;
        this.A02 = fbUserSession;
        this.A05 = c46219Lu4;
        this.A01 = context;
        this.A06 = c4lw;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C18960nH.A0H("BugReportSender", "failure in finalizing bug report", th);
        N19 n19 = this.A03;
        n19.A01.post(new O7X(n19));
        NHJ.A02("BugReportSender", "finalizeBugReport fail", th);
        NMI nmiA0D = AbstractC44813L6s.A0D(n19.A06);
        long j = this.A00;
        String strValueOf = String.valueOf(j);
        FN1 fn1 = this.A04.A0B;
        if (fn1 == null) {
            fn1 = FN1.A08;
        }
        boolean z = this.A07;
        nmiA0D.A06(fn1, strValueOf, th, false, z);
        AbstractC44810L6p.A0B(n19.A0C).A04(j, "finalize_bug_report_failed", th.toString());
        C46219Lu4 c46219Lu4 = this.A05;
        c46219Lu4.A06(AbstractC93744aC.A0O(c46219Lu4.A00), "fail_reason", "failed to finalize bug report");
        c46219Lu4.A04(AbstractC93744aC.A0O(c46219Lu4.A00), "failed to finalize bug report");
        n19.A00(this.A01);
        if (z) {
            return;
        }
        C18960nH.A0H("BugReportSender", "Ignore failure callback since async-finalize enabled", th);
        this.A06.onFailure(th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String str;
        C48677NGu c48677NGu = (C48677NGu) obj;
        N19 n19 = this.A03;
        NMI nmiA0D = AbstractC44813L6s.A0D(n19.A06);
        long j = this.A00;
        String strValueOf = String.valueOf(j);
        FN1 fn1 = this.A04.A0B;
        if (fn1 == null) {
            fn1 = FN1.A08;
        }
        boolean z = this.A07;
        nmiA0D.A06(fn1, strValueOf, null, true, z);
        AbstractC44810L6p.A0B(n19.A0C).A00(j, "finalize_bug_report_succeeded");
        if (c48677NGu != null) {
            n19.A03.get();
            long jA01 = BuildConstants.A01();
            String strValueOf2 = jA01 >= 0 ? String.valueOf(jA01) : "";
            C0M4 c0m4 = n19.A02;
            c48677NGu.A0c = ((C17370kJ) c0m4.get()).A03;
            c48677NGu.A0P = strValueOf2;
            if (n19.A0F.get() == C02R.PROD) {
                str = null;
                c48677NGu.A0Q = null;
            } else {
                c48677NGu.A0Q = ((C17370kJ) c0m4.get()).A01;
                str = ((C17370kJ) c0m4.get()).A02;
            }
            c48677NGu.A0b = str;
            ImmutableList immutableListA01 = c48677NGu.A01();
            if (immutableListA01.size() > 1) {
                c48677NGu.A0w = AnonymousClass001.A0v(ImmutableList.copyOf((Collection) AbstractC29301Ir.A05(immutableListA01)));
            }
            C18N.A14(n19.A0E).execute(new RunnableC50048OAm(this, new BugReport(c48677NGu)));
            ((NNL) n19.A0A.get()).A03(EnumC46610MHs.A09);
            boolean zIsEmpty = c48677NGu.A01().isEmpty();
            boolean zIsEmpty2 = c48677NGu.A02().isEmpty();
            if (!zIsEmpty || !zIsEmpty2) {
                C48703NLp.A01(AbstractC44810L6p.A0L(n19.A0D), "media_attached", "report_state");
            }
            C46219Lu4 c46219Lu4 = this.A05;
            c46219Lu4.A01(AbstractC93744aC.A0O(c46219Lu4.A00));
        } else {
            C46219Lu4 c46219Lu42 = this.A05;
            c46219Lu42.A04(AbstractC93744aC.A0O(c46219Lu42.A00), "Finalized bug report without BugReport instance");
        }
        n19.A00(this.A01);
        if (z) {
            return;
        }
        C4LW c4lw = this.A06;
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("isSendClickedFlag", true);
        c4lw.onSuccess(intentA03);
    }
}
