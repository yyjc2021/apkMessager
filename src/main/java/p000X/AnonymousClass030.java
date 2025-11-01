package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.appcomponentmanager.appinit.PreTosAppInit;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.dextricks.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: X.030, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class AnonymousClass030 {
    public static C12640aX A00;
    public static PreTosAppInit A01;

    public static String A03(int i) {
        return i != 1 ? i != 2 ? i != 4 ? i != 8 ? AbstractC10760Rg.A0i("Unknown (type = ", ")", i) : "Provider" : "Service" : "Receiver" : "Activity";
    }

    public static void A05(Context context) throws Throwable {
        PackageManager packageManager = context.getPackageManager();
        context.getPackageName();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iA00 = A00(context, packageManager, new Integer[]{1, 2, 8, 4}, 4);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (iA00 < 0) {
            throw AnonymousClass001.A0T(String.format("Failed to set enable stage %d for pkg[%s], can't resume. Duration[%s]", 3, context.getPackageName(), Long.valueOf(jCurrentTimeMillis2 / 1000)));
        }
        File[] fileArrListFiles = A02(context).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
        int iA002 = BuildConstants.A00();
        File fileA0F = AnonymousClass001.A0F(A02(context), Integer.toString(BuildConstants.A00()));
        fileA0F.getParentFile().mkdirs();
        try {
            new FileOutputStream(fileA0F, false).close();
            if (iA002 == 1) {
                try {
                    fileA0F.setLastModified(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime);
                } catch (PackageManager.NameNotFoundException unused) {
                    throw AnonymousClass001.A0P("Can't get package info for this package.");
                }
            } else if (A00 != null) {
                try {
                    fileA0F.setLastModified(1L);
                } catch (Exception unused2) {
                }
            }
            context.getPackageName();
            context.getPackageName();
            A00 = null;
            A01 = null;
        } catch (IOException e) {
            throw new RuntimeException(AnonymousClass001.A0Z(fileA0F, "Failed to touch file: ", AnonymousClass001.A0k()), e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a8 A[Catch: RuntimeException -> 0x01d9, TryCatch #2 {RuntimeException -> 0x01d9, blocks: (B:6:0x001b, B:7:0x002b, B:9:0x002f, B:11:0x0035, B:12:0x0037, B:20:0x0047, B:47:0x00d4, B:49:0x00d8, B:51:0x00de, B:52:0x00ea, B:53:0x00ed, B:59:0x010f, B:62:0x0118, B:65:0x011f, B:68:0x0128, B:54:0x00fa, B:56:0x0108, B:75:0x014e, B:81:0x015f, B:83:0x0163, B:85:0x0169, B:87:0x016f, B:92:0x017c, B:88:0x0172, B:90:0x0178, B:94:0x0184, B:96:0x0188, B:99:0x0191, B:101:0x0195, B:107:0x01a2, B:110:0x01ab, B:109:0x01a8, B:98:0x018e, B:78:0x0153, B:72:0x0133, B:74:0x0139, B:111:0x01af, B:46:0x00bf, B:21:0x004a, B:22:0x004d, B:23:0x0050, B:27:0x0056, B:28:0x0078, B:36:0x0088, B:42:0x009a, B:43:0x00a1, B:45:0x00a7, B:37:0x008b, B:38:0x0091, B:41:0x0098, B:39:0x0092, B:40:0x0095, B:113:0x01c4, B:114:0x01d8), top: B:131:0x001b, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8 A[Catch: RuntimeException -> 0x01d9, TryCatch #2 {RuntimeException -> 0x01d9, blocks: (B:6:0x001b, B:7:0x002b, B:9:0x002f, B:11:0x0035, B:12:0x0037, B:20:0x0047, B:47:0x00d4, B:49:0x00d8, B:51:0x00de, B:52:0x00ea, B:53:0x00ed, B:59:0x010f, B:62:0x0118, B:65:0x011f, B:68:0x0128, B:54:0x00fa, B:56:0x0108, B:75:0x014e, B:81:0x015f, B:83:0x0163, B:85:0x0169, B:87:0x016f, B:92:0x017c, B:88:0x0172, B:90:0x0178, B:94:0x0184, B:96:0x0188, B:99:0x0191, B:101:0x0195, B:107:0x01a2, B:110:0x01ab, B:109:0x01a8, B:98:0x018e, B:78:0x0153, B:72:0x0133, B:74:0x0139, B:111:0x01af, B:46:0x00bf, B:21:0x004a, B:22:0x004d, B:23:0x0050, B:27:0x0056, B:28:0x0078, B:36:0x0088, B:42:0x009a, B:43:0x00a1, B:45:0x00a7, B:37:0x008b, B:38:0x0091, B:41:0x0098, B:39:0x0092, B:40:0x0095, B:113:0x01c4, B:114:0x01d8), top: B:131:0x001b, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018e A[Catch: RuntimeException -> 0x01d9, TryCatch #2 {RuntimeException -> 0x01d9, blocks: (B:6:0x001b, B:7:0x002b, B:9:0x002f, B:11:0x0035, B:12:0x0037, B:20:0x0047, B:47:0x00d4, B:49:0x00d8, B:51:0x00de, B:52:0x00ea, B:53:0x00ed, B:59:0x010f, B:62:0x0118, B:65:0x011f, B:68:0x0128, B:54:0x00fa, B:56:0x0108, B:75:0x014e, B:81:0x015f, B:83:0x0163, B:85:0x0169, B:87:0x016f, B:92:0x017c, B:88:0x0172, B:90:0x0178, B:94:0x0184, B:96:0x0188, B:99:0x0191, B:101:0x0195, B:107:0x01a2, B:110:0x01ab, B:109:0x01a8, B:98:0x018e, B:78:0x0153, B:72:0x0133, B:74:0x0139, B:111:0x01af, B:46:0x00bf, B:21:0x004a, B:22:0x004d, B:23:0x0050, B:27:0x0056, B:28:0x0078, B:36:0x0088, B:42:0x009a, B:43:0x00a1, B:45:0x00a7, B:37:0x008b, B:38:0x0091, B:41:0x0098, B:39:0x0092, B:40:0x0095, B:113:0x01c4, B:114:0x01d8), top: B:131:0x001b, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(Context context, PackageManager packageManager, Integer[] numArr, int i) throws Throwable {
        int iIntValue;
        List list;
        ComponentInfo[] componentInfoArr;
        ComponentInfo componentInfoA01;
        boolean z;
        C12640aX c12640aX;
        C12640aX c12640aX2;
        Bundle bundle;
        PackageInfo packageInfo;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Integer num : numArr) {
            try {
                String packageName = context.getPackageName();
                iIntValue = num.intValue();
                int i3 = iIntValue | 512 | 512 | Constants.LOAD_RESULT_PGO;
                try {
                    C12640aX c12640aX3 = A00;
                    if (c12640aX3 != null && c12640aX3.A00.AA1) {
                        i3 |= 128;
                    }
                    packageInfo = packageManager.getPackageInfo(packageName, i3);
                } catch (Exception e) {
                    Log.w("AppComponentManager", String.format("Got error while trying to get components of type[%s]. Fallback to manifest parsing..", A03(iIntValue)), e);
                    try {
                        C12670ab c12670abA03 = new C12700ae().A03(AnonymousClass001.A0G(context.getApplicationInfo().sourceDir));
                        if (iIntValue == 1) {
                            list = c12670abA03.A03;
                        } else if (iIntValue == 2) {
                            list = c12670abA03.A05;
                        } else if (iIntValue == 4) {
                            list = c12670abA03.A06;
                        } else {
                            if (iIntValue != 8) {
                                throw AbstractC10760Rg.A03("Unsupported component type: ", iIntValue);
                            }
                            list = c12670abA03.A04;
                        }
                        componentInfoArr = new ComponentInfo[list.size()];
                        for (int i4 = 0; i4 < list.size(); i4++) {
                            ComponentInfo componentInfo = new ComponentInfo();
                            componentInfoArr[i4] = componentInfo;
                            ((PackageItemInfo) componentInfo).packageName = c12670abA03.A00;
                            ((PackageItemInfo) componentInfoArr[i4]).name = (String) list.get(i4);
                        }
                    } catch (Exception e2) {
                        C18960nH.A0K("AppComponentManager", "Error getting components type[%s] from the XML.", e2, Integer.valueOf(iIntValue));
                        throw new RuntimeException("Error getting components from the XML", e2);
                    }
                }
            } catch (RuntimeException e3) {
                Log.e("AppComponentManager", String.format("updateComponents failed to update type[%s] error[%s]", A03(num.intValue()), e3.getMessage()), e3);
                arrayList.add(num);
            }
            if (iIntValue == 1) {
                componentInfoArr = packageInfo.activities;
            } else if (iIntValue == 2) {
                componentInfoArr = packageInfo.receivers;
            } else if (iIntValue != 4) {
                if (iIntValue == 8) {
                    componentInfoArr = packageInfo.providers;
                }
                Log.w("AppComponentManager", String.format("getComponentsForType component list was null for type[%s].", Integer.valueOf(iIntValue)));
                componentInfoArr = new ComponentInfo[0];
                int length = componentInfoArr.length;
                for (ComponentInfo componentInfo2 : componentInfoArr) {
                    Bundle bundle2 = ((PackageItemInfo) componentInfo2).metaData;
                    if (bundle2 != null) {
                        String string = bundle2.getString("enable-stage", "enable-normal");
                        switch (string.hashCode()) {
                            case -2055805548:
                                if (!string.equals("enable-cold-pretos")) {
                                    C18960nH.A0N("AppComponentManager", "Could not match enable stage value \"%s\" for %s", string, ((PackageItemInfo) componentInfo2).name);
                                    break;
                                }
                                break;
                            case -338306349:
                                if (!string.equals("enable-warm-pretos")) {
                                    C18960nH.A0N("AppComponentManager", "Could not match enable stage value \"%s\" for %s", string, ((PackageItemInfo) componentInfo2).name);
                                    break;
                                }
                                break;
                            case -301967247:
                                if (!string.equals("enable-normal")) {
                                    C18960nH.A0N("AppComponentManager", "Could not match enable stage value \"%s\" for %s", string, ((PackageItemInfo) componentInfo2).name);
                                    break;
                                }
                                break;
                            case 1434842880:
                                if (!string.equals("enable-after-login-urgent")) {
                                    C18960nH.A0N("AppComponentManager", "Could not match enable stage value \"%s\" for %s", string, ((PackageItemInfo) componentInfo2).name);
                                    break;
                                }
                                break;
                            default:
                                C18960nH.A0N("AppComponentManager", "Could not match enable stage value \"%s\" for %s", string, ((PackageItemInfo) componentInfo2).name);
                                break;
                        }
                    }
                    ComponentName componentName = new ComponentName(((PackageItemInfo) componentInfo2).packageName, ((PackageItemInfo) componentInfo2).name);
                    int i5 = 1;
                    C12640aX c12640aX4 = A00;
                    if (c12640aX4 == null || !c12640aX4.A00.AA1) {
                        componentInfoA01 = A01(componentName, packageManager, iIntValue, true);
                        if (componentInfoA01 == null) {
                            C18960nH.A0N("AppComponentManager", "Error getting component info with meta-data name[%s] type[%s]. Assuming component is not disabled-by-default...", componentName.getClassName(), A03(iIntValue));
                            z = false;
                        }
                        c12640aX = A00;
                        if (c12640aX != null || !c12640aX.A00.AAu) {
                            packageManager.getComponentEnabledSetting(componentName);
                        }
                        c12640aX2 = A00;
                        if (c12640aX2 != null || !c12640aX2.A00.AAQ || (!z && i5 == 1 && !componentInfo2.isEnabled())) {
                            packageManager.setComponentEnabledSetting(componentName, i5, 1);
                        }
                    } else {
                        componentInfoA01 = componentInfo2;
                    }
                    z = ((PackageItemInfo) componentInfoA01).metaData == null ? false : !r15.getBoolean("default-state", true);
                    if (z) {
                        C12640aX c12640aX5 = A00;
                        if (c12640aX5 == null || !c12640aX5.A00.AA1) {
                            if (packageManager.getComponentEnabledSetting(componentName) == 1) {
                                bundle = ((PackageItemInfo) componentInfoA01).metaData;
                                if (bundle != null || !bundle.getBoolean("cmp_manager.persist_state", false)) {
                                }
                            }
                            i5 = 0;
                        } else {
                            if (packageManager.getComponentEnabledSetting(componentName) == 1) {
                                bundle = ((PackageItemInfo) componentInfo2).metaData;
                                if (bundle != null) {
                                }
                            }
                            i5 = 0;
                        }
                    }
                    c12640aX = A00;
                    if (c12640aX != null) {
                        packageManager.getComponentEnabledSetting(componentName);
                    }
                    c12640aX2 = A00;
                    if (c12640aX2 != null) {
                        packageManager.setComponentEnabledSetting(componentName, i5, 1);
                    }
                }
                Log.w("AppComponentManager", String.format("updateComponents successfully updated all %s components of type[%s]", Integer.valueOf(length), num));
                i2 += length;
            } else {
                componentInfoArr = packageInfo.services;
            }
            if (componentInfoArr == null) {
                Log.w("AppComponentManager", String.format("getComponentsForType component list was null for type[%s].", Integer.valueOf(iIntValue)));
                componentInfoArr = new ComponentInfo[0];
            }
            int length2 = componentInfoArr.length;
            while (i < length2) {
            }
            Log.w("AppComponentManager", String.format("updateComponents successfully updated all %s components of type[%s]", Integer.valueOf(length2), num));
            i2 += length2;
        }
        if (arrayList.size() == 0) {
            return i2;
        }
        Object[] objArrA1a = AnonymousClass001.A1a(arrayList, i);
        if (i == 0) {
            Log.w("AppComponentManager", String.format("updateComponents Failed updating components for types[%s]. No more retries left.", objArrA1a));
            return -1;
        }
        Log.w("AppComponentManager", String.format("updateComponents Failed updating components for types[%s]. Retries left[%s]", objArrA1a));
        return A00(context, packageManager, (Integer[]) arrayList.toArray(new Integer[0]), i - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ComponentInfo A01(ComponentName componentName, PackageManager packageManager, int i, boolean z) {
        boolean z2;
        int i2 = z ? 33408 : 33280;
        try {
            if (i == 1) {
                return packageManager.getActivityInfo(componentName, i2);
            }
            if (i == 2) {
                return packageManager.getReceiverInfo(componentName, i2);
            }
            if (i == 4) {
                return packageManager.getServiceInfo(componentName, i2);
            }
            if (i != 8) {
                return null;
            }
            return packageManager.getProviderInfo(componentName, i2);
        } catch (PackageManager.NameNotFoundException unused) {
            if (z) {
                z2 = A01(componentName, packageManager, i, false) != null;
            }
            C18960nH.A0N("AppComponentManager", "getComponentInfo couldn't find component name[%s] type[%s] getMetaData[%s]%s", componentName.getClassName(), A03(i), Boolean.valueOf(z), (z && z2) ? ", BUT succeeded without asking for metadata." : ".");
            return null;
        }
    }

    public static File A02(Context context) {
        return new File(AbstractC14970eT.A00(context, 1436876361), "versions");
    }

    public static void A04(Context context) throws Throwable {
        File fileA02 = A02(context);
        int iA00 = BuildConstants.A00();
        File file = new File(fileA02, Integer.toString(iA00));
        if (!file.exists()) {
            Integer numValueOf = Integer.valueOf(iA00);
            try {
                int i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                if (i != iA00) {
                    C18960nH.A0G("AppComponentManager", String.format(Locale.US, "Android PackageManager returned version code: %d, apk version code is: %d", Integer.valueOf(i), numValueOf));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                throw AnonymousClass001.A0P("Can't get package info for this package.");
            }
        } else {
            if (iA00 != 1) {
                return;
            }
            try {
                if (file.lastModified() / 1000 >= context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime / 1000) {
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                throw AnonymousClass001.A0P("Can't get package info for this package.");
            }
        }
        if (A01 != null) {
            A00 = new C12640aX();
        }
        A05(context);
    }
}
