package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.Dia, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28899Dia implements Runnable {
    public static final String __redex_internal_original_name = "HighlightsTabComposerMessageSender$sendMessage$2";
    public final /* synthetic */ DWs A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ NavigationTrigger A03;
    public final /* synthetic */ InterfaceC164647mX A04;
    public final /* synthetic */ String A05;

    public RunnableC28899Dia(DWs dWs, Message message, ThreadKey threadKey, NavigationTrigger navigationTrigger, InterfaceC164647mX interfaceC164647mX, String str) {
        this.A00 = dWs;
        this.A02 = threadKey;
        this.A01 = message;
        this.A04 = interfaceC164647mX;
        this.A03 = navigationTrigger;
        this.A05 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DWs dWs = this.A00;
        ThreadKey threadKey = this.A02;
        DWs.A04(dWs, this.A01, threadKey, this.A03, this.A04, this.A05);
    }
}
