package p000X;

import com.facebook.locationsharing.core.models.Location;
import com.facebook.locationsharing.core.models.PointOfInterest;
import com.facebook.messaging.location.model.NearbyPlace;
import redex.C$StoreFenceHelper;

/* renamed from: X.JDh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40412JDh {
    public static PointOfInterest A00(NearbyPlace nearbyPlace) throws J00 {
        Double d;
        String str;
        Double d2 = nearbyPlace.A01;
        if (d2 == null || (d = nearbyPlace.A02) == null || (str = nearbyPlace.A05) == null) {
            throw new J00("place has no coordinates nor address");
        }
        Location location = new Location(AnonymousClass001.A0x(), d2.doubleValue(), d.doubleValue(), -1, -1L);
        String str2 = nearbyPlace.A07;
        String str3 = nearbyPlace.A0A ? nearbyPlace.A06 : null;
        String str4 = nearbyPlace.A03;
        PointOfInterest pointOfInterest = new PointOfInterest();
        pointOfInterest.A01 = str;
        pointOfInterest.A00 = location;
        pointOfInterest.A02 = str3;
        pointOfInterest.A03 = str4;
        pointOfInterest.A04 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pointOfInterest;
    }
}
