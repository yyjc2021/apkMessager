package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowRealTimeFetchParam;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class HFR implements Runnable {
    public static final String __redex_internal_original_name = "RealTimeRankingRequestHandler$issueRealTimeRankingRequest$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ G6C A02;
    public final /* synthetic */ C34053G2c A03;
    public final /* synthetic */ GKX A04;
    public final /* synthetic */ Runnable A05;
    public final /* synthetic */ String A06;

    public HFR(FbUserSession fbUserSession, C273418w c273418w, G6C g6c, C34053G2c c34053G2c, GKX gkx, Runnable runnable, String str) {
        this.A04 = gkx;
        this.A00 = fbUserSession;
        this.A02 = g6c;
        this.A05 = runnable;
        this.A01 = c273418w;
        this.A06 = str;
        this.A03 = c34053G2c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA04;
        MailboxCallback gxB;
        String str2;
        GKX gkx = this.A04;
        InterfaceC76223ei interfaceC76223ei = gkx.A01;
        if (interfaceC76223ei != null) {
            ECH.A0k(this.A01).A01(interfaceC76223ei);
        }
        FbUserSession fbUserSession = this.A00;
        String str3 = this.A06;
        Runnable runnable = this.A05;
        C34053G2c c34053G2c = this.A03;
        C273418w c273418w = this.A01;
        C35627Gwc c35627Gwc = new C35627Gwc(fbUserSession, c273418w, c34053G2c, gkx, runnable, str3);
        ECH.A0k(c273418w).A00(c35627Gwc);
        gkx.A01 = c35627Gwc;
        C273418w.A0C(((C33931FyK) C273418w.A0D(gkx.A04)).A00).markerPoint(276892616, "start_network_load");
        ((AbstractC63092tJ) C273418w.A0D(gkx.A08)).A0I("rtr_sp_start");
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(gkx.A0C);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36321507630794388L);
        String str4 = null;
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 99770);
        if (zA1X) {
            c0m4A0I.get();
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) Integer.valueOf(C18N.A1X(C1CO.A0B(fbUserSession, 0), 36321507630859925L) ? 51 : 34));
            BroadcastFlowRealTimeFetchParam broadcastFlowRealTimeFetchParam = this.A02.A0A;
            if (broadcastFlowRealTimeFetchParam != null) {
                str2 = broadcastFlowRealTimeFetchParam.A02;
                str4 = broadcastFlowRealTimeFetchParam.A03;
            } else {
                str2 = null;
            }
            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(gkx.A0A).A00("1231747217564692");
            interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            gxB = new GxV(mailboxFutureImplA04, immutableListM411of, mailboxFeature, privacyContextA00, str4, str2, 2);
        } else {
            G6C g6c = this.A02;
            int i = g6c.A01;
            BroadcastFlowRealTimeFetchParam broadcastFlowRealTimeFetchParam2 = g6c.A0A;
            if (broadcastFlowRealTimeFetchParam2 != null) {
                str = broadcastFlowRealTimeFetchParam2.A02;
                str4 = broadcastFlowRealTimeFetchParam2.A03;
            } else {
                str = null;
            }
            interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            gxB = new GxB(mailboxFeature, mailboxFutureImplA04, str4, str, i, 2);
        }
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, gxB, false);
        Handler handlerA00 = ((C1BC) C273418w.A0D(gkx.A06)).A00(EnumC275419y.A06, "RealTimeRankingRequestHandler");
        gkx.A00 = handlerA00;
        handlerA00.postDelayed(runnable, gkx.A03);
    }
}
