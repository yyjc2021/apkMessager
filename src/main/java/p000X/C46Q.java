package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.46Q, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C46Q extends C4H6 implements Runnable {
    public static final String __redex_internal_original_name = "Futures$NonCancellationPropagatingFuture";
    public ListenableFuture A00;

    @Override // p000X.AbstractC62992t9
    public void afterDone() {
        this.A00 = null;
    }

    @Override // p000X.AbstractC62992t9
    public String pendingToString() {
        ListenableFuture listenableFuture = this.A00;
        if (listenableFuture == null) {
            return null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("delegate=[");
        sbA0k.append(listenableFuture);
        return AnonymousClass001.A0e("]", sbA0k);
    }

    @Override // java.lang.Runnable
    public void run() {
        ListenableFuture listenableFuture = this.A00;
        if (listenableFuture != null) {
            setFuture(listenableFuture);
        }
    }
}
