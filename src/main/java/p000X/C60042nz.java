package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.PowerWhitelistManager;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.2nz */
/* loaded from: classes2.dex */
public final class C60042nz {
    public final Context A00;
    public final PackageManager A01;

    public C60042nz(Context context, PackageManager packageManager) {
        this.A01 = packageManager;
        this.A00 = context;
    }

    public C3Bm A00() throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        PowerWhitelistManager powerWhitelistManager;
        try {
            PackageManager packageManager = this.A01;
            PackageInfo packageInfo = packageManager.getPackageInfo("com.facebook.services", 192);
            if (packageInfo.applicationInfo == null) {
                return null;
            }
            Integer numA00 = AbstractC60072o2.A00(packageInfo);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            if (packageManager.checkPermission("android.permission.CHANGE_DEVICE_IDLE_TEMP_WHITELIST", "com.facebook.services") != 0) {
                hashSetA0x.add(EnumC83293td.FACEBOOK_SERVICES_NO_PERMISSION);
            }
            boolean zIsWhitelisted = false;
            try {
                powerWhitelistManager = (PowerWhitelistManager) this.A00.getSystemService(PowerWhitelistManager.class);
            } catch (Throwable unused) {
            }
            if (powerWhitelistManager != null) {
                zIsWhitelisted = powerWhitelistManager.isWhitelisted("com.facebook.services", true);
                if (!zIsWhitelisted) {
                }
                boolean z = packageInfo.applicationInfo.enabled;
                int i = packageInfo.versionCode;
                boolean zIsEmpty = hashSetA0x.isEmpty();
                applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo != null && (bundle = ((PackageItemInfo) applicationInfo).metaData) != null) {
                    bundle.getInt("com.facebook.services.api.level", 1);
                }
                C3Bm c3Bm = new C3Bm();
                c3Bm.A04 = z;
                c3Bm.A01 = numA00;
                c3Bm.A00 = i;
                c3Bm.A03 = zIsEmpty;
                c3Bm.A02 = hashSetA0x;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3Bm;
            }
            hashSetA0x.add(EnumC83293td.FACEBOOK_SERVICES_NO_DOZE_MODE_WHITELIST);
            boolean z2 = packageInfo.applicationInfo.enabled;
            int i2 = packageInfo.versionCode;
            boolean zIsEmpty2 = hashSetA0x.isEmpty();
            applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null) {
                bundle.getInt("com.facebook.services.api.level", 1);
            }
            C3Bm c3Bm2 = new C3Bm();
            c3Bm2.A04 = z2;
            c3Bm2.A01 = numA00;
            c3Bm2.A00 = i2;
            c3Bm2.A03 = zIsEmpty2;
            c3Bm2.A02 = hashSetA0x;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3Bm2;
        } catch (PackageManager.NameNotFoundException unused2) {
            return null;
        }
    }
}
