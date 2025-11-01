package p000X;

import com.facebook.rtc.chatd.ChatDHandlerPluginPostmailbox;
import com.facebook.wamsys.wcp.MultiwaySendResult;

/* renamed from: X.LCf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC44915LCf implements Runnable {
    public static final String __redex_internal_original_name = "ChatDHandlerPluginPostmailbox$ChatDHandlerPluginPostMailboxImpl_MEMMultiwayMessageSessionedHandler$1";
    public final /* synthetic */ ChatDHandlerPluginPostmailbox A00;
    public final /* synthetic */ MultiwaySendResult A01;
    public final /* synthetic */ Object A02;

    public RunnableC44915LCf(ChatDHandlerPluginPostmailbox chatDHandlerPluginPostmailbox, MultiwaySendResult multiwaySendResult, Object obj) {
        this.A00 = chatDHandlerPluginPostmailbox;
        this.A01 = multiwaySendResult;
        this.A02 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.internalHandleMessageResponse(this.A01, this.A02);
    }
}
