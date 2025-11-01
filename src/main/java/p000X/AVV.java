package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.groupaudio.GroupAudioRtcCtaHandler;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes5.dex */
public final class AVV implements Runnable {
    public static final String __redex_internal_original_name = "GroupAudioRtcCtaHandler$invoke$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ InterfaceC22303AjQ A01;
    public final /* synthetic */ Message A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ GroupAudioRtcCtaHandler A04;
    public final /* synthetic */ ListenableFuture A05;
    public final /* synthetic */ String A06;

    public AVV(View view, InterfaceC22303AjQ interfaceC22303AjQ, Message message, ThreadKey threadKey, GroupAudioRtcCtaHandler groupAudioRtcCtaHandler, ListenableFuture listenableFuture, String str) {
        this.A05 = listenableFuture;
        this.A04 = groupAudioRtcCtaHandler;
        this.A00 = view;
        this.A02 = message;
        this.A06 = str;
        this.A01 = interfaceC22303AjQ;
        this.A03 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        ThreadSummary threadSummary = (ThreadSummary) AbstractC85763z2.A00(this.A05);
        C2PF c2pf = (C2PF) C272118f.A01(100108);
        if (threadSummary != null) {
            GroupAudioRtcCtaHandler groupAudioRtcCtaHandler = this.A04;
            if (c2pf.A01(groupAudioRtcCtaHandler.A00, threadSummary)) {
                super/*X.9fw*/.A01(this.A00, this.A02, this.A06);
                return;
            }
        }
        ThreadKey threadKey = this.A03;
        boolean zA1P = threadKey.A1P();
        GroupAudioRtcCtaHandler groupAudioRtcCtaHandler2 = this.A04;
        if (zA1P) {
            FbUserSession fbUserSession = groupAudioRtcCtaHandler2.A00;
            View view = this.A00;
            C24750yX.A0G(fbUserSession, 0);
            AbstractC78323kT.A00(EnumC78313kS.A1B, null, null, null, null);
            C34231GDt c34231GDt = (C34231GDt) AbstractC272018e.A05(99688);
            HTP htp = new HTP(2, fbUserSession, c34231GDt, threadSummary, groupAudioRtcCtaHandler2, view, threadKey);
            C22667ApT c22667ApT = new C22667ApT(37, c34231GDt, threadKey, fbUserSession);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("message_thread_id", C18O.A0g(threadKey));
            SettableFuture settableFutureA06 = ((C1OB) C1C7.A02(null, fbUserSession, 16586)).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C194719Gl.class, null, "MarketplaceCallingMessageThreadQuery", null, "fbandroid", null, -166361127, 0, 964481870L, 964481870L, false, true)));
            C273418w.A0J(c34231GDt.A02, new C190848yh(2, c22667ApT, htp, threadKey), settableFutureA06);
            return;
        }
        View view2 = this.A00;
        Context contextA0B = AbstractC93734aB.A0B(view2);
        Message message = this.A02;
        String str = this.A06;
        InterfaceC22303AjQ interfaceC22303AjQ = this.A01;
        C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(contextA0B);
        c23061AwOA0b.A0P(contextA0B.getResources().getString(2132019646));
        c23061AwOA0b.A0J(contextA0B.getResources().getString(2132019645));
        c23061AwOA0b.A0K(false);
        c23061AwOA0b.A0E(A6v.A00, contextA0B.getResources().getString(2132019644));
        c23061AwOA0b.A0G(new A6k(groupAudioRtcCtaHandler2, message, view2, interfaceC22303AjQ, str, 1), contextA0B.getResources().getString(2132019643));
        c23061AwOA0b.A03();
    }
}
