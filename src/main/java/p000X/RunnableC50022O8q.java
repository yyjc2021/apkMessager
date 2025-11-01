package p000X;

/* renamed from: X.O8q, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50022O8q implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverWebView$initializeQuicksilverInterface$1$onBeginLoad$1";
    public final /* synthetic */ M17 A00;

    public RunnableC50022O8q(M17 m17) {
        this.A00 = m17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M17 m17 = this.A00;
        if (m17.A00 > 0) {
            ((NP2) C273418w.A0D(m17.A0B)).A0I("web_client_retry_attempts", String.valueOf(m17.A00));
        }
    }
}
