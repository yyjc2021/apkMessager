package com.facebook.advancedcryptotransport;

import android.content.Context;
import p000X.AnonymousClass001;
import p000X.C06F;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C29101Hq;
import p000X.InterfaceC056402f;

/* loaded from: classes2.dex */
public class PlatformStorageProvider {
    public static volatile InterfaceC056402f sSharedPrefs;

    public static C06F editSharedPreferences(String str, Object obj) {
        if (sSharedPrefs == null) {
            C18960nH.A0P("PlatformStorageProvider", "sSharedPrefs not ready when platformStorageSaveValue is called, key=%s", str);
            return null;
        }
        if (obj instanceof Integer) {
            C06F c06fAQD = sSharedPrefs.AQD();
            c06fAQD.A08(str, AnonymousClass001.A01(obj));
            return c06fAQD;
        }
        if (obj instanceof Boolean) {
            C06F c06fAQD2 = sSharedPrefs.AQD();
            c06fAQD2.A0C(str, AnonymousClass001.A1U(obj));
            return c06fAQD2;
        }
        if (obj instanceof Double) {
            C06F c06fAQD3 = sSharedPrefs.AQD();
            C24750yX.A0G(str, 0);
            C06F.A03(c06fAQD3);
            c06fAQD3.A00.put(str, obj);
        } else {
            if (obj instanceof Long) {
                C06F c06fAQD4 = sSharedPrefs.AQD();
                c06fAQD4.A09(str, ((Number) obj).longValue());
                return c06fAQD4;
            }
            if (obj instanceof String) {
                C06F c06fAQD5 = sSharedPrefs.AQD();
                c06fAQD5.A0A(str, (String) obj);
                return c06fAQD5;
            }
        }
        C18960nH.A0G("PlatformStorageProvider", "unsupported value type when platformStorageSaveValue was called");
        return null;
    }

    public static synchronized void initialize(Context context) {
        if (sSharedPrefs == null) {
            sSharedPrefs = C29101Hq.A00(context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.02f] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static synchronized Object platformStorageGetValue(String str) {
        ?? string = 0;
        string = 0;
        if (sSharedPrefs == null || !sSharedPrefs.contains(str)) {
            if (sSharedPrefs == null) {
                C18960nH.A0P("PlatformStorageProvider", "sSharedPrefs not ready when platformStorageGetValue is called. key=%s", str);
            }
            return null;
        }
        try {
            try {
                try {
                    try {
                        try {
                            string = Integer.valueOf(sSharedPrefs.getInt(str, 0));
                        } catch (RuntimeException unused) {
                            string = Boolean.valueOf(sSharedPrefs.getBoolean(str, false));
                        }
                    } catch (RuntimeException unused2) {
                        string = Long.valueOf(sSharedPrefs.getLong(str, 0L));
                    }
                } catch (RuntimeException unused3) {
                    string = sSharedPrefs.getString(str, string);
                }
            } catch (RuntimeException unused4) {
                string = Double.valueOf(sSharedPrefs.AkM(str, 0.0d));
            }
        } catch (RuntimeException unused5) {
        }
        return string;
    }

    public static synchronized void platformStorageRemoveValue(String str) {
        if (sSharedPrefs != null && sSharedPrefs.contains(str)) {
            C06F c06fAQD = sSharedPrefs.AQD();
            c06fAQD.A07(str);
            c06fAQD.A05();
        } else if (sSharedPrefs == null) {
            C18960nH.A0P("PlatformStorageProvider", "sSharedPrefs not ready when platformStorageRemoveValue is called. key=%s", str);
        }
    }

    public static synchronized void platformStorageSaveValue(String str, Object obj) {
        C06F c06fEditSharedPreferences = editSharedPreferences(str, obj);
        if (c06fEditSharedPreferences != null) {
            c06fEditSharedPreferences.A05();
        }
    }

    public static synchronized boolean platformStorageSaveValueSynchronous(String str, Object obj) {
        C06F c06fEditSharedPreferences = editSharedPreferences(str, obj);
        if (c06fEditSharedPreferences == null) {
            return false;
        }
        return c06fEditSharedPreferences.A0E(1);
    }
}
