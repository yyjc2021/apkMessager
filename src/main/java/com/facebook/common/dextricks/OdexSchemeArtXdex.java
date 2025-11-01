package com.facebook.common.dextricks;

import android.system.ErrnoException;
import android.system.Int64Ref;
import android.system.Os;
import android.system.StructStat;
import android.util.Log;
import com.facebook.common.dextricks.DexManifest;
import com.facebook.common.dextricks.DexStore;
import dalvik.annotation.optimization.NeverInline;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC17090jc;
import p000X.AnonymousClass001;
import p000X.C10340Pf;
import p000X.C17080jb;

/* loaded from: classes.dex */
public final class OdexSchemeArtXdex extends OdexSchemeArtTurbo {
    public static final long MIN_DISK_FREE_FOR_MIXED_MODE = 419430400;
    public static final String REGENERATE_SOFT_ERROR_CATEGORY = "OdexSchemeArtXdex_REGEN";
    public static final long STATE_DEX2OAT_CLASSPATH_SET = 2048;
    public static final long STATE_DEX2OAT_QUICKENING_NEEDED = 64;
    public static final long STATE_DEX2OAT_QUICK_ATTEMPTED = 512;
    public static final long STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED = 32768;
    public static final long STATE_DO_PERIODIC_PGO_COMP_FINISHED = 65536;
    public static final long STATE_DO_PERIODIC_PGO_COMP_NEEDED = 16384;
    public static final long STATE_MASK = 20720;
    public static final long STATE_MIXED_ATTEMPTED = 1024;
    public static final long STATE_MIXED_NEEDED = 128;
    public static final long STATE_OATMEAL_QUICKENING_NEEDED = 32;
    public static final long STATE_OATMEAL_QUICK_ATTEMPTED = 256;
    public static final long STATE_OPT_COMPLETED = 16;
    public static final long STATE_PGO_ATTEMPTED = 8192;
    public static final long STATE_PGO_NEEDED = 4096;
    public final DexManifest.Dex[] mDexes;
    public final boolean mIsLoadable;

    public static int A00(C17080jb c17080jb, FileDescriptor fileDescriptor, FileDescriptor fileDescriptor2, int i) {
        int iSendfile = (int) Os.sendfile(fileDescriptor, fileDescriptor2, new Int64Ref(c17080jb.A00), i);
        if (iSendfile >= 0) {
            c17080jb.A00 = iSendfile;
        }
        return iSendfile;
    }

    public static boolean anyOptimizationDone(long j) {
        return (j & STATE_MASK) != 0;
    }

    public static File getCannotTruncateDexFlagFile(File file) {
        return AbstractC10760Rg.A01(DexStoreUtils.IGNORE_DIRTY_CHECK_PREFIX, "cannot_trunc_dex.flg", file);
    }

    public static boolean getCannotTruncateDexesFlag(File file) {
        return AbstractC10760Rg.A01(DexStoreUtils.IGNORE_DIRTY_CHECK_PREFIX, "cannot_trunc_dex.flg", file).exists();
    }

    public static int getOdexFlags() {
        return 1;
    }

    private boolean needsTruncation(File file, int i) {
        return i >= 0 && !dexAppearsTruncated(file, i);
    }

    public static String oatNameFromDexName(String str) {
        if (str.contains(".")) {
            str = AnonymousClass001.A0d(str, str.lastIndexOf(46));
        }
        return AbstractC10760Rg.A0Z(str, DexManifest.ODEX_EXT);
    }

    public static boolean optimizationCompleted(long j) {
        return (j & 16) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5 A[Catch: all -> 0x00bc, TRY_LEAVE, TryCatch #7 {all -> 0x00bc, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0017, B:10:0x001f, B:12:0x0026, B:14:0x0037, B:15:0x0039, B:17:0x003f, B:20:0x0048, B:33:0x00b4, B:23:0x0072, B:22:0x0068, B:32:0x00af, B:30:0x009b, B:27:0x0089, B:29:0x0090, B:34:0x00b5), top: B:54:0x000f, outer: #3, inners: #8, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void truncateWithBackup(File file, File file2, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int iA02;
        int iA00;
        if (i >= 0) {
            C0096Fs.renameOrThrow(file, file2);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    if (AbstractC17090jc.A01 && AbstractC17090jc.A00) {
                        FileDescriptor fd = fileOutputStream.getFD();
                        FileDescriptor fd2 = fileInputStream.getFD();
                        try {
                            iA02 = A02(fd2);
                            if (iA02 >= 0) {
                                int iMin = Math.min(iA02, i);
                                C17080jb c17080jb = new C17080jb();
                                c17080jb.A00 = 0L;
                                int i2 = 0;
                                int i3 = 0;
                                while (i2 < iMin) {
                                    try {
                                        iA00 = A00(c17080jb, fd, fd2, iMin - i2);
                                    } catch (Exception e) {
                                        throw new IOException(e);
                                    } catch (IllegalAccessError | NoClassDefFoundError | NoSuchFieldError | NoSuchMethodError e2) {
                                        Log.w("CopyUtils", "Failed to call send file for copy utils", e2);
                                        AbstractC17090jc.A00 = false;
                                        iA00 = -1;
                                    }
                                    if (iA00 < 0) {
                                        throw AnonymousClass001.A0H(String.format("Failed to send file. Ret: %d", Integer.valueOf(iA00)));
                                    }
                                    i2 += iA00;
                                    int i4 = i3 + 1;
                                    if (i3 > 50) {
                                        throw AnonymousClass001.A0H(String.format("Tried %d times to send file. Progress %d / %d sent: %d", Integer.valueOf(i4), Integer.valueOf(i2), Integer.valueOf(iMin), Integer.valueOf(iA00)));
                                    }
                                    i3 = i4;
                                }
                                if (i2 > 0) {
                                }
                            }
                        } catch (Exception e3) {
                            throw new IOException(e3);
                        } catch (IllegalAccessError | NoClassDefFoundError | NoSuchFieldError | NoSuchMethodError e4) {
                            Log.w("CopyUtils", "Failed to call fstat st.size for copy utils", e4);
                            AbstractC17090jc.A00 = false;
                            iA02 = -1;
                        }
                        throw AnonymousClass001.A0H(String.format("fstat st_size failed with value %d", Integer.valueOf(iA02)));
                    }
                    AbstractC17090jc.A00(fileInputStream, fileOutputStream, i);
                    fileInputStream.close();
                    fileOutputStream.close();
                } finally {
                }
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                    throw th;
                } finally {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d0 A[Catch: IOException -> 0x00f7, TRY_LEAVE, TryCatch #1 {IOException -> 0x00f7, blocks: (B:20:0x00c0, B:22:0x00d0, B:25:0x00db, B:26:0x00e6, B:27:0x00e9, B:23:0x00d3), top: B:37:0x00c0, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e6 A[Catch: IOException -> 0x00f7, TryCatch #1 {IOException -> 0x00f7, blocks: (B:20:0x00c0, B:22:0x00d0, B:25:0x00db, B:26:0x00e6, B:27:0x00e9, B:23:0x00d3), top: B:37:0x00c0, inners: #0 }] */
    @Override // com.facebook.common.dextricks.OdexSchemeArtTurbo, com.facebook.common.dextricks.OdexScheme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void configureClassLoader(File file, ClassLoaderConfiguration classLoaderConfiguration) throws IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, DexStore.RecoverableDexException, InvocationTargetException {
        StringBuilder sbA0n;
        if (!this.mIsLoadable) {
            super.configureClassLoader(file, classLoaderConfiguration);
            return;
        }
        Mlog.assertThat(Arrays.asList(this.expectedFiles).contains(OdexSchemeArtTurbo.OREO_ODEX_DIR), "expect oat dir", new Object[0]);
        DexStore dexStoreFindOpened = DexStore.findOpened(file);
        long jReportStatus = dexStoreFindOpened.reportStatus();
        int i = dexStoreFindOpened.readConfig().artTruncatedDexSize;
        String oreoOdexOutputDirectory = OdexSchemeArtTurbo.getOreoOdexOutputDirectory(file, false);
        Arrays.toString(this.expectedFiles);
        int i2 = 0;
        while (true) {
            String[] strArr = this.expectedFiles;
            if (i2 >= strArr.length) {
                break;
            }
            if (strArr[i2].endsWith(DexManifest.DEX_EXT)) {
                File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(oreoOdexOutputDirectory, oatNameFromDexName(strArr[i2])));
                fileA0G.lastModified();
                fileA0G.length();
                File fileA0F = AnonymousClass001.A0F(file, this.expectedFiles[i2]);
                File fileA01 = AbstractC10760Rg.A01(this.expectedFiles[i2], ".backup", file);
                String strA0Z = AbstractC10760Rg.A0Z("odexSchemeArtXDex.configureClassLoader() status=", Long.toHexString(dexStoreFindOpened.reportStatus()));
                try {
                    if (fileA0F.exists()) {
                        if (fileA0F.length() == 0 && fileA0G.exists()) {
                            sbA0n = AnonymousClass001.A0n(strA0Z);
                            sbA0n.append(" attempting to load 0 length dex file ");
                            sbA0n.append(fileA0F);
                            sbA0n.append(" when we seemed to have already compiled to ");
                            sbA0n.append(fileA0G);
                        }
                        if (shouldTruncateDexesNow(file, fileA0F, jReportStatus, i)) {
                            classLoaderConfiguration.addDex(fileA0F, fileA0G);
                        } else {
                            truncateWithBackup(fileA0F, fileA01, i);
                            try {
                                classLoaderConfiguration.addDex(fileA0F, fileA0G);
                                C0096Fs.deleteRecursive(fileA01);
                            } catch (IOException e) {
                                C0096Fs.renameOrThrow(fileA01, fileA0F);
                                C10340Pf.A00(REGENERATE_SOFT_ERROR_CATEGORY, "failed to load truncated dex", e);
                                dexStoreFindOpened.forceRegenerateOnNextLoad();
                            }
                        }
                    } else {
                        sbA0n = AnonymousClass001.A0n(strA0Z);
                        sbA0n.append(" expected dex file ");
                        sbA0n.append(fileA0F);
                        sbA0n.append(" not found");
                    }
                    if (shouldTruncateDexesNow(file, fileA0F, jReportStatus, i)) {
                    }
                } catch (IOException e2) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("IOException adding dex ");
                    sbA0k.append(fileA0F);
                    C10340Pf.A00(REGENERATE_SOFT_ERROR_CATEGORY, AnonymousClass001.A0e(" will rethrow and attempt recovery", sbA0k), e2);
                    dexStoreFindOpened.forceRegenerateOnNextLoad();
                    throw new DexStore.RecoverableDexException(new IOException(strA0Z, e2));
                }
                strA0Z = sbA0n.toString();
            }
            i2++;
        }
        if (optimizationCompleted(jReportStatus)) {
            dexStoreFindOpened.writeStatusLocked(jReportStatus);
        }
    }

    @Override // com.facebook.common.dextricks.OdexSchemeArtTurbo, com.facebook.common.dextricks.OdexScheme
    public String getSchemeName() {
        return "OdexSchemeArtXdex";
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
    
        if ((r16 & com.facebook.common.dextricks.OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        r6 = 1024;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if ((r16 & com.facebook.common.dextricks.OdexSchemeArtXdex.STATE_PGO_NEEDED) != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        if ((r16 & com.facebook.common.dextricks.OdexSchemeArtXdex.STATE_PGO_ATTEMPTED) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        r6 = r6 | com.facebook.common.dextricks.Constants.LOAD_RESULT_PGO;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if ((r16 & com.facebook.common.dextricks.OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        r6 = r6 | com.facebook.common.dextricks.Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if ((r16 & com.facebook.common.dextricks.OdexSchemeArtXdex.STATE_PGO_ATTEMPTED) == 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        r6 = r6 | 65536;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if ((r16 & com.facebook.common.dextricks.OdexSchemeArtXdex.STATE_DEX2OAT_CLASSPATH_SET) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        r6 = r6 | com.facebook.common.dextricks.Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if ((r16 & com.facebook.common.dextricks.OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_NEEDED) == 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        if ((r16 & com.facebook.common.dextricks.OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED) == 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
    
        if ((r16 & com.facebook.common.dextricks.OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED) == 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
    
        r6 = 131072 | r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
    
        if ((r16 & com.facebook.common.dextricks.OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED) == 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0096, code lost:
    
        return r6 | com.facebook.common.dextricks.Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if ((r16 & 128) != 0) goto L13;
     */
    @Override // com.facebook.common.dextricks.OdexScheme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int loadInformationalStatus(File file, long j) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        FileInputStream fileInputStream;
        String[] strArrMakeExpectedFileListFrom = OdexSchemeArtTurbo.makeExpectedFileListFrom(makeExpectedFileInfoList(this.mDexes, 0L));
        int i = 0;
        String oreoOdexOutputDirectory = OdexSchemeArtTurbo.getOreoOdexOutputDirectory(file, false);
        int i2 = 0;
        while (true) {
            if (i2 >= strArrMakeExpectedFileListFrom.length) {
                break;
            }
            File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(oreoOdexOutputDirectory, oatNameFromDexName(strArrMakeExpectedFileListFrom[i2])));
            if (!fileA0G.exists()) {
                fileA0G.getAbsolutePath();
                break;
            }
            fileA0G.getAbsolutePath();
            try {
                fileInputStream = new FileInputStream(fileA0G);
            } catch (IOException unused) {
                Mlog.m61w(AbstractC10760Rg.A0Z("loadInformationalStatus couldn't open ", fileA0G.getAbsolutePath()), new Object[0]);
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
                try {
                    if (C0096Fs.discardFromInputStream(fileInputStream, STATE_PGO_NEEDED) != STATE_PGO_NEEDED) {
                        Mlog.m61w(AbstractC10760Rg.A0Z("loadInformationalStatus couldn't read more than 4k of the beginning of ", fileA0G.getAbsolutePath()), new Object[0]);
                    } else {
                        AbstractC17090jc.A00(fileInputStream, byteArrayOutputStream, 4096);
                        byteArrayOutputStream.flush();
                    }
                    byteArrayOutputStream.close();
                    fileInputStream.close();
                    i2++;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileInputStream.close();
                } catch (Throwable th4) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                }
                throw th3;
            }
        }
    }

    @NeverInline
    public OdexSchemeArtXdex(DexManifest.Dex[] dexArr, long j) {
        super(1, OdexSchemeArtTurbo.makeExpectedFileListFrom(makeExpectedFileInfoList(dexArr, j)));
        this.mDexes = dexArr;
        this.mIsLoadable = AnonymousClass001.A1N(((j & STATE_MASK) > 0L ? 1 : ((j & STATE_MASK) == 0L ? 0 : -1)));
    }

    public static int A02(FileDescriptor fileDescriptor) throws ErrnoException {
        StructStat structStatFstat = Os.fstat(fileDescriptor);
        boolean z = AbstractC17090jc.A00;
        if (structStatFstat == null) {
            return -1;
        }
        return (int) structStatFstat.st_size;
    }

    public static boolean dexAppearsTruncated(File file, int i) {
        return file.length() <= ((long) i);
    }

    private int getTruncatedSize(DexStore dexStore) {
        return dexStore.readConfig().artTruncatedDexSize;
    }

    public static boolean isOatFileStillValid(File file, long j, long j2) {
        return true;
    }

    public static List makeExpectedFileInfoList(DexManifest.Dex[] dexArr, long j) {
        boolean zAnyOptimizationDone = anyOptimizationDone(j);
        List listMakeExpectedFileInfoList = OdexSchemeArtTurbo.makeExpectedFileInfoList(dexArr, null);
        listMakeExpectedFileInfoList.toString();
        if (zAnyOptimizationDone) {
            listMakeExpectedFileInfoList.add(new ExpectedFileInfo(OdexSchemeArtTurbo.OREO_ODEX_DIR));
        }
        listMakeExpectedFileInfoList.toString();
        return listMakeExpectedFileInfoList;
    }

    public static String[] makeExpectedFileList(DexManifest.Dex[] dexArr, long j) {
        return OdexSchemeArtTurbo.makeExpectedFileListFrom(makeExpectedFileInfoList(dexArr, j));
    }

    private boolean shouldTruncateDexesNow(File file, File file2, long j, int i) {
        if (needsTruncation(file2, i) && optimizationCompleted(j)) {
            return !getCannotTruncateDexesFlag(file);
        }
        return false;
    }
}
