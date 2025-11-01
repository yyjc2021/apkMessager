package p000X;

import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Locale;

/* renamed from: X.3Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC70603Me {
    public static Locale A00;
    public static final C0SJ A01 = new C0SJ(0);

    public static String A00(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = C32851as.A00(context).A00;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = ((PackageItemInfo) context.getApplicationInfo()).name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String A01(Context context, int i) {
        int i2;
        String str;
        Resources resources = context.getResources();
        String strA00 = A00(context);
        if (i == 1) {
            i2 = 2132020302;
        } else if (i != 2) {
            if (i != 3) {
                if (i == 5) {
                    str = "common_google_play_services_invalid_account_text";
                } else if (i == 7) {
                    str = "common_google_play_services_network_error_text";
                } else if (i == 9) {
                    i2 = 2132020307;
                } else if (i != 20) {
                    switch (i) {
                        case 16:
                            str = "common_google_play_services_api_unavailable_text";
                            break;
                        case 17:
                            str = "common_google_play_services_sign_in_failed_text";
                            break;
                        case 18:
                            i2 = 2132020311;
                            break;
                        default:
                            i2 = 2132020306;
                            break;
                    }
                } else {
                    str = "common_google_play_services_restricted_profile_text";
                }
                Resources resources2 = context.getResources();
                String strA03 = A03(context, str);
                if (strA03 == null) {
                    strA03 = resources2.getString(2132020306);
                }
                return String.format(resources2.getConfiguration().locale, strA03, strA00);
            }
            i2 = 2132020299;
        } else {
            if (AbstractC32871au.A00(context)) {
                return resources.getString(2132020312);
            }
            i2 = 2132020309;
        }
        return resources.getString(i2, strA00);
    }

    public static String A02(Context context, int i) {
        String str;
        int i2;
        String strA0V;
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                i2 = 2132020303;
                return resources.getString(i2);
            case 2:
                i2 = 2132020310;
                return resources.getString(i2);
            case 3:
                i2 = 2132020300;
                return resources.getString(i2);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                str = "common_google_play_services_invalid_account_title";
                return A03(context, str);
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                str = "common_google_play_services_network_error_title";
                return A03(context, str);
            case 8:
                strA0V = "Internal error occurred. Please see logs for detailed information";
                Log.e("GoogleApiAvailability", strA0V);
                return null;
            case 9:
                strA0V = "Google Play services is invalid. Cannot recover.";
                Log.e("GoogleApiAvailability", strA0V);
                return null;
            case 10:
                strA0V = "Developer error occurred. Please see logs for detailed information";
                Log.e("GoogleApiAvailability", strA0V);
                return null;
            case 11:
                strA0V = "The application is not licensed to the user.";
                Log.e("GoogleApiAvailability", strA0V);
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                strA0V = AbstractC10760Rg.A0V("Unexpected error code ", i);
                Log.e("GoogleApiAvailability", strA0V);
                return null;
            case 16:
                strA0V = "One of the API components you attempted to connect to is not available.";
                Log.e("GoogleApiAvailability", strA0V);
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                str = "common_google_play_services_sign_in_failed_title";
                return A03(context, str);
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                str = "common_google_play_services_restricted_profile_title";
                return A03(context, str);
        }
    }

    public static String A03(Context context, String str) {
        Resources resourcesForApplication;
        C0SJ c0sj = A01;
        synchronized (c0sj) {
            Locale locale = ((C09730Mi) C0JQ.A00(AbstractC165617oR.A0A(context)).A00).A00.get(0);
            if (!locale.equals(A00)) {
                c0sj.clear();
                A00 = locale;
            }
            String str2 = (String) c0sj.get(str);
            if (str2 == null) {
                boolean z = GooglePlayServicesUtil.A00;
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE);
                } catch (PackageManager.NameNotFoundException unused) {
                    resourcesForApplication = null;
                }
                str2 = null;
                if (resourcesForApplication != null) {
                    int identifier = RedexResourcesCompat.getIdentifier(resourcesForApplication, str, "string", SignInWithGoogleFetchHelper.PROVIDER_PACKAGE);
                    if (identifier == 0) {
                        Log.w("GoogleApiAvailability", AbstractC10760Rg.A0Z("Missing resource: ", str));
                    } else {
                        String string = resourcesForApplication.getString(identifier);
                        if (!TextUtils.isEmpty(string)) {
                            c0sj.put(str, string);
                            return string;
                        }
                        Log.w("GoogleApiAvailability", AbstractC10760Rg.A0Z("Got empty resource: ", str));
                    }
                }
            }
            return str2;
        }
    }
}
