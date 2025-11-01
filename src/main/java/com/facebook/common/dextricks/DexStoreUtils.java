package com.facebook.common.dextricks;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.media.attachment.Kaleidoscope;
import dalvik.annotation.optimization.NeverInline;
import dalvik.system.VMRuntime;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p000X.AbstractC10760Rg;

/* loaded from: classes.dex */
public final class DexStoreUtils {
    public static Long ART_VERSION_CODE = null;
    public static final String BASELINE_PROFILE_NAME = "primary.prof";
    public static Long BP_VARIANT_FILE_SIZE = -1L;
    public static int CANARY_IDX = 2;
    public static Long DM_BASELINE_PROFILE_CRC = null;
    public static Long DM_BASELINE_PROFILE_SIZE = null;
    public static Long DM_VDEX_FILE_SIZE = null;
    public static int HASH_IDX = 1;
    public static final String IGNORE_DIRTY_CHECK_PREFIX = "IGNORE_DIRTY_";
    public static String INSTALLER_NAME = null;
    public static Long LAST_APP_INSTALL_OR_UPDATE_TIME = null;
    public static final String MAIN_DEX_STORE_ID = "dex";
    public static final boolean OREO_OR_NEWER = true;
    public static final String SECONDARY_DEX_MANIFEST = "metadata.txt";
    public static final int STORAGE_KIND_ASEC = 3;
    public static final int STORAGE_KIND_EXPAND = 2;
    public static final int STORAGE_KIND_INTERNAL = 1;
    public static final int STORAGE_KIND_OTHER = 0;
    public static final String VDEX_FILE_NAME_IN_BASE_DM = "primary.vdex";

    public static synchronized boolean checkBPVariantFileExistInDM(Context context, String str) {
        int i;
        try {
            String strA0Z = AbstractC10760Rg.A0Z(sha256(str), ".name");
            long jLongValue = BP_VARIANT_FILE_SIZE.longValue();
            if (jLongValue > -1) {
                i = (jLongValue > 0L ? 1 : (jLongValue == 0L ? 0 : -1));
            } else {
                File baseDM = getBaseDM(context);
                if (baseDM.length() > 0) {
                    try {
                        ZipEntry entry = new ZipFile(baseDM).getEntry(strA0Z);
                        if (entry != null) {
                            BP_VARIANT_FILE_SIZE = Long.valueOf(entry.getSize());
                        }
                    } catch (IOException e) {
                        Mlog.m61w("error reading DM file as zip %s", e);
                    }
                }
                i = (BP_VARIANT_FILE_SIZE.longValue() > 0L ? 1 : (BP_VARIANT_FILE_SIZE.longValue() == 0L ? 0 : -1));
            }
        } catch (Exception e2) {
            Mlog.m61w("error getting sha256 for variant %s", e2);
            return false;
        }
        return i > 0;
    }

    public static synchronized long getARTVersion(Context context) {
        long jLongValue;
        String str;
        Object[] objArr;
        Long l = ART_VERSION_CODE;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            PackageManager packageManager = context.getPackageManager();
            jLongValue = -1;
            if (packageManager == null) {
                str = "Could not get package manager";
                objArr = new Object[0];
            } else {
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo("com.google.android.art", Build.VERSION.SDK_INT >= 29 ? Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING : 0);
                    if (packageInfo != null) {
                        long longVersionCode = packageInfo.getLongVersionCode();
                        Long lValueOf = Long.valueOf(longVersionCode);
                        ART_VERSION_CODE = lValueOf;
                        if (lValueOf != null) {
                            jLongValue = longVersionCode;
                        }
                    } else {
                        Mlog.m55e("Could not get pacakge info for com.google.android.art", new Object[0]);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    str = "could not find package com.google.android.art %s";
                    objArr = new Object[]{e};
                }
            }
            Mlog.m55e(str, objArr);
        }
        return jLongValue;
    }

    public static synchronized Long getBaselineProfileInDMCrc(Context context) {
        Long l;
        l = DM_BASELINE_PROFILE_CRC;
        if (l == null) {
            File baseDM = getBaseDM(context);
            if (baseDM.length() > 0) {
                obtainInfoFromDMFile(baseDM);
            }
            l = DM_BASELINE_PROFILE_CRC;
        }
        return l;
    }

    public static synchronized Long getBaselineProfileInDMSize(Context context) {
        Long l;
        l = DM_BASELINE_PROFILE_SIZE;
        if (l == null) {
            File baseDM = getBaseDM(context);
            if (baseDM.length() > 0) {
                obtainInfoFromDMFile(baseDM);
            }
            l = DM_BASELINE_PROFILE_SIZE;
        }
        return l;
    }

    public static synchronized String getInstallerName(Context context) {
        String str;
        Object[] objArr;
        String installerPackageName = INSTALLER_NAME;
        if (installerPackageName == null) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                str = "Could not get package manager";
                objArr = new Object[0];
            } else {
                try {
                    if (Build.VERSION.SDK_INT >= 30) {
                        installerPackageName = packageManager.getInstallSourceInfo(context.getPackageName()).getInstallingPackageName();
                        INSTALLER_NAME = installerPackageName;
                    } else {
                        installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
                        INSTALLER_NAME = installerPackageName;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    str = "Could not find package name %s";
                    objArr = new Object[]{e};
                }
            }
            Mlog.m55e(str, objArr);
            return null;
        }
        return installerPackageName;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030 A[Catch: all -> 0x0039, PHI: r0
      0x0030: PHI (r0v2 java.lang.Long) = (r0v1 java.lang.Long), (r0v7 java.lang.Long) binds: [B:5:0x0007, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0010, B:9:0x0014, B:10:0x0018, B:11:0x001c, B:12:0x0029, B:13:0x0030), top: B:22:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized long getLastAppInstallOrUpdateTime(Context context) {
        long jLongValue;
        String str;
        Object[] objArr;
        Long lValueOf = LAST_APP_INSTALL_OR_UPDATE_TIME;
        jLongValue = -1;
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                str = "Could not get package manager";
                objArr = new Object[0];
            } else {
                String packageName = context.getPackageName();
                try {
                    lValueOf = Long.valueOf(packageManager.getPackageInfo(packageName, 0).lastUpdateTime);
                    LAST_APP_INSTALL_OR_UPDATE_TIME = lValueOf;
                    if (lValueOf != null) {
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    str = "Could not get package info for %s";
                    objArr = new Object[]{packageName};
                }
            }
            Mlog.m55e(str, objArr);
        }
        return jLongValue;
    }

    public static String getMainDexStoreId() {
        return MAIN_DEX_STORE_ID;
    }

    public static DexManifest getSecondaryDexManifest(ResProvider resProvider, boolean z) {
        return DexManifest.loadManifestFrom(resProvider, SECONDARY_DEX_MANIFEST, z);
    }

    public static int getStorageKind(String str) {
        if (str.startsWith("/data/app/")) {
            return 1;
        }
        if (str.startsWith("/mnt/expand/")) {
            return 2;
        }
        return str.startsWith("/mnt/asec/") ? 3 : 0;
    }

    public static synchronized Long getVDexFileInDMSize(Context context) {
        Long l;
        l = DM_VDEX_FILE_SIZE;
        if (l == null) {
            File baseDM = getBaseDM(context);
            if (baseDM.length() > 0) {
                obtainInfoFromDMFile(baseDM);
            }
            l = DM_VDEX_FILE_SIZE;
        }
        return l;
    }

    @NeverInline
    public static boolean isIgnoreDirtyFileName(String str) {
        return str != null && str.startsWith(IGNORE_DIRTY_CHECK_PREFIX);
    }

    public static boolean isMainDexStoreId(String str) {
        return MAIN_DEX_STORE_ID.equals(str);
    }

    public static boolean isSecondaryDexManifest(String str) {
        return SECONDARY_DEX_MANIFEST.equals(str);
    }

    public static File makeIgnoreDirtyCheckFile(File file, String str) {
        return AbstractC10760Rg.A01(IGNORE_DIRTY_CHECK_PREFIX, str, file);
    }

    public static synchronized void obtainInfoFromDMFile(File file) {
        try {
            ZipFile zipFile = new ZipFile(file);
            ZipEntry entry = zipFile.getEntry(VDEX_FILE_NAME_IN_BASE_DM);
            if (entry != null) {
                DM_VDEX_FILE_SIZE = Long.valueOf(entry.getSize());
            }
            ZipEntry entry2 = zipFile.getEntry(BASELINE_PROFILE_NAME);
            if (entry2 != null) {
                DM_BASELINE_PROFILE_CRC = Long.valueOf(entry2.getCrc());
                DM_BASELINE_PROFILE_SIZE = Long.valueOf(entry2.getSize());
            }
        } catch (IOException e) {
            Mlog.m61w("error reading DM file as zip %s", e);
        }
    }

    public static InputStream openSecondaryDexManifest(ResProvider resProvider) {
        return resProvider.open(SECONDARY_DEX_MANIFEST);
    }

    public static String sha1ForFile(String str) throws IllegalAccessException, NoSuchAlgorithmException, IOException, IllegalArgumentException, InvocationTargetException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        FileInputStream fileInputStream = new FileInputStream(str);
        try {
            byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    fileInputStream.close();
                    return toHex(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public static String sha256(String str) {
        return toHex(MessageDigest.getInstance("SHA-256").digest(str.getBytes()));
    }

    public static String toHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = "0123456789abcdef".toCharArray();
        for (byte b : bArr) {
            sb.append(charArray[(b >> 4) & 15]);
            sb.append(charArray[b & 15]);
        }
        return sb.toString();
    }

    public static File getApkDir(Context context) {
        return new File(context.getApplicationInfo().publicSourceDir).getParentFile();
    }

    public static int getBaseApkStorageKind(Context context) {
        return getStorageKind(context.getApplicationInfo().publicSourceDir);
    }

    public static File getBaseAppImage(Context context) {
        return new File(getBaseIsaDir(context), "base.art");
    }

    public static long getBaseAppImageLastModifield(Context context) {
        return getBaseAppImage(context).lastModified();
    }

    public static long getBaseAppImageSize(Context context) {
        return getBaseAppImage(context).length();
    }

    public static File getBaseDM(Context context) {
        return new File(getApkDir(context), "base.dm");
    }

    public static Long getBaseDMSize(Context context) {
        return Long.valueOf(getBaseDM(context).length());
    }

    public static File getBaseIsaDir(Context context) {
        File apkDir = getApkDir(context);
        if (apkDir == null) {
            return null;
        }
        return new File(apkDir, "oat/".concat(VMRuntime.getRuntime().vmInstructionSet()));
    }

    public static File getBaseOdex(Context context) {
        return new File(getBaseIsaDir(context), "base.odex");
    }

    public static long getBaseOdexLastModifield(Context context) {
        return getBaseOdex(context).lastModified();
    }

    public static long getBaseOdexSize(Context context) {
        return getBaseOdex(context).length();
    }

    public static File getBaseVdex(Context context) {
        return new File(getBaseIsaDir(context), "base.vdex");
    }

    public static long getBaseVdexLastModifield(Context context) {
        return getBaseVdex(context).lastModified();
    }

    public static long getBaseVdexSize(Context context) {
        return getBaseVdex(context).length();
    }

    public static File getMainDexStoreLocation(Context context) {
        String strRealpath = context.getApplicationInfo().dataDir;
        if (!OREO_OR_NEWER) {
            strRealpath = DalvikInternals.realpath(strRealpath);
        }
        return new File(strRealpath, MAIN_DEX_STORE_ID);
    }
}
