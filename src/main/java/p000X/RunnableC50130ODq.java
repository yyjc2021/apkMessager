package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.ODq */
/* loaded from: classes9.dex */
public final class RunnableC50130ODq implements Runnable {
    public static final String __redex_internal_original_name = "P2pFutureUtil$1$1";
    public final /* synthetic */ O4R A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ Object A02;

    public RunnableC50130ODq(O4R o4r, SettableFuture settableFuture, Object obj) {
        this.A00 = o4r;
        this.A01 = settableFuture;
        this.A02 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.set(this.A02);
    }
}
