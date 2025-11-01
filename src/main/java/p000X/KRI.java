package p000X;

import com.facebook.locationsharing.core.models.Location;

/* loaded from: classes8.dex */
public final class KRI implements Runnable {
    public static final String __redex_internal_original_name = "LocationSharingPresenter$2";
    public final /* synthetic */ C37744Hvw A00;

    public KRI(C37744Hvw c37744Hvw) {
        this.A00 = c37744Hvw;
    }

    @Override // java.lang.Runnable
    public void run() {
        Location location;
        C37744Hvw c37744Hvw = this.A00;
        if (!((AbstractC40147J2l) c37744Hvw).A01 || (location = C37744Hvw.A00(c37744Hvw).A05) == null) {
            return;
        }
        c37744Hvw.A0G.AXt(new C42330K3j(this, 0), location.A00, location.A01);
    }
}
