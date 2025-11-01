package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DNk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28135DNk implements HQ1 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadSummary A01;
    public final /* synthetic */ CZQ A02;

    public C28135DNk(FbUserSession fbUserSession, ThreadSummary threadSummary, CZQ czq) {
        this.A02 = czq;
        this.A00 = fbUserSession;
        this.A01 = threadSummary;
    }

    @Override // p000X.HQ1
    public void BxL() {
    }

    @Override // p000X.HQ1
    public void C4K() {
    }

    @Override // p000X.HQ1
    public void onSuccess() {
        CZQ czq = this.A02;
        InterfaceC30129E9p interfaceC30129E9p = czq.A04;
        if (interfaceC30129E9p != null) {
            interfaceC30129E9p.CBb();
        }
        ((C1OF) C273418w.A0D(czq.A02)).A0B(this.A00, ImmutableList.m411of((Object) this.A01.A0i), "MessageRequestsActionHelper");
    }
}
