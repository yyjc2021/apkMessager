package p000X;

import android.os.Handler;
import android.os.SystemClock;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;

/* renamed from: X.0cT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC13820cT implements Runnable {
    public static final String __redex_internal_original_name = "MqdStatsCollector$$ExternalSyntheticLambda0";
    public final /* synthetic */ C13830cU A00;

    @Override // java.lang.Runnable
    public final void run() {
        C13830cU c13830cU = this.A00;
        if (c13830cU.A04) {
            if (SystemClock.uptimeMillis() - c13830cU.A00 <= LocationComponentOptions.STALE_STATE_DELAY_MS) {
                Handler handlerA09 = c13830cU.A01;
                if (handlerA09 == null) {
                    handlerA09 = AnonymousClass001.A09();
                    c13830cU.A01 = handlerA09;
                }
                handlerA09.postDelayed(new RunnableC13820cT(c13830cU), LocationComponentOptions.STALE_STATE_DELAY_MS);
                return;
            }
            c13830cU.A04 = false;
            Handler handlerA092 = c13830cU.A01;
            if (handlerA092 == null) {
                handlerA092 = AnonymousClass001.A09();
                c13830cU.A01 = handlerA092;
            }
            handlerA092.removeCallbacks(new RunnableC13820cT(c13830cU));
            c13830cU.A05 = true;
        }
    }

    public /* synthetic */ RunnableC13820cT(C13830cU c13830cU) {
        this.A00 = c13830cU;
    }
}
