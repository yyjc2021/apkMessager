package p000X;

import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import com.facebook.auth.usersession.FbUserSession;
import com.google.android.gms.location.LocationSettingsStates;

/* renamed from: X.MeG */
/* loaded from: classes9.dex */
public abstract class AbstractC47207MeG {
    public static void A00(Context context, Intent intent, FbUserSession fbUserSession, int i) {
        LocationSettingsStates locationSettingsStates;
        C24750yX.A0G(fbUserSession, 0);
        if (i != 1 || intent == null || (locationSettingsStates = (LocationSettingsStates) AbstractC44813L6s.A0Q(intent, LocationSettingsStates.CREATOR, "com.google.android.gms.location.LOCATION_SETTINGS_STATES")) == null) {
            return;
        }
        Object systemService = context.getSystemService("location");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        C18O.A0M().A0I(context, AnonymousClass001.A08((locationSettingsStates.A00 || ((LocationManager) systemService).isProviderEnabled("gps")) ? "com.facebook.orca.location.permission.ACTION_LOCATION_SETTING_ENABLED" : "com.facebook.orca.location.permission.ACTION_LOCATION_SETTING_DISABLED"));
    }
}
