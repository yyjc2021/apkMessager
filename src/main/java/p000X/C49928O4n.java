package p000X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.activity.BugReportActivity;
import com.facebook.bugreporter.core.model.BugReport;
import com.google.common.base.Optional;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* renamed from: X.O4n, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49928O4n implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ NE8 A02;
    public final /* synthetic */ C52W A03;
    public final /* synthetic */ InterfaceC50562OYs A04;
    public final /* synthetic */ String A05;

    public C49928O4n(FbUserSession fbUserSession, NE8 ne8, C52W c52w, InterfaceC50562OYs interfaceC50562OYs, String str, long j) {
        this.A04 = interfaceC50562OYs;
        this.A02 = ne8;
        this.A03 = c52w;
        this.A00 = j;
        this.A01 = fbUserSession;
        this.A05 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        NE8 ne8 = this.A02;
        OW4 ow4 = ne8.A03;
        if (ow4 != null) {
            ow4.BsF();
        }
        C52W c52w = this.A03;
        for (OW4 ow42 : c52w.A06.A00()) {
            if (ow42 != null) {
                ow42.BsF();
            }
        }
        NKY nky = (NKY) C273418w.A0D(c52w.A08);
        long j = this.A00;
        AbstractC93744aC.A0O(nky.A00).flowMarkError(NKY.A00(nky, j), "BuildReportWriterFail", th.toString());
        boolean z = th instanceof CancellationException;
        if (!z) {
            C18960nH.A0J("BugReporter.onBugReportFailure", "Failed to create bug report", th);
        }
        C48409N3p c48409N3pA01 = C52W.A01(c52w);
        if (z) {
            c48409N3pA01.A02(j, "generate_report_cancelled");
        } else {
            c48409N3pA01.A04(j, "generate_report_failed", th.toString());
        }
        NMI nmi = (NMI) C273418w.A0D(c52w.A09);
        short s = z ? (short) 4 : (short) 3;
        String str = this.A05;
        FN1 fn1 = ne8.A05;
        C24750yX.A0B(fn1);
        nmi.A05(fn1, str, th, j, s);
        c52w.A01 = false;
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        BugReport bugReport = (BugReport) obj;
        InterfaceC50562OYs interfaceC50562OYs = this.A04;
        NE8 ne8 = this.A02;
        Optional optional = ne8.A08;
        InterfaceC50562OYs interfaceC50562OYs2 = interfaceC50562OYs;
        if (optional.isPresent()) {
            Object obj2 = optional.get();
            C24750yX.A0C(obj2);
            long jA07 = AnonymousClass001.A07(obj2);
            C24750yX.A0G(interfaceC50562OYs, 1);
            C49154Nhe c49154Nhe = new C49154Nhe();
            c49154Nhe.A01 = interfaceC50562OYs;
            c49154Nhe.A00 = jA07;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC50562OYs2 = c49154Nhe;
        }
        C52W c52w = this.A03;
        NKY nky = (NKY) C273418w.A0D(c52w.A08);
        long j = this.A00;
        AbstractC93744aC.A0O(nky.A00).flowMarkPoint(NKY.A00(nky, j), "LaunchBugReportActivity");
        Context context = (Context) ne8.A0N.get();
        if (context != null && bugReport != null) {
            Intent intentA1A = BugReportActivity.A1A(context, interfaceC50562OYs2, bugReport);
            intentA1A.putExtra(C18M.A00(7), AbstractC47086Mc4.A00(bugReport));
            if (context instanceof Activity) {
                AbstractC10200Or.A06((Activity) context, intentA1A, 18067);
            } else {
                try {
                    AbstractC10200Or.A09(context, intentA1A);
                } catch (ActivityNotFoundException e) {
                    C18960nH.A0Q("BugReporter", e, "Failed to launch BugReportActivity");
                    C52W.A01(c52w).A04(j, "launch_bugreportactivity_failed", e.toString());
                    C48703NLp c48703NLp = (C48703NLp) C273418w.A0D(c52w.A0F);
                    String string = e.toString();
                    C24750yX.A0G(string, 0);
                    C48703NLp.A01(c48703NLp, "fail_reason", string);
                    c48703NLp.A04(e.toString());
                }
            }
        }
        NMI nmi = (NMI) C273418w.A0D(c52w.A09);
        String str = this.A05;
        FN1 fn1 = ne8.A05;
        C24750yX.A0B(fn1);
        nmi.A05(fn1, str, null, j, (short) 2);
        c52w.A01 = false;
    }
}
