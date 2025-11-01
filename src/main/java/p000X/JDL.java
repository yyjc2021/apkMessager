package p000X;

import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.locationsharing.core.models.PointOfInterest;

/* loaded from: classes8.dex */
public abstract class JDL {
    public static final Address A00(PointOfInterest pointOfInterest) {
        String str;
        String str2 = pointOfInterest.A02;
        if (str2 != null && str2.length() != 0 && (str = pointOfInterest.A04) != null && str.length() != 0) {
            throw AnonymousClass001.A0L("\"pointOfInterest\" must pass \"isAddress()\"");
        }
        String str3 = pointOfInterest.A01;
        C2N6.A07(str3, ECE.A00(71));
        Location location = pointOfInterest.A00;
        C2N6.A07(location, "location");
        return new Address(location, str3, false);
    }
}
