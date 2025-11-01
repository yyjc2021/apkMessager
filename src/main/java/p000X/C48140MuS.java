package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.mapbox.mapboxsdk.BuildConfig;

/* renamed from: X.MuS */
/* loaded from: classes9.dex */
public final class C48140MuS {
    public String A00;
    public final Context A01;
    public final C273418w A02 = AbstractC93734aB.A0b();
    public final String A03;
    public final C17980lP A04;

    public C48140MuS() throws PackageManager.NameNotFoundException {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        this.A03 = ((C0L4) C271918d.A00(131144).get()).AZO();
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.A04 = c17980lP;
        try {
            PackageManager packageManager = contextA0D.getPackageManager();
            if (packageManager != null) {
                PackageInfo packageInfo = packageManager.getPackageInfo(contextA0D.getPackageName(), 0);
                this.A00 = packageInfo == null ? BuildConfig.VERSION_NAME : packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException e) {
            C18960nH.A0I("CloudGamingUtils", "Error init AppVersionInfo.", e);
        }
    }
}
