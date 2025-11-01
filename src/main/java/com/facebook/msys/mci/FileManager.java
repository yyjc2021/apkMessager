package com.facebook.msys.mci;

import android.content.ContentResolver;
import android.net.Uri;
import com.facebook.common.dextricks.Constants;
import com.facebook.msys.mcf.MsysError;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.ObjectStreamException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.io.UTFDataFormatException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.zip.ZipException;
import p000X.AbstractC11170Te;
import p000X.AnonymousClass001;
import p000X.AnonymousClass154;
import p000X.C0C4;
import p000X.C1HP;
import p000X.C20050pB;
import p000X.C3FL;
import p000X.C63172tS;

/* loaded from: classes2.dex */
public class FileManager {
    public static File mCacheDir;
    public static ContentResolver mContentResolver;
    public static volatile boolean sInitialized;

    static {
        synchronized (C3FL.class) {
            if (!C3FL.A00) {
                C20050pB.loadLibrary("msysjniinfrafilemanager");
                C3FL.A00 = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void copyFile(String str, String str2) throws MsysError {
        int i;
        FileOutputStream fileOutputStream;
        int i2;
        int i3;
        int i4;
        AbstractC11170Te.A02("FileManager.copyFile", -766839732);
        try {
            File fileFromPathWithOptionalScheme = getFileFromPathWithOptionalScheme(str2);
            if (fileFromPathWithOptionalScheme.exists()) {
                throw createFileManagerError(2, null);
            }
            File parentFile = getFileFromPathWithOptionalScheme(str2).getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (str.startsWith("content://")) {
                if (mContentResolver != null) {
                    Uri uriA01 = C0C4.A01(new AnonymousClass154(), str);
                    i2 = 3;
                    if (uriA01 != null) {
                        try {
                            try {
                                InputStream inputStreamOpenInputStream = mContentResolver.openInputStream(uriA01);
                                try {
                                    fileOutputStream = new FileOutputStream(fileFromPathWithOptionalScheme);
                                    try {
                                        if (inputStreamOpenInputStream == null) {
                                            throw createFileManagerError(1, null);
                                        }
                                        copyInputStreamIntoOutputStream(inputStreamOpenInputStream, fileOutputStream);
                                        fileOutputStream.close();
                                        inputStreamOpenInputStream.close();
                                    } finally {
                                    }
                                } catch (Throwable th) {
                                    if (inputStreamOpenInputStream != null) {
                                        try {
                                            inputStreamOpenInputStream.close();
                                        } catch (Throwable th2) {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (FileNotFoundException e) {
                                throw createFileManagerError(3, e);
                            } catch (InterruptedIOException e2) {
                                e = e2;
                                i3 = 12;
                                throw createFileManagerError(i3, e);
                            } catch (ObjectStreamException e3) {
                                e = e3;
                                i3 = 13;
                                throw createFileManagerError(i3, e);
                            } catch (UTFDataFormatException e4) {
                                e = e4;
                                i3 = 15;
                                throw createFileManagerError(i3, e);
                            } catch (UnsupportedEncodingException e5) {
                                e = e5;
                                i3 = 16;
                                throw createFileManagerError(i3, e);
                            } catch (ZipException e6) {
                                e = e6;
                                i3 = 17;
                                throw createFileManagerError(i3, e);
                            }
                        } catch (CharConversionException e7) {
                            e = e7;
                            i3 = 10;
                            throw createFileManagerError(i3, e);
                        } catch (EOFException e8) {
                            e = e8;
                            i3 = 11;
                            throw createFileManagerError(i3, e);
                        } catch (SyncFailedException e9) {
                            e = e9;
                            i3 = 14;
                            throw createFileManagerError(i3, e);
                        } catch (IOException e10) {
                            String message = e10.getMessage();
                            if (message != null) {
                                i4 = message.contains("space") ? 4 : 1;
                            }
                            throw createFileManagerError(i4, e10);
                        }
                    }
                } else {
                    i2 = 5;
                }
                throw createFileManagerError(i2, null);
            }
            File fileFromPathWithOptionalScheme2 = getFileFromPathWithOptionalScheme(str);
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileFromPathWithOptionalScheme2);
                    try {
                        fileOutputStream = new FileOutputStream(fileFromPathWithOptionalScheme);
                        try {
                            Files.copy(fileInputStream, fileFromPathWithOptionalScheme.toPath(), StandardCopyOption.REPLACE_EXISTING);
                            fileOutputStream.close();
                            fileInputStream.close();
                        } finally {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th4, th5);
                        }
                        throw th4;
                    }
                } catch (CharConversionException e11) {
                    e = e11;
                    i = 10;
                    throw createFileManagerError(i, e);
                } catch (EOFException e12) {
                    e = e12;
                    i = 11;
                    throw createFileManagerError(i, e);
                } catch (InterruptedIOException e13) {
                    e = e13;
                    i = 12;
                    throw createFileManagerError(i, e);
                } catch (ObjectStreamException e14) {
                    e = e14;
                    i = 13;
                    throw createFileManagerError(i, e);
                } catch (SyncFailedException e15) {
                    e = e15;
                    i = 14;
                    throw createFileManagerError(i, e);
                } catch (UTFDataFormatException e16) {
                    e = e16;
                    i = 15;
                    throw createFileManagerError(i, e);
                } catch (UnsupportedEncodingException e17) {
                    e = e17;
                    i = 16;
                    throw createFileManagerError(i, e);
                } catch (IOException e18) {
                    e = e18;
                    String message2 = e.getMessage();
                    if (message2 != null) {
                        i = 4;
                        if (!message2.contains("space")) {
                            i = 1;
                        }
                    }
                    throw createFileManagerError(i, e);
                }
            } catch (FileNotFoundException e19) {
                String strGenerateFileNotFoundError = generateFileNotFoundError(fileFromPathWithOptionalScheme);
                String strGenerateFileNotFoundError2 = generateFileNotFoundError(fileFromPathWithOptionalScheme2);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(e19);
                sbA0k.append(" --Destination file is ");
                sbA0k.append(strGenerateFileNotFoundError);
                sbA0k.append(" --Source file is ");
                sbA0k.append(strGenerateFileNotFoundError2);
                sbA0k.append(" --Stack trace ");
                throw createFileManagerError(3, new FileNotFoundException(AnonymousClass001.A0e(android.util.Log.getStackTraceString(e19), sbA0k)));
            } catch (ZipException e20) {
                e = e20;
                i = 17;
                throw createFileManagerError(i, e);
            }
            AbstractC11170Te.A00(516132253);
        } catch (Throwable th6) {
            AbstractC11170Te.A00(526638303);
            throw th6;
        }
    }

    public static void copyInputStreamIntoOutputStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        AbstractC11170Te.A02("FileManager.copyInputStreamIntoOutputStream", -612725792);
        byte[] bArr = new byte[Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET];
        while (true) {
            int i = inputStream.read(bArr);
            if (i < 0) {
                AbstractC11170Te.A00(1003219040);
                return;
            }
            outputStream.write(bArr, 0, i);
        }
    }

    public static String createCacheDirectory(String str) throws MsysError {
        File fileA0F = AnonymousClass001.A0F(mCacheDir, str);
        if ((fileA0F.exists() && fileA0F.isDirectory()) || fileA0F.mkdirs()) {
            return fileA0F.toString();
        }
        throw createFileManagerError(7, null);
    }

    public static void createDirectory(String str) throws MsysError {
        File fileFromPathWithOptionalScheme = getFileFromPathWithOptionalScheme(str);
        if ((!fileFromPathWithOptionalScheme.exists() || !fileFromPathWithOptionalScheme.isDirectory()) && !fileFromPathWithOptionalScheme.mkdirs()) {
            throw createFileManagerError(7, null);
        }
    }

    public static MsysError createFileManagerError(int i, Throwable th) {
        return new MsysError("com.facebook.msys.filesystem", i, th != null ? Collections.singletonMap(MsysError.getLocalizedFailureReasonKey(), th.toString()) : null);
    }

    public static void deleteItem(String str) throws MsysError {
        if (!deleteItemRecursive(getFileFromPathWithOptionalScheme(str))) {
            throw createFileManagerError(8, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0022 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean deleteItemRecursive(File file) {
        boolean zDelete;
        if (!file.isDirectory()) {
            return file.delete();
        }
        boolean z = true;
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                if (z) {
                    zDelete = deleteItemRecursive(file2);
                    z = true;
                    if (zDelete) {
                    }
                }
                z = false;
            } else {
                if (z) {
                    zDelete = file2.delete();
                    z = true;
                    if (zDelete) {
                    }
                }
                z = false;
            }
        }
        return file.delete() && z;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x002c A[PHI: r5
      0x002c: PHI (r5v7 boolean) = (r5v0 boolean), (r5v8 boolean) binds: [B:32:0x002a, B:30:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0033 A[PHI: r5
      0x0033: PHI (r5v6 boolean) = (r5v0 boolean), (r5v7 boolean) binds: [B:32:0x002a, B:34:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0036 A[PHI: r4 r5
      0x0036: PHI (r4v0 boolean) = (r4v5 boolean), (r4v6 boolean) binds: [B:36:0x0034, B:34:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r5v1 boolean) = (r5v6 boolean), (r5v7 boolean) binds: [B:36:0x0034, B:34:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003d A[PHI: r4 r5
      0x003d: PHI (r4v4 boolean) = (r4v0 boolean), (r4v5 boolean) binds: [B:38:0x003b, B:36:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r5v5 boolean) = (r5v1 boolean), (r5v6 boolean) binds: [B:38:0x003b, B:36:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0040 A[PHI: r3 r4 r5
      0x0040: PHI (r3v3 boolean) = (r3v0 boolean), (r3v4 boolean) binds: [B:38:0x003b, B:40:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r4v3 boolean) = (r4v0 boolean), (r4v4 boolean) binds: [B:38:0x003b, B:40:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r5v4 boolean) = (r5v1 boolean), (r5v5 boolean) binds: [B:38:0x003b, B:40:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0047 A[PHI: r3 r4 r5
      0x0047: PHI (r3v1 boolean) = (r3v3 boolean), (r3v4 boolean) binds: [B:42:0x0045, B:40:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r4v1 boolean) = (r4v3 boolean), (r4v4 boolean) binds: [B:42:0x0045, B:40:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r5v2 boolean) = (r5v4 boolean), (r5v5 boolean) binds: [B:42:0x0045, B:40:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String generateFileNotFoundError(File file) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String absolutePath = file.getAbsolutePath();
        boolean zCanRead = file.canRead();
        boolean zExists = file.exists();
        boolean zCanWrite = file.canWrite();
        long length = file.length();
        long jLastModified = file.lastModified();
        boolean zIsDirectory = file.isDirectory();
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            z = true;
            if (!parentFile.exists()) {
                z = false;
                if (parentFile != null) {
                    z2 = true;
                    if (!parentFile.canRead()) {
                        z2 = false;
                        if (parentFile != null) {
                            z3 = true;
                            if (!parentFile.canWrite()) {
                                z3 = false;
                                if (parentFile != null) {
                                    z4 = parentFile.isDirectory();
                                }
                            }
                        }
                    }
                }
            }
        }
        return String.format(Locale.ROOT, "File Error: Path = %s, Exists = %b, Can Read = %b, Can Write = %b, Size = %d, Last Modified = %d, Is Directory = %b, Parent Path = %s, Parent Exists = %b, Parent Can Read = %b, Parent Can Write = %b, Parent Is Directory = %b", absolutePath, Boolean.valueOf(zExists), Boolean.valueOf(zCanRead), Boolean.valueOf(zCanWrite), Long.valueOf(length), Long.valueOf(jLastModified), Boolean.valueOf(zIsDirectory), parentFile != null ? parentFile.getAbsolutePath() : "<null>", Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4));
    }

    public static long getAvailableDiskSpace() {
        File file = mCacheDir;
        if (file == null) {
            return 0L;
        }
        return getFileFromPathWithOptionalScheme(file.toString()).getFreeSpace();
    }

    public static String getCacheDirectory() {
        return mCacheDir.toString();
    }

    public static synchronized File getFileFromPathWithOptionalScheme(String str) {
        return str.startsWith("file://") ? new File(URI.create(str)) : str.startsWith("cache://") ? AnonymousClass001.A0F(mCacheDir, str.substring(8)) : AnonymousClass001.A0G(str);
    }

    public static boolean isDirectory(String str) {
        File fileFromPathWithOptionalScheme = getFileFromPathWithOptionalScheme(str);
        return fileFromPathWithOptionalScheme.exists() && fileFromPathWithOptionalScheme.isDirectory();
    }

    public static boolean isMCPEnabledForFileManager() {
        return C1HP.A00(18);
    }

    public static boolean itemExists(String str) {
        return getFileFromPathWithOptionalScheme(str).exists();
    }

    public static String[] listDirectory(String str) throws MsysError {
        File[] fileArrListFiles = getFileFromPathWithOptionalScheme(str).listFiles();
        if (fileArrListFiles == null) {
            throw createFileManagerError(6, null);
        }
        int length = fileArrListFiles.length;
        if (length > 1) {
            HashMap map = new HashMap(length + 1, 1.0f);
            int i = 0;
            do {
                File file = fileArrListFiles[i];
                map.put(file, Long.valueOf(file.lastModified()));
                i++;
            } while (i < length);
            Arrays.sort(fileArrListFiles, new C63172tS(map, 5));
        }
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            strArr[i2] = fileArrListFiles[i2].getAbsolutePath();
        }
        return strArr;
    }

    public static void moveFile(String str, String str2) {
        int i;
        AbstractC11170Te.A02("FileManager.moveFile", -767238930);
        try {
            File fileFromPathWithOptionalScheme = getFileFromPathWithOptionalScheme(str);
            File fileFromPathWithOptionalScheme2 = getFileFromPathWithOptionalScheme(str2);
            if (fileFromPathWithOptionalScheme.equals(fileFromPathWithOptionalScheme2)) {
                i = 714495504;
            } else if (fileFromPathWithOptionalScheme.renameTo(fileFromPathWithOptionalScheme2)) {
                i = -1080445344;
            } else {
                copyFile(str, str2);
                if (!fileFromPathWithOptionalScheme.delete()) {
                    throw createFileManagerError(8, null);
                }
                i = -1891552760;
            }
            AbstractC11170Te.A00(i);
        } catch (Throwable th) {
            AbstractC11170Te.A00(-1933485415);
            throw th;
        }
    }

    public static native void nativeInitialize();

    public static byte[] readFile(String str) throws IllegalAccessException, IOException, IllegalArgumentException, MsysError, InvocationTargetException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(getFileFromPathWithOptionalScheme(str), "r");
            try {
                long length = randomAccessFile.length();
                if (length > 2147483647L) {
                    android.util.Log.e("FileUtils", "Cannot read more than 2GB into an array");
                    throw AnonymousClass001.A0H("Cannot read more than 2GB into an array");
                }
                byte[] bArr = new byte[(int) length];
                randomAccessFile.readFully(bArr);
                randomAccessFile.close();
                return bArr;
            } finally {
            }
        } catch (IOException e) {
            throw createFileManagerError(6, e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void writeDataToFile(byte[] bArr, String str, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, MsysError, InvocationTargetException {
        int i;
        File parentFile = getFileFromPathWithOptionalScheme(str).getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        File fileFromPathWithOptionalScheme = getFileFromPathWithOptionalScheme(str);
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileFromPathWithOptionalScheme, z);
                try {
                    copyInputStreamIntoOutputStream(byteArrayInputStream, fileOutputStream);
                    fileOutputStream.close();
                    byteArrayInputStream.close();
                } finally {
                }
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            throw createFileManagerError(3, e);
        } catch (IOException e2) {
            String message = e2.getMessage();
            if (message != null) {
                i = message.contains("space") ? 4 : 1;
            }
            throw createFileManagerError(i, e2);
        }
    }
}
