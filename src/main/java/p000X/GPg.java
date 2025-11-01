package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* loaded from: classes7.dex */
public final class GPg {
    public static String A04;
    public final C33007Fhi A03 = (C33007Fhi) C272118f.A01(101257);
    public final C0M4 A02 = C271818c.A00(3);
    public final C0M4 A00 = C271818c.A00(115108);
    public final C0M4 A01 = C271818c.A00(115107);

    public GPg() {
        Context contextA00 = FbInjector.A00();
        if (A04 == null) {
            PackageManager packageManager = contextA00.getPackageManager();
            String string = contextA00.getApplicationInfo().loadLabel(packageManager).toString();
            A04 = string;
            try {
                AnonymousClass066.A00(packageManager);
                A04 = AbstractC10760Rg.A0k(string, "_", packageManager.getPackageInfo(contextA00.getPackageName(), 0).versionName);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }

    public static Intent A00(String str) {
        return AbstractC93734aB.A0C().setData(C0C4.A04(str)).setFlags(268435456).putExtra("android.intent.extra.REFERRER", A04).putExtra("com.facebook.intent.extra.SKIP_IN_APP_BROWSER", true);
    }

    public static void A01(Context context, GPg gPg, String str, String str2, double d, double d2) {
        String string;
        if (TextUtils.isEmpty(str)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(d);
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            sbA0k.append(d2);
            string = sbA0k.toString();
        } else {
            string = Uri.encode(str);
        }
        if (str2 == null) {
            str2 = "d";
        }
        ((C10E) ((C06I) gPg.A02.get()).A07.get()).A0B(context, A00(StringFormatUtil.formatStrLocaleSafe("%s?daddr=%s &dirflg=%s", "https://maps.google.com/maps", string, str2)));
    }
}
