package com.facebook.common.dextricks;

import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipFile;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* renamed from: com.facebook.common.dextricks.Fs */
/* loaded from: classes.dex */
public final class C0096Fs {
    public static File sDalvikCacheDirectory;

    public static void deleteRecursiveNoThrow(File file) {
        if (file != null) {
            try {
                deleteRecursive(file);
            } catch (Exception e) {
                Mlog.m62w(e, "error deleting %s", file);
            }
        }
    }

    public static File findSystemDalvikCache() {
        File file = sDalvikCacheDirectory;
        if (file != null) {
            return file;
        }
        String lowerCase = System.getProperty("os.arch").toLowerCase();
        String str = "arm";
        if (!lowerCase.startsWith("arm")) {
            str = "x86";
            if (!lowerCase.startsWith("x86") && (!lowerCase.startsWith("i") || !lowerCase.endsWith("86"))) {
                throw AbstractC10760Rg.A06("unknown arch: ", lowerCase);
            }
        }
        String str2 = System.getenv("ANDROID_DATA");
        if (str2 == null) {
            str2 = "/data";
        }
        String str3 = String.format("%s/dalvik-cache/%s", str2, str);
        if (!AnonymousClass001.A0G(str3).isDirectory()) {
            str3 = String.format("%s/dalvik-cache", str2);
        }
        File fileA0G = AnonymousClass001.A0G(str3);
        sDalvikCacheDirectory = fileA0G;
        return fileA0G;
    }

    public static RuntimeException runtimeExFrom(Throwable th) {
        return th == null ? AnonymousClass001.A0T("missing exception object") : th instanceof RuntimeException ? (RuntimeException) th : AnonymousClass001.A0U(th);
    }

    public static void safeClose(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                Mlog.m62w(e, "error closing %s", closeable);
            }
        }
    }

    public static String stripLastExtension(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf != -1 ? str.substring(0, iLastIndexOf) : str;
    }

    public static void deleteRecursive(File file) {
        DalvikInternals.deleteRecursive(file.getAbsolutePath());
    }

    @NeverInline
    public static File dexOptGenerateCacheFileName(File file, File file2, String str) {
        String absolutePath = file2.getAbsolutePath();
        if (str != null) {
            absolutePath = AbstractC10760Rg.A0k(absolutePath, "@", str);
        }
        return AnonymousClass001.A0F(file, absolutePath.substring(1).replace("/", "@"));
    }

    public static long discardFromInputStream(InputStream inputStream, long j) {
        int i;
        byte[] bArr = new byte[Constants.LOAD_RESULT_PGO];
        long j2 = 0;
        while (j2 < j && (i = inputStream.read(bArr, 0, (int) Math.min(OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED, j - j2))) != -1) {
            j2 += i;
        }
        return j2;
    }

    public static void fsyncRecursive(File file, Prio prio) {
        if (file.getPath().endsWith("_lock")) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                fsyncRecursive(file2, prio);
            }
        }
        if (file.exists()) {
            DalvikInternals.fsyncNamed(file.getAbsolutePath(), prio.ioPriority);
        }
    }

    public static void mkdirOrThrow(File file) throws IOException {
        if (!file.mkdirs() && !file.isDirectory()) {
            throw AnonymousClass001.A0H(AnonymousClass001.A0Z(file, "cannot mkdir: ", AnonymousClass001.A0k()));
        }
    }

    public static void renameOrThrow(File file, File file2) throws IOException {
        if (!file.exists()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Cannot rename ");
            sbA0k.append(file);
            throw AnonymousClass001.A0H(AnonymousClass001.A0e(" because it doesn't exist", sbA0k));
        }
        if (file.renameTo(file2)) {
            return;
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("rename of ");
        sbA0k2.append(file);
        sbA0k2.append(" to ");
        sbA0k2.append(file2);
        throw AnonymousClass001.A0H(AnonymousClass001.A0e(" failed", sbA0k2));
    }

    public static void safeClose(ZipFile zipFile) throws IOException {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (Exception e) {
                Mlog.m62w(e, "error closing %s", zipFile);
            }
        }
    }
}
