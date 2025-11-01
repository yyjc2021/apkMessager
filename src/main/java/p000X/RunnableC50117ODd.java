package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.ODd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50117ODd implements Runnable {
    public static final String __redex_internal_original_name = "ChatEntityLogger$logCtaClickEvent$1";
    public final /* synthetic */ C6XU A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public RunnableC50117ODd(C6XU c6xu, String str, String str2) {
        this.A00 = c6xu;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6XU c6xu = this.A00;
        SettableFuture settableFutureA00 = C6XU.A00(c6xu, this.A01);
        C273418w.A0J(c6xu.A01, new C49921O4g(this.A02, c6xu, 5), settableFutureA00);
    }
}
