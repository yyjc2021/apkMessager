package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Dge */
/* loaded from: classes6.dex */
public final class RunnableC28779Dge implements Runnable {
    public static final String __redex_internal_original_name = "ExpandableStickerSearchTabViewModel$maybeQueryGeneratedStickers$2";
    public final /* synthetic */ C27857DAn A00;
    public final /* synthetic */ ListenableFuture A01;

    public RunnableC28779Dge(C27857DAn c27857DAn, ListenableFuture listenableFuture) {
        this.A01 = listenableFuture;
        this.A00 = c27857DAn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.A01;
        if (listenableFuture.isDone()) {
            return;
        }
        listenableFuture.cancel(true);
        C27857DAn.A02(this.A00, C17700kr.A00, false);
    }
}
