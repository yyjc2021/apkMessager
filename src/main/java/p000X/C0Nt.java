package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Nt, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0Nt {
    public static int A00 = 30;
    public static Handler A01;
    public static boolean A02;
    public static final Set A04 = AbstractC061004r.A0G(new String[]{"Pixel", "Pixel 2", "Pixel 2 XL", "Pixel 3", "Pixel 3 XL", "Pixel 3a", "Pixel 3a XL", "Pixel 4", "Pixel 4 XL", "Pixel 4a", "Pixel 4a (5G)", "Pixel 5", "Pixel 5a", "Pixel 6", "Pixel 6 Pro", "Pixel 6a", "Pixel 7", "Pixel 7 Pro", "Pixel C"});
    public static final ConcurrentHashMap A03 = new ConcurrentHashMap();

    public static final boolean A03(Context context, String str, int i) {
        PackageInfo packageInfo;
        String str2;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(str, 0)) != null && (str2 = packageInfo.versionName) != null && str2.length() != 0) {
                if (Integer.parseInt(((String[]) new C03L("\\.").A04(str2, 2).toArray(new String[0]))[0]) >= i) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException | NumberFormatException unused) {
        }
        return false;
    }

    public static final boolean A04(PackageManager packageManager, String str) {
        Number number;
        C24750yX.A0G(str, 1);
        if (packageManager != null) {
            if (!A02 || (number = (Number) A03.get(str)) == null) {
                int i = 2;
                do {
                    try {
                        PackageInfo packageInfo = packageManager.getPackageInfo(str, 128);
                        C24750yX.A0F(packageInfo);
                        A00(packageInfo, str);
                        return true;
                    } catch (PackageManager.NameNotFoundException unused) {
                        if (A02) {
                            A01(str);
                        }
                    } catch (RuntimeException e) {
                        if (AnonymousClass001.A1X(e)) {
                            A01(str);
                            return false;
                        }
                        if (i == 0) {
                            throw e;
                        }
                        i--;
                    }
                } while (-1 < i);
                throw AnonymousClass001.A0P("should be unreachable");
            }
            if (number.intValue() != 1) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A05(PackageManager packageManager, String str, boolean z) throws PackageManager.NameNotFoundException {
        Number number;
        if (packageManager != null) {
            if (z || !A02 || (number = (Number) A03.get(str)) == null) {
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(str, 128);
                    C24750yX.A0F(packageInfo);
                    A00(packageInfo, str);
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    if (applicationInfo != null) {
                        if (applicationInfo.enabled) {
                            return true;
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    A01(str);
                    return false;
                } catch (RuntimeException e) {
                    if (!AnonymousClass001.A1X(e)) {
                        throw e;
                    }
                    A01(str);
                    return false;
                }
            } else if (number.intValue() == 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(PackageInfo packageInfo, final String str) {
        int i;
        if (A02) {
            ConcurrentHashMap concurrentHashMap = A03;
            if (concurrentHashMap.containsKey(str)) {
                return;
            }
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null) {
                i = !applicationInfo.enabled ? 3 : 2;
            }
            AnonymousClass001.A1E(str, concurrentHashMap, i);
            Handler handler = A01;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: X.0lV
                    public static final String __redex_internal_original_name = "DeviceUtil$addToCacheIfAllowed$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0Nt.A03.remove(str);
                    }
                }, A00 * 1000);
            }
        }
    }

    public static final void A01(final String str) {
        if (A02) {
            ConcurrentHashMap concurrentHashMap = A03;
            if (concurrentHashMap.containsKey(str)) {
                return;
            }
            AnonymousClass001.A1E(str, concurrentHashMap, 1);
            Handler handler = A01;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: X.0lU
                    public static final String __redex_internal_original_name = "DeviceUtil$addMissingPackageToCacheIfAllowed$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0Nt.A03.remove(str);
                    }
                }, A00 * 1000);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02() {
        String str = Build.FINGERPRINT;
        C24750yX.A0D(str);
        if (!str.startsWith("generic") && !str.startsWith(XplatRemoteAsset.UNKNOWN)) {
            String str2 = Build.MODEL;
            C24750yX.A0D(str2);
            if (!AbstractC18130li.A0V(str2, "google_sdk", false) && !AbstractC18130li.A0V(str2, "Emulator", false) && !AbstractC18130li.A0V(str2, "Android SDK built for x86", false)) {
                String str3 = Build.MANUFACTURER;
                C24750yX.A0D(str3);
                if (!AbstractC18130li.A0V(str3, "Genymotion", false)) {
                    String str4 = Build.BRAND;
                    C24750yX.A0D(str4);
                    if (str4.startsWith("generic")) {
                        String str5 = Build.DEVICE;
                        C24750yX.A0D(str5);
                        if (!C24750yX.A0W("generic", 1, str5)) {
                            if (!"google_sdk".equals(Build.PRODUCT)) {
                                String str6 = Build.HARDWARE;
                                C24750yX.A0D(str6);
                                if (!AbstractC18130li.A0V(str6, "ranchu", false)) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
