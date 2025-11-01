package p000X;

import com.facebook.locationsharing.core.models.Location;

/* renamed from: X.MeF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47206MeF {
    public static Location A00(C48673NGf c48673NGf) throws J00 {
        if (c48673NGf == null) {
            throw new J00("null immutable location input");
        }
        Long lA03 = c48673NGf.A03();
        Float fA02 = c48673NGf.A02();
        android.location.Location location = c48673NGf.A00;
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        return new Location(AnonymousClass001.A0x(), latitude, longitude, C18P.A03(fA02), AbstractC93754aD.A0A(lA03));
    }
}
