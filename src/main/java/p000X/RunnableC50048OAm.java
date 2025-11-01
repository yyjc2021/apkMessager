package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.core.model.BugReport;
import java.io.File;
import java.io.IOException;

/* renamed from: X.OAm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50048OAm implements Runnable {
    public static final String __redex_internal_original_name = "BugReportSender$3$1";
    public final /* synthetic */ C49940O4z A00;
    public final /* synthetic */ BugReport A01;

    public RunnableC50048OAm(C49940O4z c49940O4z, BugReport bugReport) {
        this.A00 = c49940O4z;
        this.A01 = bugReport;
    }

    @Override // java.lang.Runnable
    public void run() {
        N19 n19 = this.A00.A03;
        BugReport bugReport = this.A01;
        try {
            ((NNX) n19.A0B.get()).A05(bugReport);
            NKY nky = (NKY) n19.A04.get();
            AbstractC93744aC.A0O(nky.A00).flowMarkPoint(NKY.A00(nky, bugReport.A06), "PersistBugReport");
        } catch (IOException e) {
            NHJ.A02("BugReportSender", "persistAndUploadReport fail", e);
            C18960nH.A0Q("BugReportSender", e, "Failed to persist serialized bug report.");
        }
        if (!C18N.A1X(C1CO.A08(), 36314725877555970L)) {
            FN1 fn1 = bugReport.A0B;
            if (fn1 == null) {
                fn1 = FN1.A08;
            }
            if (fn1 != FN1.A0M) {
                NPT.A01((NPT) n19.A07.get(), bugReport, 0L);
                return;
            }
        }
        NPT npt = (NPT) n19.A07.get();
        C24750yX.A0G(bugReport, 0);
        NPT.A01(npt, bugReport, 60L);
        FbUserSession fbUserSessionA03 = C1BN.A03();
        String path = bugReport.A09.getPath();
        if (path != null) {
            File fileA0G = AnonymousClass001.A0G(path);
            String name = fileA0G.getName();
            NMI nmi = npt.A03;
            C24750yX.A0F(name);
            C24750yX.A0G(name, 0);
            C273418w.A0C(nmi.A00).markerStart(30539777, AbstractC47097McF.A00(name), false);
            nmi.A09(name, "client_server_join_key", bugReport.A0Y);
            nmi.A08(name, "upload_report_immediately");
            if (NPT.A04(fbUserSessionA03, npt, bugReport, fileA0G)) {
            }
            NPT.A05(npt);
        }
        NNL nnl = npt.A02;
        EnumC46610MHs enumC46610MHs = EnumC46610MHs.A0G;
        NNL.A01(enumC46610MHs, nnl, null);
        NNL.A00(enumC46610MHs, nnl);
        AbstractC93754aD.A1G(npt.A06, C18O.A0K(NPT.A0C, String.valueOf(bugReport.A06)));
        NPT.A05(npt);
    }
}
