package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentOptions;

/* loaded from: classes8.dex */
public final class KRW implements Runnable {
    public static final String __redex_internal_original_name = "FiniteLiveLocationSendingEngine$2";
    public final /* synthetic */ C41699Jm1 A00;

    public KRW(C41699Jm1 c41699Jm1) {
        this.A00 = c41699Jm1;
    }

    @Override // java.lang.Runnable
    public void run() {
        C41699Jm1 c41699Jm1 = this.A00;
        if (((C117245fE) ECG.A0t(c41699Jm1.A05.A01.A00)).A01()) {
            c41699Jm1.A03.A01(c41699Jm1.A02).A00(new C42330K3j(this, 4));
        } else {
            c41699Jm1.A01(c41699Jm1.A02);
        }
        c41699Jm1.A01.postDelayed(this, LocationComponentOptions.STALE_STATE_DELAY_MS);
    }
}
