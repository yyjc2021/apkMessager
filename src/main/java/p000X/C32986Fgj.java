package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* renamed from: X.Fgj */
/* loaded from: classes7.dex */
public final class C32986Fgj {
    public InterfaceC90234Iy A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C33119FkI A07;

    public final void A00(FbUserSession fbUserSession, GDX gdx, ThreadKey threadKey, C4LW c4lw, String str, String str2) {
        ListenableFuture listenableFutureA0k = ECG.A0k(ECH.A0p(this.A02), new HGM(fbUserSession, gdx, this, threadKey, str, str2));
        ECH.A0d(this.A06).A04(new EWn(fbUserSession, this, c4lw, 9), listenableFutureA0k, EnumC32437FKe.A02);
    }

    public final void A01(FbUserSession fbUserSession, C4LW c4lw, String str, List list, long j, boolean z) {
        C30654EZp c30654EZp = new C30654EZp();
        EZI ezi = new EZI(60);
        ezi.A0A("rapid_reporting_prompt_node_token", str);
        ezi.A0B("report_tags", list);
        c30654EZp.A02(ezi, "input");
        C99824lL c99824lL = new C99824lL(c30654EZp);
        ViewerContext viewerContextA00 = C1CL.A00(fbUserSession);
        if (z && viewerContextA00 != ViewerContext.A01) {
            c99824lL.A00 = viewerContextA00;
            fbUserSession = ((C19p) C273418w.A0D(this.A04)).A06(viewerContextA00);
        }
        GRW grwA00 = ((C34153G9q) C273418w.A0D(this.A05)).A00(j);
        if (grwA00 != null) {
            synchronized (grwA00) {
                if (GRW.A02(grwA00)) {
                    GRW.A00(grwA00, C0RG.A0C);
                }
            }
        }
        C5LB c5lbA0d = ECH.A0d(this.A06);
        EnumC32437FKe enumC32437FKe = EnumC32437FKe.A03;
        C273418w.A0G(this.A03);
        c5lbA0d.A04(new EWn(7, this, grwA00, c4lw), AbstractC22359AkK.A0t(fbUserSession, c99824lL), enumC32437FKe);
    }
}
