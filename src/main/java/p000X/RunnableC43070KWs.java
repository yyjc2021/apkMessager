package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.KWs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43070KWs implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverGameGQLMutations$checkArmadilloCutoverStatus$1";
    public final /* synthetic */ C40794JSq A00;
    public final /* synthetic */ C41721JmR A01;
    public final /* synthetic */ ListenableFuture A02;

    public RunnableC43070KWs(C40794JSq c40794JSq, C41721JmR c41721JmR, ListenableFuture listenableFuture) {
        this.A02 = listenableFuture;
        this.A01 = c41721JmR;
        this.A00 = c40794JSq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.A02;
        C273418w.A0J(this.A01.A02, KJX.A01(this.A00, 20), listenableFuture);
    }
}
