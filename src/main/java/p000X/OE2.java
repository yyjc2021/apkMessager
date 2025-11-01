package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class OE2 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverGameGQLMutations$fetchShareLink$1";
    public final /* synthetic */ InterfaceC50528OWz A00;
    public final /* synthetic */ C41721JmR A01;
    public final /* synthetic */ ListenableFuture A02;

    public OE2(InterfaceC50528OWz interfaceC50528OWz, C41721JmR c41721JmR, ListenableFuture listenableFuture) {
        this.A02 = listenableFuture;
        this.A01 = c41721JmR;
        this.A00 = interfaceC50528OWz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.A02;
        C273418w.A0J(this.A01.A02, LFk.A00(this.A00, 45), listenableFuture);
    }
}
