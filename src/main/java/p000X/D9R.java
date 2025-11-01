package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;

/* loaded from: classes6.dex */
public abstract class D9R {
    public static String A00(Context context) {
        try {
            int i = C18O.A08(context).densityDpi;
            return i <= 120 ? "ldpi" : i <= 160 ? "mdpi" : i <= 240 ? "hdpi" : i <= 320 ? "xhdpi" : i <= 480 ? "xxhdpi" : i <= 640 ? "xxxhdpi" : "xxxhdpi+";
        } catch (Exception unused) {
            return XplatRemoteAsset.UNKNOWN;
        }
    }

    public static String A01(Context context) {
        try {
            WindowManager windowManager = (WindowManager) AbstractC22360AkL.A0o(context);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (Build.VERSION.SDK_INT < 30) {
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                return AbstractC10760Rg.A0A('x', displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            C24750yX.A0C(bounds);
            return AbstractC10760Rg.A0A('x', bounds.width(), bounds.height());
        } catch (Exception unused) {
            return XplatRemoteAsset.UNKNOWN;
        }
    }

    @NeverInline
    public static final String A02(Configuration configuration) {
        try {
            Locale locale = configuration.getLocales().get(0);
            if (locale != null) {
                String country = locale.getCountry();
                if (country != null) {
                    return country;
                }
            }
        } catch (Exception unused) {
        }
        return XplatRemoteAsset.UNKNOWN;
    }

    @NeverInline
    public static final String A03(Configuration configuration) {
        try {
            Locale locale = configuration.getLocales().get(0);
            if (locale != null) {
                String language = locale.getLanguage();
                if (language != null) {
                    return language;
                }
            }
        } catch (Exception unused) {
        }
        return XplatRemoteAsset.UNKNOWN;
    }
}
