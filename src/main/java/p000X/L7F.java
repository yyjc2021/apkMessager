package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.common.dextricks.Constants;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes9.dex */
public class L7F {
    public static final L7F A00 = new L7F();

    public int A04(Context context) {
        return AbstractC44810L6p.A00(context, this);
    }

    public int A05(Context context, int i) {
        int iA01 = GooglePlayServicesUtil.A01(context, i);
        if (GooglePlayServicesUtil.A04(context, iA01)) {
            return 18;
        }
        return iA01;
    }

    public Intent A06(Context context, String str, int i) {
        Intent intentA0C;
        if (i != 1 && i != 2) {
            intentA0C = null;
            if (i == 3) {
                Uri uriFromParts = Uri.fromParts("package", SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, null);
                Intent intentA08 = AnonymousClass001.A08("android.settings.APPLICATION_DETAILS_SETTINGS");
                intentA08.setData(uriFromParts);
                return intentA08;
            }
        } else {
            if (context != null && AbstractC32871au.A00(context)) {
                Intent intentA082 = AnonymousClass001.A08("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
                intentA082.setPackage("com.google.android.wearable.app");
                return intentA082;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("gcore_");
            sbA0k.append(12451000);
            sbA0k.append("-");
            if (!TextUtils.isEmpty(str)) {
                sbA0k.append(str);
            }
            sbA0k.append("-");
            if (context != null) {
                sbA0k.append(context.getPackageName());
            }
            sbA0k.append("-");
            if (context != null) {
                try {
                    C32861at c32861atA00 = C32851as.A00(context);
                    sbA0k.append(c32861atA00.A00.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            String string = sbA0k.toString();
            intentA0C = AbstractC93734aB.A0C();
            Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", SignInWithGoogleFetchHelper.PROVIDER_PACKAGE);
            if (!TextUtils.isEmpty(string)) {
                builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
            }
            intentA0C.setData(builderAppendQueryParameter.build());
            intentA0C.setPackage("com.android.vending");
            intentA0C.addFlags(Constants.LOAD_RESULT_WITH_VDEX_ODEX);
        }
        return intentA0C;
    }
}
