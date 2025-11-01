package com.facebook.advancedcryptotransport;

import android.content.Context;
import p000X.C06F;
import p000X.C29101Hq;
import p000X.InterfaceC056402f;

/* loaded from: classes2.dex */
public class ACTRegistrationDeviceIdProvider {
    public static volatile InterfaceC056402f sSharedPrefs;

    public static synchronized void initialize(Context context) {
        if (sSharedPrefs == null) {
            sSharedPrefs = C29101Hq.A00(context);
        }
    }

    public static String readRegisteredDeviceId(String str) {
        if (sSharedPrefs == null) {
            return null;
        }
        return sSharedPrefs.getString(str, null);
    }

    public static void removeRegisteredDeviceId(String str) {
        if (sSharedPrefs.contains(str)) {
            C06F c06fAQD = sSharedPrefs.AQD();
            c06fAQD.A07(str);
            c06fAQD.A05();
        }
    }

    public static void saveRegisteredDeviceId(String str, String str2) {
        C06F c06fAQD = sSharedPrefs.AQD();
        c06fAQD.A0A(str, str2);
        c06fAQD.A05();
    }
}
