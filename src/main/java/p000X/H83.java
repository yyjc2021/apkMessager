package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class H83 implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f2029$t;
    public final Object A00;
    public final String A01;

    public H83(C5QQ c5qq, String str, int i) {
        this.f2029$t = i;
        if (1 - i != 0) {
            this.A00 = c5qq;
            this.A01 = str;
        } else {
            this.A00 = c5qq;
            this.A01 = str;
        }
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        PendingSendQueueKey pendingSendQueueKey;
        switch (this.f2029$t) {
            case 0:
                InterfaceC22266Aim interfaceC22266Aim = (InterfaceC22266Aim) obj;
                if (interfaceC22266Aim == null) {
                    return AbstractC165617oR.A0h(AnonymousClass001.A0P("Cannot unsubscribe from state sync topic for an ended ConferenceCall"));
                }
                ((C8LA) interfaceC22266Aim).A00.DHH(this.A01);
                ListenableFuture listenableFuture = C1FJ.A01;
                C24750yX.A0C(listenableFuture);
                return listenableFuture;
            case 1:
                C5QQ c5qq = (C5QQ) this.A00;
                String str = this.A01;
                Message message = (Message) obj;
                Preconditions.checkNotNull(message);
                return c5qq.A0M(message, str);
            default:
                FVd fVd = (FVd) obj;
                Message message2 = fVd.A00;
                C5QF c5qfA0k = ECF.A0k(message2);
                ThreadKey threadKey = fVd.A01;
                c5qfA0k.A0V = threadKey;
                PendingSendQueueKey pendingSendQueueKey2 = message2.A0Q;
                if (pendingSendQueueKey2 == null) {
                    pendingSendQueueKey = null;
                } else {
                    Preconditions.checkNotNull(threadKey);
                    C2U8 c2u8 = pendingSendQueueKey2.A00;
                    Preconditions.checkNotNull(c2u8);
                    pendingSendQueueKey = new PendingSendQueueKey(c2u8, threadKey);
                }
                c5qfA0k.A0Q = pendingSendQueueKey;
                Message messageA0g = AbstractC93734aB.A0g(c5qfA0k);
                boolean zA0s = ThreadKey.A0s(threadKey);
                C5QQ c5qq2 = (C5QQ) this.A00;
                if (!zA0s) {
                    return c5qq2.A0M(messageA0g, this.A01);
                }
                return c5qq2.A0P(C5QV.A14, messageA0g, NavigationTrigger.A03("pending_thread_send"), "pending_thread_send", false);
        }
    }

    public H83(C8LM c8lm, String str) {
        this.f2029$t = 0;
        this.A00 = c8lm;
        this.A01 = str;
    }
}
