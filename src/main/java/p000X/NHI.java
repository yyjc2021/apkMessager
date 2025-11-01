package p000X;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class NHI {
    public static void A00(Context context, String str) {
        CookieSyncManager cookieSyncManagerCreateInstance = CookieSyncManager.createInstance(context);
        C49101NgX c49101NgXA00 = C49101NgX.A00();
        String cookie = CookieManager.getInstance().getCookie(str);
        if (cookie != null) {
            for (String str2 : cookie.split(";")) {
                c49101NgXA00.Cxs(str, AbstractC10760Rg.A0Z(str2.split(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR)[0].trim(), "=; Expires=Wed, 31 Dec 2095 23:59:59 GMT"));
            }
            cookieSyncManagerCreateInstance.sync();
        }
    }

    public static void A01(C49101NgX c49101NgX) {
        try {
            c49101NgX.flush();
        } catch (Exception e) {
            C18960nH.A0J("BrowserLiteCookieInjector", "Failed to flush cookies", e);
        }
    }

    public static void A02(Set set) {
        C49101NgX c49101NgXA00 = C49101NgX.A00();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            c49101NgXA00.Cxs("https://paypal.com", AbstractC10760Rg.A0Z(AnonymousClass001.A0h(it), "=; Expires=Wed, 31 Dec 2023 23:59:59 GMT"));
        }
        A01(c49101NgXA00);
    }
}
