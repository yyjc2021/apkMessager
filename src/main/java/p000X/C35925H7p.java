package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.H7p, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35925H7p implements InterfaceC878647k {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ C5QQ A01;
    public final /* synthetic */ String A02;

    public C35925H7p(Message message, C5QQ c5qq, String str) {
        this.A01 = c5qq;
        this.A00 = message;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        C64802wd c64802wd = (C64802wd) obj;
        Message message = this.A00;
        PendingSendQueueKey pendingSendQueueKeyA0K = message.A0Q;
        if (pendingSendQueueKeyA0K == null) {
            pendingSendQueueKeyA0K = this.A01.A0K(message);
        }
        C5QF c5qfA0k = ECF.A0k(message);
        ThreadKey threadKey = c64802wd.A00.A0V;
        c5qfA0k.A0V = threadKey;
        Preconditions.checkNotNull(threadKey);
        C2U8 c2u8 = pendingSendQueueKeyA0K.A00;
        Preconditions.checkNotNull(c2u8);
        c5qfA0k.A0Q = new PendingSendQueueKey(c2u8, threadKey);
        Message messageA0g = AbstractC93734aB.A0g(c5qfA0k);
        boolean zA0s = ThreadKey.A0s(threadKey);
        C5QQ c5qq = this.A01;
        if (!zA0s) {
            return c5qq.A0M(messageA0g, this.A02);
        }
        return c5qq.A0P(C5QV.A14, messageA0g, NavigationTrigger.A03("pending_thread_send"), "pending_thread_send", false);
    }
}
