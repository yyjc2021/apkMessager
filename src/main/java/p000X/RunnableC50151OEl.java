package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.OEl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50151OEl implements Runnable {
    public static final String __redex_internal_original_name = "ChatEntityLogger$logChatEntityVideoMessageClick$1";
    public final /* synthetic */ C6XU A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RunnableC50151OEl(C6XU c6xu, String str, String str2, String str3) {
        this.A00 = c6xu;
        this.A02 = str;
        this.A03 = str2;
        this.A01 = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6XU c6xu = this.A00;
        SettableFuture settableFutureA00 = C6XU.A00(c6xu, this.A02);
        C273418w.A0J(c6xu.A01, new C49925O4k(c6xu, this.A03, this.A01, 0), settableFutureA00);
    }
}
