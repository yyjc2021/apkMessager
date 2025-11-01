package p000X;

import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class O84 implements Runnable {
    public static final String __redex_internal_original_name = "AccountLoginSplashFragment$14";
    public final /* synthetic */ C46178Lso A00;

    public O84(C46178Lso c46178Lso) {
        this.A00 = c46178Lso;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        try {
            C98834jc c98834jcA00 = C98834jc.A00();
            c98834jcA00.A00.await(3000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
        C46178Lso.A05(this.A00);
    }
}
