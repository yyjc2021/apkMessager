package com.facebook.breakpad;

import android.content.Context;
import android.os.Build;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.mapbox.mapboxsdk.BuildConfig;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.Formatter;
import java.util.TreeMap;
import p000X.AbstractC14970eT;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class BreakpadManager {
    public static volatile boolean initialized;
    public static volatile File mCrashDirectory;

    public static native void addMappingInfo(String str, byte[] bArr, int i, long j, long j2, long j3);

    public static native void crashProcessByAssert(String str);

    public static native void crashThisProcess();

    public static native void crashThisProcessAsan();

    public static native void crashThisProcessBoundsSan();

    public static native void crashThisProcessGWPAsan();

    public static native boolean disableCoreDumpingImpl();

    public static native boolean enableCoreDumpingImpl(String str);

    public static native void install(String str, String str2, String str3, int i, int i2, boolean z, boolean z2);

    public static native boolean isCoreResourceHardUnlimited();

    public static native boolean isPrivacyModeEnabled();

    public static native boolean nativeContainsKey(String str);

    public static native String nativeGetCustomData(String str);

    public static native void nativeGetCustomDataSnapshot(TreeMap treeMap);

    public static native long nativeGetMinidumpFlags();

    public static native void nativeRemoveCustomData(String str);

    public static native void nativeSetCustomData(String str, String str2);

    public static native boolean nativeSetJvmStreamEnabled(boolean z, boolean z2);

    public static native void nativeSetMinidumpFlags(long j);

    public static native void setVersionInfo(int i, String str, String str2);

    public static native boolean simulateSignalDelivery(int i, String str);

    public static native void uninstall();

    public static synchronized void ensureLoadLibrary() {
        if (!initialized) {
            C20050pB.loadLibrary("breakpad");
            initialized = true;
        }
    }

    public static File getCrashDirectory() {
        if (mCrashDirectory != null) {
            return mCrashDirectory;
        }
        throw AnonymousClass001.A0T("Breakpad not installed");
    }

    public static boolean isActive() {
        return initialized && mCrashDirectory != null;
    }

    public static synchronized void setJvmStreamEnabled(boolean z) {
        boolean z2;
        String property = System.getProperty("java.vm.version");
        if (property == null || property.startsWith("1.") || property.startsWith("0.")) {
            z2 = false;
        } else {
            z2 = true;
            if (z) {
                C20050pB.loadLibrary("breakpad_cpp_helper");
            }
        }
        nativeSetJvmStreamEnabled(z2, z);
    }

    public static void start(Context context) {
        start(context, 0L, 1536000, null, null, false);
    }

    public static boolean containsKey(String str) {
        boolean zNativeContainsKey;
        if (!isActive()) {
            C18960nH.A0F("BreakpadManager", "Breakpad is not active (containsKey).");
        } else if (isEnabledCustomData()) {
            synchronized (BreakpadManager.class) {
                zNativeContainsKey = nativeContainsKey(str);
            }
            return zNativeContainsKey;
        }
        return false;
    }

    @NeverInline
    public static boolean enableCoreDumping(Context context) {
        ensureLoadLibrary();
        if (isCoreResourceHardUnlimited()) {
            return enableCoreDumpingImpl(context.getApplicationInfo().dataDir);
        }
        return false;
    }

    public static String getCustomData(String str) {
        String strNativeGetCustomData;
        if (!isActive()) {
            C18960nH.A0F("BreakpadManager", "Breakpad is not active (getCustomData).");
            return "";
        }
        if (!isEnabledCustomData()) {
            return "";
        }
        synchronized (BreakpadManager.class) {
            strNativeGetCustomData = nativeGetCustomData(str);
        }
        return strNativeGetCustomData;
    }

    public static boolean isEnabledCustomData() {
        ensureLoadLibrary();
        return (nativeGetMinidumpFlags() & OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED) != OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED;
    }

    public static void removeCustomData(String str) {
        if (!isActive()) {
            C18960nH.A0F("BreakpadManager", "Breakpad is not active (removeCustomData).");
        } else if (isEnabledCustomData()) {
            synchronized (BreakpadManager.class) {
                nativeRemoveCustomData(str);
            }
        }
    }

    public static void setCustomData(String str, String str2, Object... objArr) {
        if (!isActive()) {
            C18960nH.A0F("BreakpadManager", "Breakpad is not active (setCustomData).");
            return;
        }
        if (isEnabledCustomData()) {
            synchronized (BreakpadManager.class) {
                if (objArr.length > 0 && str2 != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    Formatter formatter = new Formatter(sbA0k);
                    formatter.format(str2, objArr);
                    formatter.close();
                    str2 = sbA0k.toString();
                }
                nativeSetCustomData(str, str2);
            }
        }
    }

    public static synchronized void start(Context context, long j, int i, String str, String str2, boolean z) {
        String str3 = str;
        synchronized (BreakpadManager.class) {
            ensureLoadLibrary();
            if (mCrashDirectory == null) {
                File fileA00 = AbstractC14970eT.A00(context, 1874789883);
                String absolutePath = fileA00.getAbsolutePath();
                if (str == null) {
                    str3 = "";
                }
                install(absolutePath, str3, str2, 1536000, Build.VERSION.SDK_INT, z, (j & OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED) == OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED);
                mCrashDirectory = fileA00;
                ensureLoadLibrary();
                long jNativeGetMinidumpFlags = j | nativeGetMinidumpFlags() | 2 | 4;
                ensureLoadLibrary();
                nativeSetMinidumpFlags(jNativeGetMinidumpFlags);
                int iA01 = BuildConstants.A01();
                String str4 = Build.FINGERPRINT;
                setVersionInfo(iA01, BuildConfig.VERSION_NAME, str4);
                setCustomData("Fingerprint", str4, new Object[0]);
            }
        }
    }
}
