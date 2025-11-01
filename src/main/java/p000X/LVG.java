package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class LVG extends AbstractC49125Nh8 {
    public static final AnonymousClass154 A01 = new AnonymousClass154();
    public static final ArrayList A00 = AnonymousClass001.A0v(Arrays.asList("com.android.vending", SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, "com.google.market"));

    public static boolean A00(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        for (String str3 : str.replace(" ", "").split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) {
            if (str3.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean A01(String str, String str2, String str3, String str4, boolean z) {
        AnonymousClass154 anonymousClass154;
        Uri uriA01;
        Uri uriA012;
        if (!z) {
            if (!str.startsWith("https://play.google.com/store/apps/details?id=") || (uriA01 = C0C4.A01((anonymousClass154 = A01), str)) == null || (uriA012 = C0C4.A01(anonymousClass154, AbstractC10760Rg.A0Z("https://play.google.com/store/apps/details?", uriA01.getQueryParameter("referrer")))) == null) {
                return false;
            }
            String queryParameter = uriA012.getQueryParameter("ads_account");
            if (!A00(str2, uriA012.getQueryParameter("ads_set")) && !A00(str3, queryParameter)) {
                return AbstractC57752iI.A00(uriA01.getQueryParameter("id"), str4);
            }
        }
        return true;
    }

    @Override // p000X.OZW
    public Bundle AJe(String str, String str2, boolean z) {
        Bundle bundleA06 = AbstractC44813L6s.A06(str, str2, z);
        bundleA06.putStringArrayList("package_names", A00);
        return bundleA06;
    }

    @Override // p000X.OZW
    public boolean DG4(Context context, Bundle bundle) {
        String string = bundle.getString("package_name");
        if (string == null) {
            return false;
        }
        return AbstractC49125Nh8.A02(context, AbstractC22356AkH.A0A(new Uri.Builder().scheme("market").authority("details"), "id", string), bundle);
    }

    @Override // p000X.OZW
    public boolean DG5(Context context, Bundle bundle) {
        String string = bundle.getString("url");
        if (string == null || !string.startsWith("https://play.google.com/store/apps/details?id=")) {
            return false;
        }
        return AbstractC49125Nh8.A02(context, C0C4.A04(string), bundle);
    }
}
