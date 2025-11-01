package p000X;

import android.os.Handler;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DhO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28825DhO implements Runnable {
    public static final String __redex_internal_original_name = "SlidingTextComponentContainer$render$updateRunnable$1";
    public final /* synthetic */ C1075453g A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ Function0 A02;

    public RunnableC28825DhO(C1075453g c1075453g, C2JG c2jg, Function0 function0) {
        this.A02 = function0;
        this.A01 = c2jg;
        this.A00 = c1075453g;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A02.invoke();
        C2JG c2jg = this.A01;
        c2jg.A05(C29916E1j.A00);
        int iA08 = AbstractC165627oS.A08(c2jg);
        Handler handler = (Handler) AbstractC22352AkD.A0m(this.A00);
        if (iA08 < 6) {
            handler.postDelayed(this, TimeUnit.SECONDS.toMillis(3L));
        } else {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
