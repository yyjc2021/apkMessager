package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final /* synthetic */ class HFZ implements Runnable {
    public static final String __redex_internal_original_name = "BroadcastFlowMessageSender$$ExternalSyntheticLambda1";
    public final /* synthetic */ C1CR A00;
    public final /* synthetic */ BroadcastFlowMnetItem A01;
    public final /* synthetic */ InterfaceC36310HNl A02;
    public final /* synthetic */ C33932FyL A03;
    public final /* synthetic */ InterfaceC36404HRe A04;
    public final /* synthetic */ GT7 A05;
    public final /* synthetic */ ListenableFuture A06;
    public final /* synthetic */ ListenableFuture A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;

    public /* synthetic */ HFZ(C1CR c1cr, BroadcastFlowMnetItem broadcastFlowMnetItem, InterfaceC36310HNl interfaceC36310HNl, C33932FyL c33932FyL, InterfaceC36404HRe interfaceC36404HRe, GT7 gt7, ListenableFuture listenableFuture, ListenableFuture listenableFuture2, String str, String str2) {
        this.A05 = gt7;
        this.A06 = listenableFuture;
        this.A04 = interfaceC36404HRe;
        this.A07 = listenableFuture2;
        this.A08 = str;
        this.A03 = c33932FyL;
        this.A02 = interfaceC36310HNl;
        this.A09 = str2;
        this.A01 = broadcastFlowMnetItem;
        this.A00 = c1cr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GT7 gt7 = this.A05;
        ListenableFuture listenableFuture = this.A06;
        InterfaceC36404HRe interfaceC36404HRe = this.A04;
        ListenableFuture listenableFuture2 = this.A07;
        String str = this.A08;
        C33932FyL c33932FyL = this.A03;
        InterfaceC36310HNl interfaceC36310HNl = this.A02;
        String str2 = this.A09;
        BroadcastFlowMnetItem broadcastFlowMnetItem = this.A01;
        C1CR c1cr = this.A00;
        try {
            ThreadKey threadKey = (ThreadKey) listenableFuture.get();
            FbUserSession fbUserSession = gt7.A02;
            C06D.A02(threadKey);
            GT7.A03(fbUserSession, c1cr, threadKey, GT7.A01(threadKey, broadcastFlowMnetItem), interfaceC36310HNl, c33932FyL, interfaceC36404HRe, gt7, listenableFuture2, str, str2);
        } catch (InterruptedException | ExecutionException e) {
            C18960nH.A0J("BroadcastFlowMessageSender", "Failed to fetch ThreadKey!", e);
        }
    }
}
