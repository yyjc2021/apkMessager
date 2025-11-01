package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.GkG */
/* loaded from: classes7.dex */
public final class C35082GkG implements C4Bx {
    public final /* synthetic */ C1CR A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ BroadcastFlowMnetItem A02;
    public final /* synthetic */ InterfaceC36310HNl A03;
    public final /* synthetic */ C33932FyL A04;
    public final /* synthetic */ InterfaceC36404HRe A05;
    public final /* synthetic */ GT7 A06;
    public final /* synthetic */ ListenableFuture A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;

    public C35082GkG(C1CR c1cr, ThreadKey threadKey, BroadcastFlowMnetItem broadcastFlowMnetItem, InterfaceC36310HNl interfaceC36310HNl, C33932FyL c33932FyL, InterfaceC36404HRe interfaceC36404HRe, GT7 gt7, ListenableFuture listenableFuture, String str, String str2) {
        this.A06 = gt7;
        this.A05 = interfaceC36404HRe;
        this.A07 = listenableFuture;
        this.A08 = str;
        this.A04 = c33932FyL;
        this.A03 = interfaceC36310HNl;
        this.A09 = str2;
        this.A02 = broadcastFlowMnetItem;
        this.A00 = c1cr;
        this.A01 = threadKey;
    }

    @Override // p000X.C4Bx
    public void CY1(User user) {
        GT7 gt7 = this.A06;
        FbUserSession fbUserSession = gt7.A02;
        InterfaceC36404HRe interfaceC36404HRe = this.A05;
        ListenableFuture listenableFuture = this.A07;
        String str = this.A08;
        C33932FyL c33932FyL = this.A04;
        InterfaceC36310HNl interfaceC36310HNl = this.A03;
        String str2 = this.A09;
        BroadcastFlowMnetItem broadcastFlowMnetItem = this.A02;
        C1CR c1cr = this.A00;
        Executor executor = (Executor) C272118f.A01(16436);
        SettableFuture settableFutureA04 = ((C112695Px) gt7.A0J.get()).A04(fbUserSession, user, false);
        settableFutureA04.addListener(new HFZ(c1cr, broadcastFlowMnetItem, interfaceC36310HNl, c33932FyL, interfaceC36404HRe, gt7, settableFutureA04, listenableFuture, str, str2), executor);
    }

    @Override // p000X.C4Bx
    public void onFailure(Throwable th) {
        if (!(th instanceof C5XN)) {
            C18960nH.A0J("BroadcastFlowMessageSender", AbstractC22351AkC.A00(38), th);
            return;
        }
        GT7 gt7 = this.A06;
        FbUserSession fbUserSession = gt7.A02;
        InterfaceC36404HRe interfaceC36404HRe = this.A05;
        ThreadKey threadKey = this.A01;
        ListenableFuture listenableFuture = this.A07;
        String str = this.A08;
        C33932FyL c33932FyL = this.A04;
        InterfaceC36310HNl interfaceC36310HNl = this.A03;
        String str2 = this.A09;
        GT7.A03(fbUserSession, this.A00, threadKey, this.A02, interfaceC36310HNl, c33932FyL, interfaceC36404HRe, gt7, listenableFuture, str, str2);
    }
}
