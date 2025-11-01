package p000X;

import android.os.Handler;
import com.facebook.locationsharing.core.models.LocationSharingPresenterState;

/* loaded from: classes8.dex */
public final class KRJ implements Runnable {
    public static final String __redex_internal_original_name = "LocationSharingPresenter$4";
    public final /* synthetic */ C37744Hvw A00;

    public KRJ(C37744Hvw c37744Hvw) {
        this.A00 = c37744Hvw;
    }

    @Override // java.lang.Runnable
    public void run() {
        C37744Hvw c37744Hvw = this.A00;
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            LocationSharingPresenterState locationSharingPresenterStateA00 = C37744Hvw.A00(c37744Hvw);
            ((AbstractC37739Hvr) ((AbstractC37745Hvx) c37744Hvw).A00).A0B(locationSharingPresenterStateA00.A03, locationSharingPresenterStateA00.A09, c37744Hvw.A0L);
            Handler handler = c37744Hvw.A04;
            long j = c37744Hvw.A02;
            if (j <= 0) {
                j = 10000;
            }
            handler.postDelayed(this, j);
        }
    }
}
