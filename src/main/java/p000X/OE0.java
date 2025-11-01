package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class OE0 implements Runnable {
    public static final String __redex_internal_original_name = "GameContextInfoFetcher$3";
    public final /* synthetic */ C45I A00;
    public final /* synthetic */ C48382N1l A01;
    public final /* synthetic */ ListenableFuture A02;

    public OE0(C45I c45i, C48382N1l c48382N1l, ListenableFuture listenableFuture) {
        this.A01 = c48382N1l;
        this.A02 = listenableFuture;
        this.A00 = c45i;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC36439HSu.A0b(this.A01.A01).A04(this.A00, this.A02, "game_context_info_query");
    }
}
