package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class GSW {
    public static final C28051Cd A03 = new C28051Cd("last_redirect_ms");
    public final Context A00 = FbInjector.A00();
    public final C0M4 A01 = AbstractC93744aC.A0H();
    public final C0M4 A02 = AbstractC93744aC.A0F();

    public static final GSW A00() {
        return new GSW();
    }

    public static boolean A01(GSW gsw) {
        return C18P.A0D(gsw.A01) - C18O.A06(C18N.A0Q(gsw.A02), A03) >= 7200000;
    }

    public static boolean A02(GSW gsw) {
        Context context = gsw.A00;
        if (!GLz.A02(context)) {
            return false;
        }
        if (C18N.A1X(C1CO.A08(), 36315825388464420L) && !GLz.A01(context)) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            Preconditions.checkNotNull(packageManager);
            if (packageManager.getPackageInfo("com.facebook.katana", 0).versionCode > 1) {
                return false;
            }
        } catch (PackageManager.NameNotFoundException e) {
            AbstractC19000nL.A04("ProfileViewRedirectExperiment", "Facebook app not found when checking if full Facebook is installed", e);
        }
        return A01(gsw);
    }

    public static boolean A03(GSW gsw) {
        try {
            PackageManager packageManager = gsw.A00.getPackageManager();
            Preconditions.checkNotNull(packageManager);
            return packageManager.getPackageInfo("com.facebook.lite", 0).versionCode > 1;
        } catch (PackageManager.NameNotFoundException e) {
            AbstractC19000nL.A04("ProfileViewRedirectExperiment", "Facebook Lite app not found when checking if Facebook Lite is installed", e);
            return false;
        }
    }
}
