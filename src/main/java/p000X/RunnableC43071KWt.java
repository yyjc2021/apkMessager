package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.KWt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43071KWt implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverGameGQLMutations$sendArmadilloCustomUpdate$1";
    public final /* synthetic */ JSp A00;
    public final /* synthetic */ C41721JmR A01;
    public final /* synthetic */ ListenableFuture A02;

    public RunnableC43071KWt(JSp jSp, C41721JmR c41721JmR, ListenableFuture listenableFuture) {
        this.A02 = listenableFuture;
        this.A01 = c41721JmR;
        this.A00 = jSp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.A02;
        C273418w.A0J(this.A01.A02, KJX.A01(this.A00, 21), listenableFuture);
    }
}
