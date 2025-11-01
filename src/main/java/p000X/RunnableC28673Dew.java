package p000X;

import java.util.Timer;

/* renamed from: X.Dew, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28673Dew implements Runnable {
    public static final String __redex_internal_original_name = "EarlyAccessCountdownXmaComponent$render$1$1$1$1";
    public final /* synthetic */ C1075453g A00;

    public RunnableC28673Dew(C1075453g c1075453g) {
        this.A00 = c1075453g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Timer timer = (Timer) AbstractC22352AkD.A0m(this.A00);
        if (timer != null) {
            timer.cancel();
        }
    }
}
