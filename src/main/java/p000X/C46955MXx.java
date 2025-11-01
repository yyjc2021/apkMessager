package p000X;

import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailability;

/* renamed from: X.MXx */
/* loaded from: classes9.dex */
public final class C46955MXx {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public String A00() {
        String str;
        C0NH c0nhA06;
        String str2;
        String str3;
        String string = Settings.Secure.getString(this.A00.getContentResolver(), "android_id");
        C48281MyY c48281MyY = (C48281MyY) C273418w.A0D(this.A02);
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
        C24750yX.A0C(googleApiAvailability);
        if (AnonymousClass001.A1O(googleApiAvailability.A05(c48281MyY.A00, 12451000))) {
            try {
                Context context = ((C48281MyY) C273418w.A0D(this.A02)).A00;
                if (googleApiAvailability.A05(context, 12451000) != 0) {
                    C18960nH.A0F("AdvertisingIdHelper", AbstractC22351AkC.A00(39));
                    str = "";
                } else {
                    str = AdvertisingIdClient.A00(context).A00;
                }
                if (str != null && str.length() != 0) {
                    return str;
                }
                c0nhA06 = C273418w.A06(this.A04);
                str2 = "attribution_sdk:AttributionDeviceProperties";
                str3 = "empty adid";
            } catch (Exception e) {
                C273418w.A06(this.A04).softReport("attribution_sdk:AttributionDeviceProperties", "adid query error", e);
                return string;
            }
        } else {
            c0nhA06 = C273418w.A06(this.A04);
            str2 = "attribution_sdk:AttributionDeviceProperties";
            str3 = "google play services not available";
        }
        c0nhA06.DBI(str2, str3);
        return string;
    }
}
