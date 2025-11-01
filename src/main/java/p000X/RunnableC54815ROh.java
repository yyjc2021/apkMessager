package p000X;

import android.os.Handler;

/* renamed from: X.ROh */
/* loaded from: classes10.dex */
public final class RunnableC54815ROh implements Runnable {
    public static final String __redex_internal_original_name = "DashMediaSource$3";
    public final /* synthetic */ C51450OtX A00;

    public RunnableC54815ROh(C51450OtX c51450OtX) {
        this.A00 = c51450OtX;
    }

    @Override // java.lang.Runnable
    public void run() {
        C51450OtX c51450OtX = this.A00;
        C51450OtX c51450OtX2 = C51450OtX.$redex_init_class;
        Handler handler = c51450OtX.A08;
        if (handler != null) {
            handler.removeCallbacks(c51450OtX.A0U);
        }
    }
}
