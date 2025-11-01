package p000X;

import android.os.Handler;
import com.facebook.locationsharing.core.models.LiveLocationSession;

/* loaded from: classes8.dex */
public final class KRH implements Runnable {
    public static final String __redex_internal_original_name = "LocationSharingPresenter$1";
    public final /* synthetic */ C37744Hvw A00;

    public KRH(C37744Hvw c37744Hvw) {
        this.A00 = c37744Hvw;
    }

    @Override // java.lang.Runnable
    public void run() {
        C37744Hvw c37744Hvw = this.A00;
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            AbstractC37745Hvx.A07(c37744Hvw, Long.valueOf(System.currentTimeMillis()), "CURRENT_TIME_UPDATED");
            LiveLocationSession liveLocationSession = C37744Hvw.A00(c37744Hvw).A03;
            if (liveLocationSession != null && !JDI.A00(liveLocationSession)) {
                C37744Hvw.A02(c37744Hvw, liveLocationSession, null, false);
            }
            Handler handler = c37744Hvw.A04;
            long j = c37744Hvw.A00;
            if (j <= 0) {
                j = 10000;
            }
            handler.postDelayed(this, j);
        }
    }
}
