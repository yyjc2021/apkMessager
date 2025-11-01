package p000X;

import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailability;

/* renamed from: X.Mzb */
/* loaded from: classes9.dex */
public final class C48340Mzb {
    public final C273418w A00 = C273318u.A00(131245);
    public final Context A01 = C18N.A0D();
    public final C35261ff A02 = (C35261ff) C272118f.A01(16661);

    public final String A00() {
        String str;
        C35261ff c35261ff;
        String str2;
        String string = Settings.Secure.getString(this.A01.getContentResolver(), "android_id");
        C0M4 c0m4 = this.A00.A00;
        C48281MyY c48281MyY = (C48281MyY) c0m4.get();
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
        C24750yX.A0C(googleApiAvailability);
        if (AnonymousClass001.A1O(googleApiAvailability.A05(c48281MyY.A00, 12451000))) {
            try {
                Context context = ((C48281MyY) c0m4.get()).A00;
                if (googleApiAvailability.A05(context, 12451000) != 0) {
                    C18960nH.A0F("AdvertisingIdHelper", AbstractC22351AkC.A00(39));
                    str = "";
                } else {
                    str = AdvertisingIdClient.A00(context).A00;
                }
                if (str != null && str.length() != 0) {
                    return str;
                }
                c35261ff = this.A02;
                str2 = "sem_adid_error_with_null_on_advertisingIdInfo";
            } catch (Exception e) {
                this.A02.A00(AbstractC10760Rg.A1C("sem_adid_error_with_", e));
                return string;
            }
        } else {
            c35261ff = this.A02;
            str2 = "sem_adid_error_with_no_google_play_services";
        }
        c35261ff.A00(str2);
        return string;
    }
}
