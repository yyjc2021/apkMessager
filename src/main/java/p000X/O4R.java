package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class O4R implements InterfaceC878647k {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C48052Msm A02;

    public O4R(C48052Msm c48052Msm, long j, long j2) {
        this.A02 = c48052Msm;
        this.A00 = j;
        this.A01 = j2;
    }

    @Override // p000X.InterfaceC878647k
    public ListenableFuture A8o(Object obj) {
        SettableFuture settableFutureA0f = C18N.A0f();
        long j = this.A00 + this.A01;
        C48052Msm c48052Msm = this.A02;
        c48052Msm.A00.postDelayed(new RunnableC50130ODq(this, settableFutureA0f, obj), Math.max(j - C18P.A0D(c48052Msm.A01), 0L));
        return settableFutureA0f;
    }
}
