package p000X;

import android.text.TextUtils;
import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.locationsharing.core.models.LocationSharingPresenterState;
import com.facebook.locationsharing.core.models.PointOfInterest;
import com.google.common.collect.ImmutableList;

/* renamed from: X.KBj */
/* loaded from: classes8.dex */
public final class C42537KBj implements InterfaceC44274Ktv {
    public C40617JLl A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44274Ktv
    public /* bridge */ /* synthetic */ void Bv2() {
        C37744Hvw c37744Hvw = this.A00.A00.A06;
        String str = C37744Hvw.A00(c37744Hvw).A0B;
        LocationSharingPresenterState locationSharingPresenterStateA00 = C37744Hvw.A00(c37744Hvw);
        if (str != null) {
            C4GG it = locationSharingPresenterStateA00.A09.iterator();
            while (it.hasNext()) {
                LiveLocationSharer liveLocationSharer = (LiveLocationSharer) it.next();
                if (TextUtils.equals(str, liveLocationSharer.A04)) {
                    Location location = liveLocationSharer.A01;
                    c37744Hvw.A0E.A03(null, location.A00, location.A01);
                }
            }
            return;
        }
        int i = locationSharingPresenterStateA00.A00;
        ImmutableList immutableList = C37744Hvw.A00(c37744Hvw).A07;
        if (i >= 0) {
            PointOfInterest pointOfInterest = (PointOfInterest) immutableList.get(i);
            Location location2 = pointOfInterest.A00;
            c37744Hvw.A0E.A03(pointOfInterest.A01, location2.A00, location2.A01);
        }
    }
}
