package p000X;

import android.os.Bundle;
import com.facebook.android.maps.model.LatLng;
import com.facebook.location.platform.api.Location;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class G6d {
    public final Bundle A00(String str, String str2, String str3, double d, double d2) {
        Bundle bundleA0G = C18N.A0G();
        if (str == null) {
            str = "";
        }
        bundleA0G.putString("title", str);
        bundleA0G.putString("description", str2);
        bundleA0G.putDouble(Location.LATITUDE, d);
        bundleA0G.putDouble("longitude", d2);
        bundleA0G.putString("placeId", str3);
        bundleA0G.putParcelableArrayList("coordinates", AnonymousClass001.A0v(Arrays.asList(new LatLng(d, d2))));
        return bundleA0G;
    }
}
