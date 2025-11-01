package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.maps.delegate.common.interfaces.MapOptions;

/* renamed from: X.JDg */
/* loaded from: classes8.dex */
public abstract class AbstractC40411JDg {
    public static FbMapViewDelegate A00(Context context, FrameLayout frameLayout, FbUserSession fbUserSession, String str) {
        C02A c02aA00;
        C33151bO c33151bO = (C33151bO) C1C7.A04(fbUserSession, 68393);
        MapOptions mapOptions = new MapOptions();
        synchronized (C02A.class) {
            c02aA00 = C02A.A03.A00();
        }
        mapOptions.A04 = c02aA00.A07("mapbox") ? EnumC39989IyE.MAPBOX : EnumC39989IyE.FACEBOOK;
        mapOptions.A06 = "MapViewCreationHelper";
        mapOptions.A08 = str;
        mapOptions.A0F = true;
        mapOptions.A0A = c33151bO.A00();
        mapOptions.A05 = C0RG.A0C;
        FbMapViewDelegate fbMapViewDelegate = new FbMapViewDelegate(context, mapOptions, 681327365);
        if (frameLayout != null) {
            frameLayout.addView(fbMapViewDelegate);
        }
        return fbMapViewDelegate;
    }
}
