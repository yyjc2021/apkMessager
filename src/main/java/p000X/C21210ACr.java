package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ACr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21210ACr implements InterfaceC30122E9i {

    /* renamed from: $t */
    public final int f776$t;
    public final long A00;
    public final Object A01;

    @NeverInline
    public C21210ACr(ThreadKey threadKey, int i, long j) {
        this.f776$t = i;
        this.A00 = j;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC30122E9i
    public void C7A(C1CQ c1cq) {
        C1CQ c1cq2;
        long j;
        ThreadKey threadKey;
        int i;
        switch (this.f776$t) {
            case 0:
                c1cq2 = C1CQ.OUTGOING_REQUEST;
                j = this.A00;
                threadKey = (ThreadKey) this.A01;
                i = 25;
                break;
            case 1:
                C24750yX.A0G(c1cq, 0);
                if (c1cq == C1CQ.ARE_FRIENDS) {
                    c1cq2 = C1CQ.INCOMING_REQUEST;
                    j = this.A00;
                    threadKey = (ThreadKey) this.A01;
                    i = 19;
                    break;
                } else if (c1cq == C1CQ.CAN_REQUEST) {
                    c1cq2 = C1CQ.INCOMING_REQUEST;
                    j = this.A00;
                    threadKey = (ThreadKey) this.A01;
                    i = 20;
                    break;
                } else {
                    return;
                }
            default:
                c1cq2 = C1CQ.CAN_REQUEST;
                j = this.A00;
                threadKey = (ThreadKey) this.A01;
                i = 24;
                break;
        }
        A0U a0u = (A0U) AbstractC272018e.A05(68298);
        A0U.A00(AbstractC210319zi.A00(c1cq2), a0u, Long.valueOf(j), C24750yX.A03(threadKey), threadKey.A12() ? "messenger_encrypted_direct_thread" : AbstractC93724aA.A00(413), i);
    }

    @Override // p000X.InterfaceC30122E9i
    public /* synthetic */ void CcV(boolean z) {
    }
}
