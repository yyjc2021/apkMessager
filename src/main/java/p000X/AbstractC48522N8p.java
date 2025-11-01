package p000X;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.N8p, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48522N8p {
    public static final LocationSettingsRequest A00;

    static {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        LocationRequest locationRequestA00 = LocationRequest.A00();
        locationRequestA00.A01 = 100;
        arrayListA0t.add(locationRequestA00);
        LocationSettingsRequest locationSettingsRequest = new LocationSettingsRequest();
        locationSettingsRequest.A00 = arrayListA0t;
        locationSettingsRequest.A01 = true;
        locationSettingsRequest.A02 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = locationSettingsRequest;
    }

    public static final void A00(Context context) {
        AbstractC10200Or.A0B(context, AnonymousClass001.A08("android.settings.LOCATION_SOURCE_SETTINGS"));
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.location.permission.ACTION_LOCATION_SETTING_DISABLED");
        C18O.A0M().A0I(context.getApplicationContext(), intentA08);
    }
}
