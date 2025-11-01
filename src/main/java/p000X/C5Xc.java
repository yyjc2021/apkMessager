package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.5Xc, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Xc implements Runnable {
    public static final String __redex_internal_original_name = "AsyncMetadataHelper$decorateFromFutures$result$1";
    public final /* synthetic */ InterfaceC162737jH A00;
    public final /* synthetic */ ListenableFuture A01;
    public final /* synthetic */ ListenableFuture A02;

    public C5Xc(InterfaceC162737jH interfaceC162737jH, ListenableFuture listenableFuture, ListenableFuture listenableFuture2) {
        this.A00 = interfaceC162737jH;
        this.A01 = listenableFuture;
        this.A02 = listenableFuture2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.A00.ANK(this.A01.get(), this.A02.get());
        } catch (InterruptedException | ExecutionException unused) {
        }
    }
}
