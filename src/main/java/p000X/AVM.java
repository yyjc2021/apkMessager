package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.groupvideo.GroupVideoRtcCtaHandler;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes5.dex */
public final class AVM implements Runnable {
    public static final String __redex_internal_original_name = "GroupVideoRtcCtaHandler$invoke$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ InterfaceC22303AjQ A01;
    public final /* synthetic */ Message A02;
    public final /* synthetic */ GroupVideoRtcCtaHandler A03;
    public final /* synthetic */ ListenableFuture A04;
    public final /* synthetic */ String A05;

    public AVM(View view, InterfaceC22303AjQ interfaceC22303AjQ, Message message, GroupVideoRtcCtaHandler groupVideoRtcCtaHandler, ListenableFuture listenableFuture, String str) {
        this.A04 = listenableFuture;
        this.A03 = groupVideoRtcCtaHandler;
        this.A00 = view;
        this.A02 = message;
        this.A05 = str;
        this.A01 = interfaceC22303AjQ;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        ThreadSummary threadSummary = (ThreadSummary) AbstractC85763z2.A00(this.A04);
        C2PF c2pf = (C2PF) C272118f.A01(100108);
        if (threadSummary != null) {
            GroupVideoRtcCtaHandler groupVideoRtcCtaHandler = this.A03;
            if (c2pf.A01(groupVideoRtcCtaHandler.A00, threadSummary)) {
                super/*X.9fw*/.A01(this.A00, this.A02, this.A05);
                return;
            }
        }
        GroupVideoRtcCtaHandler groupVideoRtcCtaHandler2 = this.A03;
        View view = this.A00;
        Context contextA0B = AbstractC93734aB.A0B(view);
        Message message = this.A02;
        String str = this.A05;
        InterfaceC22303AjQ interfaceC22303AjQ = this.A01;
        C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(contextA0B);
        c23061AwOA0b.A0P(contextA0B.getResources().getString(2132019649));
        c23061AwOA0b.A0J(contextA0B.getResources().getString(2132019648));
        c23061AwOA0b.A0K(false);
        c23061AwOA0b.A0E(DialogInterfaceOnClickListenerC21088A6w.A00, contextA0B.getResources().getString(2132019644));
        c23061AwOA0b.A0G(new A6k(groupVideoRtcCtaHandler2, message, view, interfaceC22303AjQ, str, 2), contextA0B.getResources().getString(2132019643));
        c23061AwOA0b.A03();
    }
}
