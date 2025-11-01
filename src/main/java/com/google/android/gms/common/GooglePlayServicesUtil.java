package com.google.android.gms.common;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.common.dextricks.Constants;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC10760Rg;
import p000X.AbstractC32841ar;
import p000X.AbstractC32871au;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C1ZW;
import p000X.C32851as;
import p000X.C33301bf;
import p000X.C46470M7i;
import p000X.L7F;
import p000X.MMB;

/* loaded from: classes2.dex */
public final class GooglePlayServicesUtil {
    public static boolean A00;
    public static boolean A01;

    @Deprecated
    public static final AtomicBoolean A02 = new AtomicBoolean();
    public static final AtomicBoolean A03 = new AtomicBoolean();

    public GooglePlayServicesUtil(int i) {
    }

    @Deprecated
    public static int A00(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:243:0x00a3  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(Context context, int i) throws PackageManager.NameNotFoundException {
        boolean z;
        PackageInfo packageInfo;
        String strValueOf;
        String str;
        try {
            context.getResources().getString(2132020306);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        context.getPackageName();
        if (!A03.get()) {
            synchronized (AbstractC32841ar.A02) {
                if (!AbstractC32841ar.A01) {
                    AbstractC32841ar.A01 = true;
                    try {
                        Bundle bundle = ((PackageItemInfo) C32851as.A00(context).A00.getPackageManager().getApplicationInfo(context.getPackageName(), 128)).metaData;
                        if (bundle != null) {
                            bundle.getString("com.google.app.id");
                            AbstractC32841ar.A00 = bundle.getInt("com.google.android.gms.version");
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        Log.wtf("MetadataValueReader", "This should never happen.", e);
                    }
                }
            }
            int i2 = AbstractC32841ar.A00;
            if (i2 == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (i2 != 12451000) {
                throw new GooglePlayServicesIncorrectManifestValueException(i2);
            }
        }
        if (AbstractC32871au.A00(context)) {
            z = false;
        } else {
            Boolean boolValueOf = AbstractC32871au.A02;
            if (boolValueOf == null) {
                boolean z2 = true;
                if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                    z2 = false;
                }
                boolValueOf = Boolean.valueOf(z2);
                AbstractC32871au.A02 = boolValueOf;
            }
            z = true;
            if (boolValueOf.booleanValue()) {
            }
        }
        if (i >= 0) {
            String packageName = context.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            if (z) {
                try {
                    packageInfo = packageManager.getPackageInfo("com.android.vending", 8256);
                } catch (PackageManager.NameNotFoundException unused2) {
                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing."));
                    return 9;
                }
            } else {
                packageInfo = null;
            }
            try {
                PackageInfo packageInfo2 = packageManager.getPackageInfo(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 64);
                C33301bf.A00(context);
                if (C33301bf.A01(packageInfo2, true)) {
                    if (z) {
                        if (packageInfo == null) {
                            C1ZW.A02(packageInfo);
                        } else if (!C33301bf.A01(packageInfo, true)) {
                            strValueOf = String.valueOf(packageName);
                            str = " requires Google Play Store, but its signature is invalid.";
                        } else if (!packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                            strValueOf = String.valueOf(packageName);
                            str = " requires Google Play Store, but its signature doesn't match that of Google Play services.";
                        }
                    }
                    int i3 = packageInfo2.versionCode;
                    if ((i3 != -1 ? i3 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE : -1) >= i / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) {
                        ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            try {
                                applicationInfo = packageManager.getApplicationInfo(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 0);
                            } catch (PackageManager.NameNotFoundException e2) {
                                Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e2);
                                return 1;
                            }
                        }
                        return !applicationInfo.enabled ? 3 : 0;
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Google Play services out of date for ");
                    sbA0k.append(packageName);
                    sbA0k.append(".  Requires ");
                    sbA0k.append(i);
                    sbA0k.append(AbstractC44809L6o.A00(73));
                    sbA0k.append(i3);
                    Log.w("GooglePlayServicesUtil", sbA0k.toString());
                    return 2;
                }
                strValueOf = String.valueOf(packageName);
                str = " requires Google Play services, but their signature is invalid.";
                Log.w("GooglePlayServicesUtil", strValueOf.concat(str));
                return 9;
            } catch (PackageManager.NameNotFoundException unused3) {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
                return 1;
            }
        }
        C1ZW.A07(false);
        throw C0RU.createAndThrow();
    }

    @Deprecated
    public static void A02(Context context, int i) throws MMB, C46470M7i {
        L7F l7f = L7F.A00;
        int iA05 = l7f.A05(context, i);
        if (iA05 != 0) {
            Intent intentA06 = l7f.A06(context, "e", iA05);
            Log.e("GooglePlayServicesUtil", AbstractC10760Rg.A0V("GooglePlayServices not available due to error ", iA05));
            if (intentA06 != null) {
                throw new C46470M7i(intentA06, iA05);
            }
            throw new MMB(iA05);
        }
    }

    public static boolean A03(Context context) {
        try {
            if (!A00) {
                try {
                    PackageInfo packageInfo = C32851as.A00(context).A00.getPackageManager().getPackageInfo(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 64);
                    C33301bf.A00(context);
                    if (packageInfo == null || C33301bf.A01(packageInfo, false) || !C33301bf.A01(packageInfo, true)) {
                        A01 = false;
                    } else {
                        A01 = true;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);
                }
            }
            return A01 || !"user".equals(Build.TYPE);
        } finally {
            A00 = true;
        }
    }

    @Deprecated
    public static boolean A04(Context context, int i) {
        if (i == 18) {
            return true;
        }
        if (i != 1) {
            return false;
        }
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if (SignInWithGoogleFetchHelper.PROVIDER_PACKAGE.equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            return context.getPackageManager().getApplicationInfo(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED).enabled;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    public GooglePlayServicesUtil() {
    }
}
