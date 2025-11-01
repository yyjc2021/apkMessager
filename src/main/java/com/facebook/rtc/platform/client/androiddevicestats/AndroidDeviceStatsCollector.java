package com.facebook.rtc.platform.client.androiddevicestats;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.util.concurrent.ExecutorService;
import org.webrtc.ContextUtils;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C185918p0;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C99X;

/* loaded from: classes5.dex */
public final class AndroidDeviceStatsCollector {
    public static TelephonyCallback callback;
    public static boolean isTelephonyCallbackRegistered;
    public static TelephonyDisplayInfo latestDisplayInfo;
    public static final AndroidDeviceStatsCollector INSTANCE = new AndroidDeviceStatsCollector();
    public static final C0K4 executor$delegate = AnonymousClass016.A00(C0RG.A0C, C185918p0.A00);

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int getActiveCellularType() {
        TelephonyManager telephonyManager;
        int networkType;
        TelephonyDisplayInfo telephonyDisplayInfo;
        Integer numValueOf;
        int iIntValue;
        Context context = ContextUtils.applicationContext;
        if (context != null) {
            Object systemService = context.getSystemService("phone");
            if ((systemService instanceof TelephonyManager) && (telephonyManager = (TelephonyManager) systemService) != null) {
                try {
                    int i = Build.VERSION.SDK_INT;
                    int i2 = 1;
                    if (i >= 29) {
                        networkType = telephonyManager.getDataNetworkType();
                        if (networkType != 3) {
                            if (networkType != 13 && networkType != 20) {
                                switch (networkType) {
                                    case 8:
                                    case 9:
                                    case 10:
                                        break;
                                    default:
                                        return 0;
                                }
                            } else {
                                if (telephonyManager.getDataNetworkType() == 20) {
                                    return 3;
                                }
                                i2 = 2;
                                if (i >= 31 && (telephonyDisplayInfo = latestDisplayInfo) != null && (numValueOf = Integer.valueOf(telephonyDisplayInfo.getOverrideNetworkType())) != null && ((iIntValue = numValueOf.intValue()) == 3 || iIntValue == 5)) {
                                    return 4;
                                }
                            }
                        }
                    } else {
                        networkType = telephonyManager.getNetworkType();
                        if (networkType != 3) {
                            if (networkType == 13) {
                                return 2;
                            }
                            switch (networkType) {
                            }
                        }
                    }
                    return i2;
                } catch (RuntimeException unused) {
                    return 0;
                }
            }
        }
        return 0;
    }

    public static final int getActiveNetworkInfo() {
        Context context;
        ConnectivityManager connectivityManager;
        NetworkCapabilities networkCapabilities;
        try {
            context = ContextUtils.applicationContext;
        } catch (RuntimeException unused) {
        }
        if (context != null) {
            Object systemService = context.getSystemService("connectivity");
            if ((systemService instanceof ConnectivityManager) && (connectivityManager = (ConnectivityManager) systemService) != null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    Network activeNetwork = connectivityManager.getActiveNetwork();
                    if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                        if (networkCapabilities.hasTransport(1)) {
                            return 2;
                        }
                        if (networkCapabilities.hasTransport(0)) {
                            return 1;
                        }
                    }
                } else {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        int type = activeNetworkInfo.getType();
                        if (type != 0) {
                            return type != 1 ? 0 : 2;
                        }
                        return 1;
                    }
                }
            }
        }
        return 0;
    }

    public static final int getDeviceBatteryPercentage() {
        Intent intentRegisterReceiver;
        Context context = ContextUtils.applicationContext;
        int i = -1;
        if (context != null) {
            try {
                intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            } catch (RuntimeException unused) {
            }
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
                int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
                if (intExtra != -1 && intExtra2 != -1) {
                    i = (intExtra * 100) / intExtra2;
                    return i;
                }
                return i;
            }
        }
        return -1;
    }

    public static final int getDeviceThermalStatus() {
        Context context;
        try {
            if (Build.VERSION.SDK_INT >= 29 && (context = ContextUtils.applicationContext) != null) {
                Object systemService = context.getSystemService("power");
                if (systemService == null) {
                    C24750yX.A0K(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                    throw C0RU.createAndThrow();
                }
                PowerManager powerManager = (PowerManager) systemService;
                if (powerManager != null) {
                    return powerManager.getCurrentThermalStatus();
                }
            }
        } catch (RuntimeException unused) {
        }
        return -1;
    }

    public static final boolean getPowerSaveMode() {
        Context context;
        if (Build.VERSION.SDK_INT < 29 || (context = ContextUtils.applicationContext) == null) {
            return false;
        }
        Object systemService = context.getSystemService("power");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            throw C0RU.createAndThrow();
        }
        PowerManager powerManager = (PowerManager) systemService;
        if (powerManager != null) {
            return powerManager.isPowerSaveMode();
        }
        return false;
    }

    public static final boolean isBatteryCharging() {
        Context context = ContextUtils.applicationContext;
        if (context == null) {
            return false;
        }
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                if (intExtra == 2 || intExtra == 5) {
                    return true;
                }
            }
        } catch (RuntimeException unused) {
        }
        return false;
    }

    public static final void registerTelephonyCallback() {
        TelephonyManager telephonyManager;
        if (Build.VERSION.SDK_INT < 31 || isTelephonyCallbackRegistered) {
            return;
        }
        Context context = ContextUtils.applicationContext;
        Object systemService = context != null ? context.getSystemService("phone") : null;
        if (!(systemService instanceof TelephonyManager) || (telephonyManager = (TelephonyManager) systemService) == null) {
            return;
        }
        try {
            C99X c99x = new C99X();
            callback = c99x;
            telephonyManager.registerTelephonyCallback((ExecutorService) C18N.A0q(executor$delegate), c99x);
            isTelephonyCallbackRegistered = true;
        } catch (RuntimeException unused) {
        }
    }

    public static final void unregisterTelephonyCallback() {
        Context context;
        TelephonyManager telephonyManager;
        if (Build.VERSION.SDK_INT < 31 || !isTelephonyCallbackRegistered || (context = ContextUtils.applicationContext) == null) {
            return;
        }
        Object systemService = context.getSystemService("phone");
        if (!(systemService instanceof TelephonyManager) || (telephonyManager = (TelephonyManager) systemService) == null) {
            return;
        }
        try {
            TelephonyCallback telephonyCallback = callback;
            if (telephonyCallback != null) {
                telephonyManager.unregisterTelephonyCallback(telephonyCallback);
            }
            isTelephonyCallbackRegistered = false;
            callback = null;
        } catch (RuntimeException unused) {
        }
    }
}
