package com.facebook.common.dextricks;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.dextricks.DexManifest;
import com.facebook.common.dextricks.OdexScheme;
import com.facebook.common.dextricks.ReentrantLockFile;
import com.facebook.endtoend.EndToEnd;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DelegateLastClassLoader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p000X.AbstractC10760Rg;
import p000X.AbstractC14440db;
import p000X.AbstractC17240jy;
import p000X.AbstractC23830wA;
import p000X.AnonymousClass001;
import p000X.C09280Jv;
import p000X.C0CT;
import p000X.C0RU;
import p000X.C0T6;
import p000X.C0w6;
import p000X.C0w9;
import p000X.C10340Pf;
import p000X.C14430da;

/* loaded from: classes.dex */
public final class DexStore {
    public static final String CONFIG_FILENAME = "config";
    public static final String CONFIG_TMP_FILENAME = "config.tmp";
    public static final long CS_DEX0OPT = 16;
    public static final long CS_STATE_MASK = 15;
    public static final byte CS_STATE_SHIFT = 4;
    public static final int DAYS_TO_MS_FACTOR = 86400000;
    public static final byte DEFAULT_MULTIDEX_COMPILATION_STRATEGY = 0;
    public static final byte DEFAULT_PGO_COMPILER_FILTER = 0;
    public static final String DEPS_FILENAME = "deps";
    public static final int DS_ASYNC = 4;
    public static final int DS_DO_NOT_OPTIMIZE = 1;
    public static final int DS_FORCE_SYNC = 8;
    public static final int DS_LOAD_SECONDARY = 16;
    public static final int DS_NO_RETRY = 2;
    public static final int DS_UNPACK_ONLY = 32;
    public static final int LA_LOAD_EXISTING = 0;
    public static final int LA_REGEN_ALL = 2;
    public static final int LA_REGEN_MISSING = 1;
    public static final String MDEX_LOCK_FILENAME = "mdex_lock";
    public static final String MDEX_STATUS_FILENAME = "mdex_status2";
    public static final long MDEX_STATUS_XOR = -374168170706063353L;
    public static final byte MULTIDEX_COMPILATION_STRATEGY_EVERY_COLDSTART_DEX = 2;
    public static final byte MULTIDEX_COMPILATION_STRATEGY_EVERY_DEX = 1;
    public static final byte MULTIDEX_COMPILATION_STRATEGY_FIRST_COLDSTART_DEX = 0;
    public static final String ODEX_LOCK_FILENAME = "odex_lock";
    public static final String OPTIMIZATION_HISTORY_LOG_FILENAME = "optimization_history_log";
    public static final String OPTIMIZATION_LOG_FILENAME = "optimization_log";
    public static final byte PGO_COMPILER_FILTER_EVERYTHING_PROFILE = 2;
    public static final byte PGO_COMPILER_FILTER_SPACE_PROFILE = 1;
    public static final byte PGO_COMPILER_FILTER_SPEED_PROFILE = 0;
    public static final byte PGO_COMPILER_FILTER_VERIFY_PROFILE = 3;
    public static final String REGEN_STAMP_FILENAME = "regen_stamp";
    public static final byte STATE_ART_TURBO = 7;
    public static final byte STATE_ART_XDEX = 8;
    public static final byte STATE_BAD_GEN = 5;
    public static final byte STATE_FALLBACK = 2;
    public static final byte STATE_INVALID = 0;
    public static final byte STATE_NOOP = 9;
    public static final byte STATE_REGEN_FORCED = 6;
    public static final byte STATE_RESERVED1 = 10;
    public static final byte STATE_TX_FAILED = 1;
    public static final String TMPDIR_LOCK_SUFFIX = ".tmpdir_lock";
    public static final String TMPDIR_SUFFIX = ".tmpdir";
    public static boolean logDexAddPageFaults;
    public static long majPageFaultsDelta;
    public static long pageInBytesDelta;
    public static DexStoreClock sDexStoreClock = new NormalDexStoreClock();
    public static DexStore sListHead;
    public static boolean sLoadedCompressedOreo;
    public final ArrayList auxiliaryDexes;

    /* renamed from: id */
    public String f3513id;
    public final File mApk;
    public DexIteratorFactory mDexIteratorFactory;
    public DexErrorRecoveryInfo mLastDeri;
    public ArrayList mLoadedDexFiles;
    public DexManifest mLoadedManifest;
    public final ReentrantLockFile mLockFile;
    public DexManifest mManifest;
    public ResProvider mResProvider;
    public final ArrayList primaryDexes;
    public final File root;
    public String mMegaZipPath = null;
    public boolean mUseBgDexOpt = false;
    public boolean mUseEagerDexOpt = false;
    public final List mParentStores = new ArrayList();
    public final List mChildStores = new ArrayList();
    public boolean mDisableVerifier = false;
    public boolean mIsArtMainStore = false;
    public final DexStore next = sListHead;

    /* renamed from: com.facebook.common.dextricks.DexStore$1 */
    public class RunnableC00941 implements Runnable {
        public final /* synthetic */ Context val$context;
        public final /* synthetic */ File val$megaZip;

        @NeverInline
        public RunnableC00941(Context context, File file) {
            context = context;
            file = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            DexErrorRecoveryInfoAsync.setMainDexStoreLoadInformation(OreoFileUtils.collectAsyncInfoWithSecondary(context, file));
        }
    }

    /* renamed from: com.facebook.common.dextricks.DexStore$2 */
    public class RunnableC00952 implements Runnable {
        public final /* synthetic */ Context val$context;

        public RunnableC00952(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            DexErrorRecoveryInfoAsync.setMainDexStoreLoadInformation(OreoFileUtils.collectBaseAsyncInfo(context));
        }
    }

    public final class Config {
        public static final byte ART_FILTER_BALANCED = 4;
        public static final byte ART_FILTER_DEFAULT = 0;
        public static final byte ART_FILTER_EVERYTHING = 6;
        public static final byte ART_FILTER_INTERPRET_ONLY = 2;
        public static final byte ART_FILTER_SPACE = 3;
        public static final byte ART_FILTER_SPEED = 5;
        public static final byte ART_FILTER_TIME = 7;
        public static final byte ART_FILTER_VERIFY_NONE = 1;
        public static final byte DALVIK_OPT_ALL = 3;
        public static final byte DALVIK_OPT_DEFAULT = 0;
        public static final byte DALVIK_OPT_FULL = 4;
        public static final byte DALVIK_OPT_NONE = 1;
        public static final byte DALVIK_OPT_VERIFIED = 2;
        public static final byte DALVIK_REGISTER_MAPS_DEFAULT = 0;
        public static final byte DALVIK_REGISTER_MAPS_NO = 1;
        public static final byte DALVIK_REGISTER_MAPS_YES = 2;
        public static final byte DALVIK_VERIFY_ALL = 3;
        public static final byte DALVIK_VERIFY_DEFAULT = 0;
        public static final byte DALVIK_VERIFY_NONE = 1;
        public static final byte DALVIK_VERIFY_REMOTE = 2;
        public static final int FLAGS_CONTROL_UNPACK = 31;
        public static final byte MODE_DEFAULT = 0;
        public static final byte MODE_FORCE_FALLBACK = 1;
        public static final byte MODE_FORCE_TURBO = 2;
        public static final byte MODE_FORCE_XDEX = 3;
        public static final byte SYNC_CONTROL_ASYNC = 1;
        public static final byte SYNC_CONTROL_DEFAULT = 0;
        public static final byte SYNC_CONTROL_SYNC = 2;
        public static final byte VERSION = 9;
        public final byte artFilter;
        public final int artHugeMethodMax;
        public final int artLargeMethodMax;
        public final int artSmallMethodMax;
        public final int artTinyMethodMax;
        public final int artTruncatedDexSize;
        public final byte dalvikOptimize;
        public final byte dalvikRegisterMaps;
        public final byte dalvikVerify;
        public final boolean enableArtVerifyNone;
        public final boolean enableDex2OatQuickening;
        public final boolean enableMixedMode;
        public final boolean enableMixedModeClassPath;
        public final boolean enableMixedModePgo;
        public final boolean enableQuickening;
        public final int henosisFlags;
        public final int legacyFlags;
        public final long minTimeBetweenPgoCompilationMs;
        public final byte mode;
        public final byte multidexCompilationStrategy;
        public final byte pgoCompilerFilter;
        public final byte sync;
        public final boolean tryPeriodicPgoCompilation;

        public final class Builder {
            public byte mArtFilter;
            public int mArtHugeMethodMax;
            public int mArtLargeMethodMax;
            public int mArtSmallMethodMax;
            public int mArtTinyMethodMax;
            public int mArtTruncatedDexSize;
            public byte mDalvikOptimize;
            public byte mDalvikRegisterMaps;
            public byte mDalvikVerify;
            public boolean mDoPeriodicPgoCompilation;
            public boolean mEnableArtVerifyNone;
            public boolean mEnableDex2OatQuickening;
            public boolean mEnableMixedMode;
            public boolean mEnableMixedModeClassPath;
            public boolean mEnableMixedModePgo;
            public boolean mEnableQuickening;
            public int mHenosisFlags;
            public int mLegacyFlags;
            public long mMinTimeBetweenPgoCompilationMs;
            public byte mMode;
            public byte mMultidexCompilationStrategy;
            public byte mPgoCompilerFilter;
            public byte mSync;

            public Config build() {
                return new Config(this.mMode, this.mSync, this.mDalvikVerify, this.mDalvikOptimize, this.mDalvikRegisterMaps, this.mArtFilter, this.mArtHugeMethodMax, this.mArtLargeMethodMax, this.mArtSmallMethodMax, this.mArtTinyMethodMax, this.mArtTruncatedDexSize, this.mEnableArtVerifyNone, this.mEnableDex2OatQuickening, this.mEnableQuickening, this.mEnableMixedMode, this.mEnableMixedModeClassPath, this.mEnableMixedModePgo, this.mPgoCompilerFilter, this.mDoPeriodicPgoCompilation, this.mMinTimeBetweenPgoCompilationMs, this.mMultidexCompilationStrategy, this.mLegacyFlags, this.mHenosisFlags);
            }

            public Builder(Config config) {
                this.mMode = (byte) 0;
                this.mSync = (byte) 0;
                this.mDalvikVerify = (byte) 0;
                this.mDalvikOptimize = (byte) 0;
                this.mDalvikRegisterMaps = (byte) 0;
                this.mArtFilter = (byte) 0;
                this.mArtHugeMethodMax = -1;
                this.mArtLargeMethodMax = -1;
                this.mArtSmallMethodMax = -1;
                this.mArtTinyMethodMax = -1;
                this.mArtTruncatedDexSize = -1;
                this.mEnableArtVerifyNone = false;
                this.mEnableDex2OatQuickening = false;
                this.mEnableQuickening = false;
                this.mEnableMixedMode = false;
                this.mEnableMixedModeClassPath = false;
                this.mEnableMixedModePgo = false;
                this.mPgoCompilerFilter = (byte) 0;
                this.mDoPeriodicPgoCompilation = false;
                this.mMinTimeBetweenPgoCompilationMs = 0L;
                this.mMultidexCompilationStrategy = (byte) 0;
                this.mLegacyFlags = 0;
                this.mHenosisFlags = 0;
                this.mMode = config.mode;
                this.mSync = config.sync;
                this.mDalvikVerify = config.dalvikVerify;
                this.mDalvikOptimize = config.dalvikOptimize;
                this.mDalvikRegisterMaps = config.dalvikRegisterMaps;
                this.mArtFilter = config.artFilter;
                this.mArtHugeMethodMax = config.artHugeMethodMax;
                this.mArtLargeMethodMax = config.artLargeMethodMax;
                this.mArtSmallMethodMax = config.artSmallMethodMax;
                this.mArtTinyMethodMax = config.artTinyMethodMax;
                this.mArtTruncatedDexSize = config.artTruncatedDexSize;
                this.mEnableArtVerifyNone = config.enableArtVerifyNone;
                this.mEnableDex2OatQuickening = config.enableDex2OatQuickening;
                this.mEnableQuickening = config.enableQuickening;
                this.mEnableMixedMode = config.enableMixedMode;
                this.mEnableMixedModeClassPath = config.enableMixedModeClassPath;
                this.mEnableMixedModePgo = config.enableMixedModePgo;
                this.mPgoCompilerFilter = config.pgoCompilerFilter;
                this.mDoPeriodicPgoCompilation = config.tryPeriodicPgoCompilation;
                this.mMinTimeBetweenPgoCompilationMs = config.minTimeBetweenPgoCompilationMs;
                this.mMultidexCompilationStrategy = config.multidexCompilationStrategy;
                this.mLegacyFlags = config.legacyFlags;
                this.mHenosisFlags = config.henosisFlags;
            }

            public Builder setMinTimeBetweenPgoCompilationDays(double d) {
                this.mMinTimeBetweenPgoCompilationMs = convertDaysToMs(d);
                return this;
            }

            private long convertDaysToMs(double d) {
                return Math.round(d * 8.64E7d);
            }

            public Builder setArtFilter(byte b) {
                this.mArtFilter = b;
                return this;
            }

            public Builder setArtHugeMethodMax(int i) {
                this.mArtHugeMethodMax = i;
                return this;
            }

            public Builder setArtLargeMethodMax(int i) {
                this.mArtLargeMethodMax = i;
                return this;
            }

            public Builder setArtSmallMethodMax(int i) {
                this.mArtSmallMethodMax = i;
                return this;
            }

            public Builder setArtTinyMethodMax(int i) {
                this.mArtTinyMethodMax = i;
                return this;
            }

            public Builder setArtTruncatedDexSize(int i) {
                this.mArtTruncatedDexSize = i;
                return this;
            }

            public Builder setDalvikOptimize(byte b) {
                this.mDalvikOptimize = b;
                return this;
            }

            public Builder setDalvikRegisterMaps(byte b) {
                this.mDalvikRegisterMaps = b;
                return this;
            }

            public Builder setDalvikVerify(byte b) {
                this.mDalvikVerify = b;
                return this;
            }

            public Builder setDoPeriodicPgoCompilation(boolean z) {
                this.mDoPeriodicPgoCompilation = z;
                return this;
            }

            public Builder setEnableArtVerifyNone(boolean z) {
                this.mEnableArtVerifyNone = z;
                return this;
            }

            public Builder setEnableDex2OatQuickening(boolean z) {
                this.mEnableDex2OatQuickening = z;
                return this;
            }

            public Builder setEnableMixedMode(boolean z) {
                this.mEnableMixedMode = z;
                return this;
            }

            public Builder setEnableMixedModeClassPath(boolean z) {
                this.mEnableMixedModeClassPath = z;
                return this;
            }

            public Builder setEnableMixedModePgo(boolean z) {
                this.mEnableMixedModePgo = z;
                return this;
            }

            public Builder setEnableQuickening(boolean z) {
                this.mEnableQuickening = z;
                return this;
            }

            public Builder setHenosisFlags(int i) {
                this.mHenosisFlags = i;
                return this;
            }

            public Builder setLegacyFlags(int i) {
                this.mLegacyFlags = i;
                return this;
            }

            public Builder setMinTimeBetweenPgoCompilationMs(long j) {
                this.mMinTimeBetweenPgoCompilationMs = j;
                return this;
            }

            public Builder setMode(byte b) {
                this.mMode = b;
                return this;
            }

            public Builder setMultidexCompilationStrategy(byte b) {
                this.mMultidexCompilationStrategy = b;
                return this;
            }

            public Builder setPgoCompilerFilter(byte b) {
                this.mPgoCompilerFilter = b;
                return this;
            }

            public Builder setSync(byte b) {
                this.mSync = b;
                return this;
            }

            public Builder() {
                this.mMode = (byte) 0;
                this.mSync = (byte) 0;
                this.mDalvikVerify = (byte) 0;
                this.mDalvikOptimize = (byte) 0;
                this.mDalvikRegisterMaps = (byte) 0;
                this.mArtFilter = (byte) 0;
                this.mArtHugeMethodMax = -1;
                this.mArtLargeMethodMax = -1;
                this.mArtSmallMethodMax = -1;
                this.mArtTinyMethodMax = -1;
                this.mArtTruncatedDexSize = -1;
                this.mEnableArtVerifyNone = false;
                this.mEnableDex2OatQuickening = false;
                this.mEnableQuickening = false;
                this.mEnableMixedMode = false;
                this.mEnableMixedModeClassPath = false;
                this.mEnableMixedModePgo = false;
                this.mPgoCompilerFilter = (byte) 0;
                this.mDoPeriodicPgoCompilation = false;
                this.mMinTimeBetweenPgoCompilationMs = 0L;
                this.mMultidexCompilationStrategy = (byte) 0;
                this.mLegacyFlags = 0;
                this.mHenosisFlags = 0;
            }
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj != null && getClass() == obj.getClass()) {
                    Config config = (Config) obj;
                    if (this.mode != config.mode || this.sync != config.sync || this.dalvikVerify != config.dalvikVerify || this.dalvikOptimize != config.dalvikOptimize || this.dalvikRegisterMaps != config.dalvikRegisterMaps || this.artFilter != config.artFilter || this.artHugeMethodMax != config.artHugeMethodMax || this.artLargeMethodMax != config.artLargeMethodMax || this.artSmallMethodMax != config.artSmallMethodMax || this.artTinyMethodMax != config.artTinyMethodMax || this.artTruncatedDexSize != config.artTruncatedDexSize || this.enableArtVerifyNone != config.enableArtVerifyNone || this.enableDex2OatQuickening != config.enableDex2OatQuickening || this.enableQuickening != config.enableQuickening || this.enableMixedMode != config.enableMixedMode || this.enableMixedModeClassPath != config.enableMixedModeClassPath || this.enableMixedModePgo != config.enableMixedModePgo || this.pgoCompilerFilter != config.pgoCompilerFilter || this.multidexCompilationStrategy != config.multidexCompilationStrategy || this.tryPeriodicPgoCompilation != config.tryPeriodicPgoCompilation || this.minTimeBetweenPgoCompilationMs != config.minTimeBetweenPgoCompilationMs || this.legacyFlags != config.legacyFlags || this.henosisFlags != config.henosisFlags) {
                    }
                }
                return false;
            }
            return true;
        }

        public static File getConfigFileName(File file) {
            return new File(file, DexStore.CONFIG_FILENAME);
        }

        public static Config read(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                if (randomAccessFile.readByte() != 9) {
                    throw AnonymousClass001.A0q("unexpected version");
                }
                Config config = new Config(randomAccessFile.readByte(), randomAccessFile.readByte(), randomAccessFile.readByte(), randomAccessFile.readByte(), randomAccessFile.readByte(), randomAccessFile.readByte(), randomAccessFile.readInt(), randomAccessFile.readInt(), randomAccessFile.readInt(), randomAccessFile.readInt(), randomAccessFile.readInt(), randomAccessFile.readBoolean(), randomAccessFile.readBoolean(), randomAccessFile.readBoolean(), randomAccessFile.readBoolean(), randomAccessFile.readBoolean(), randomAccessFile.readBoolean(), randomAccessFile.readByte(), randomAccessFile.readBoolean(), randomAccessFile.readLong(), randomAccessFile.readByte(), randomAccessFile.readInt(), randomAccessFile.readInt());
                randomAccessFile.close();
                return config;
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }

        public static Config readFromRoot(File file) {
            return read(new File(file, DexStore.CONFIG_FILENAME));
        }

        public boolean equalsForBootstrapPurposes(Config config) {
            return config != null && config.mode == this.mode && config.sync == this.sync && config.artFilter == this.artFilter && config.enableArtVerifyNone == this.enableArtVerifyNone && config.enableDex2OatQuickening == this.enableDex2OatQuickening && config.enableMixedMode == this.enableMixedMode && config.enableMixedModeClassPath == this.enableMixedModeClassPath && config.enableMixedModePgo == this.enableMixedModePgo && config.pgoCompilerFilter == this.pgoCompilerFilter && config.multidexCompilationStrategy == this.multidexCompilationStrategy && config.tryPeriodicPgoCompilation == this.tryPeriodicPgoCompilation && config.legacyFlags == this.legacyFlags && config.henosisFlags == this.henosisFlags;
        }

        public int hashCode() {
            return ((((((((((((((((((((((((((((((((((((((((((((10571 + this.mode) * 31) + this.sync) * 31) + this.dalvikVerify) * 31) + this.dalvikOptimize) * 31) + this.dalvikRegisterMaps) * 31) + this.artFilter) * 31) + this.artHugeMethodMax) * 31) + this.artLargeMethodMax) * 31) + this.artSmallMethodMax) * 31) + this.artTinyMethodMax) * 31) + this.artTruncatedDexSize) * 31) + (this.enableArtVerifyNone ? 1 : 0)) * 31) + (this.enableDex2OatQuickening ? 1 : 0)) * 31) + (this.enableQuickening ? 1 : 0)) * 31) + (this.enableMixedMode ? 1 : 0)) * 31) + (this.enableMixedModeClassPath ? 1 : 0)) * 31) + (this.enableMixedModePgo ? 1 : 0)) * 31) + this.pgoCompilerFilter) * 31) + this.multidexCompilationStrategy) * 31) + (this.tryPeriodicPgoCompilation ? 1 : 0)) * 31) + ((int) this.minTimeBetweenPgoCompilationMs)) * 31) + this.legacyFlags) * 31) + this.henosisFlags;
        }

        public boolean isDefault() {
            return equals(new Builder().build());
        }

        public void writeAndSync(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.writeByte(9);
                randomAccessFile.writeByte(this.mode);
                randomAccessFile.writeByte(this.sync);
                randomAccessFile.writeByte(this.dalvikVerify);
                randomAccessFile.writeByte(this.dalvikOptimize);
                randomAccessFile.writeByte(this.dalvikRegisterMaps);
                randomAccessFile.writeByte(this.artFilter);
                randomAccessFile.writeInt(this.artHugeMethodMax);
                randomAccessFile.writeInt(this.artLargeMethodMax);
                randomAccessFile.writeInt(this.artSmallMethodMax);
                randomAccessFile.writeInt(this.artTinyMethodMax);
                randomAccessFile.writeInt(this.artTruncatedDexSize);
                randomAccessFile.writeBoolean(this.enableArtVerifyNone);
                randomAccessFile.writeBoolean(this.enableDex2OatQuickening);
                randomAccessFile.writeBoolean(this.enableQuickening);
                randomAccessFile.writeBoolean(this.enableMixedMode);
                randomAccessFile.writeBoolean(this.enableMixedModeClassPath);
                randomAccessFile.writeBoolean(this.enableMixedModePgo);
                randomAccessFile.writeByte(this.pgoCompilerFilter);
                randomAccessFile.writeBoolean(this.tryPeriodicPgoCompilation);
                randomAccessFile.writeLong(this.minTimeBetweenPgoCompilationMs);
                randomAccessFile.writeByte(this.multidexCompilationStrategy);
                randomAccessFile.writeInt(this.legacyFlags);
                randomAccessFile.writeInt(this.henosisFlags);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }

        public byte[] readDepBlock() {
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeByte(this.mode);
                parcelObtain.writeByte(this.sync);
                parcelObtain.writeByte(this.dalvikVerify);
                parcelObtain.writeByte(this.dalvikOptimize);
                parcelObtain.writeByte(this.dalvikRegisterMaps);
                parcelObtain.writeByte(this.artFilter);
                parcelObtain.writeInt(this.artHugeMethodMax);
                parcelObtain.writeInt(this.artLargeMethodMax);
                parcelObtain.writeInt(this.artSmallMethodMax);
                parcelObtain.writeInt(this.artTinyMethodMax);
                parcelObtain.writeBooleanArray(new boolean[]{this.enableArtVerifyNone, this.enableDex2OatQuickening, this.enableQuickening, this.enableMixedMode, this.enableMixedModeClassPath, this.enableMixedModePgo});
                parcelObtain.writeByte(this.pgoCompilerFilter);
                parcelObtain.writeByte(this.tryPeriodicPgoCompilation ? (byte) 1 : (byte) 0);
                parcelObtain.writeLong(this.minTimeBetweenPgoCompilationMs);
                parcelObtain.writeByte(this.multidexCompilationStrategy);
                parcelObtain.writeInt(this.legacyFlags);
                parcelObtain.writeInt(this.henosisFlags);
                return parcelObtain.marshall();
            } finally {
                parcelObtain.recycle();
            }
        }

        public Config(byte b, byte b2, byte b3, byte b4, byte b5, byte b6, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, byte b7, boolean z7, long j, byte b8, int i6, int i7) {
            this.mode = b;
            this.sync = b2;
            this.dalvikVerify = b3;
            this.dalvikOptimize = b4;
            this.dalvikRegisterMaps = b5;
            this.artFilter = b6;
            this.artHugeMethodMax = i;
            this.artLargeMethodMax = i2;
            this.artSmallMethodMax = i3;
            this.artTinyMethodMax = i4;
            this.artTruncatedDexSize = i5;
            this.enableArtVerifyNone = z;
            this.enableDex2OatQuickening = z2;
            this.enableQuickening = z3;
            this.enableMixedMode = z4;
            this.enableMixedModeClassPath = z5;
            this.enableMixedModePgo = z6;
            this.pgoCompilerFilter = b7;
            this.tryPeriodicPgoCompilation = z7;
            this.minTimeBetweenPgoCompilationMs = j;
            this.multidexCompilationStrategy = b8;
            this.legacyFlags = i6;
            this.henosisFlags = i7;
        }

        public /* synthetic */ Config(byte b, byte b2, byte b3, byte b4, byte b5, byte b6, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, byte b7, boolean z7, long j, byte b8, int i6, int i7, RunnableC00941 runnableC00941) {
            this(b, b2, b3, b4, b5, b6, i, i2, i3, i4, i5, z, z2, z3, z4, z5, z6, b7, z7, j, b8, i6, i7);
        }
    }

    public interface DexStoreClock {
        long now();
    }

    public final class FinishRegenerationThread extends Thread {
        public final ReentrantLockFile.Lock mHeldLock;
        public final long mNewStatus;
        public final OdexScheme mOdexScheme;

        public FinishRegenerationThread(OdexScheme odexScheme, ReentrantLockFile.Lock lock, long j) {
            super(AbstractC10760Rg.A0Z("TxFlush-", DexStore.this.root.getName()));
            this.mHeldLock = lock;
            this.mNewStatus = j;
            this.mOdexScheme = odexScheme;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                try {
                    for (String str : this.mOdexScheme.expectedFiles) {
                        File fileA0F = AnonymousClass001.A0F(DexStore.this.root, str);
                        if (fileA0F.exists()) {
                            DalvikInternals.fsyncNamed(fileA0F.getCanonicalPath(), -1);
                        }
                    }
                    DexStore.this.writeStatusLocked(this.mNewStatus);
                } catch (IOException e) {
                    throw AnonymousClass001.A0U(e);
                }
            } finally {
                this.mHeldLock.close();
            }
        }
    }

    public class PreviewSdkHelper {
        public static boolean isPreviewSdk() {
            return Build.VERSION.PREVIEW_SDK_INT != 0;
        }
    }

    public final class TmpDir implements Closeable {
        public File directory;
        public ReentrantLockFile.Lock mTmpDirLock;

        public TmpDir(ReentrantLockFile.Lock lock, File file) {
            this.mTmpDirLock = lock;
            this.directory = file;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (this.mTmpDirLock != null) {
                ReentrantLockFile.Lock lockAcquire = DexStore.this.mLockFile.acquire(0);
                try {
                    ReentrantLockFile.Lock lock = this.mTmpDirLock;
                    File file = ReentrantLockFile.this.lockFileName;
                    lock.close();
                    this.mTmpDirLock = null;
                    C0096Fs.deleteRecursiveNoThrow(file);
                    C0096Fs.deleteRecursiveNoThrow(this.directory);
                    this.directory = null;
                    if (lockAcquire != null) {
                        lockAcquire.close();
                    }
                } catch (Throwable th) {
                    if (lockAcquire != null) {
                        try {
                            lockAcquire.close();
                            throw th;
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            throw th;
                        }
                    }
                    throw th;
                }
            }
        }
    }

    public static boolean checkAndClearGk(Context context, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            return C0w6.A04(context, str);
        } finally {
            C0w6.A02(context, str, false);
        }
    }

    private void deleteFiles(String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i] != null) {
                C0096Fs.deleteRecursive(new File(this.root, strArr[i]));
            }
        }
    }

    @NeverInline
    private int findInArray(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            if (str.equals(strArr[i])) {
                return i;
            }
        }
        return -1;
    }

    public static long getBaseApkIdentifier(File file) {
        return getApkIdentifier(file, false);
    }

    private synchronized DexStore[] getParents() {
        List list;
        DexManifest dexManifestLoadManifest = loadManifest();
        if (this.mParentStores.isEmpty() && !DexStoreUtils.MAIN_DEX_STORE_ID.equals(dexManifestLoadManifest.f3512id)) {
            for (String str : dexManifestLoadManifest.requires) {
                if (!DexStoreUtils.MAIN_DEX_STORE_ID.equals(str)) {
                    DexStore dexStoreDexStoreListHead = dexStoreListHead();
                    while (true) {
                        if (dexStoreDexStoreListHead == null) {
                            break;
                        }
                        String str2 = dexStoreDexStoreListHead.f3513id;
                        if (str2 != null && str2.equals(str)) {
                            this.mParentStores.add(dexStoreDexStoreListHead);
                            dexStoreDexStoreListHead.addChild(this);
                            break;
                        }
                        dexStoreDexStoreListHead = dexStoreDexStoreListHead.next;
                    }
                }
            }
        }
        list = this.mParentStores;
        return (DexStore[]) list.toArray(new DexStore[list.size()]);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0047 A[Catch: all -> 0x0094, TRY_ENTER, TryCatch #1 {all -> 0x0094, blocks: (B:51:0x0021, B:53:0x0027, B:55:0x002f, B:56:0x003b, B:60:0x0064, B:62:0x006a, B:63:0x006d, B:57:0x0047, B:59:0x0053, B:66:0x0080, B:67:0x0093), top: B:74:0x0021 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] readCurrentDepBlock() {
        File fileDetermineOdexCacheName;
        try {
            fileDetermineOdexCacheName = AbstractC17240jy.A00 ? null : determineOdexCacheName(this.mApk);
        } catch (Exception e) {
            fileDetermineOdexCacheName = null;
            Mlog.m62w(e, "error reading odex cache file %s", null);
        }
        Parcel parcelObtain = Parcel.obtain();
        if (fileDetermineOdexCacheName != null) {
            try {
                if (fileDetermineOdexCacheName.exists()) {
                    try {
                        for (DexStore dexStore : getParents()) {
                            parcelObtain.writeByteArray(dexStore.readCurrentDepBlock());
                        }
                        parcelObtain.writeByteArray(DalvikInternals.readOdexDepBlock(fileDetermineOdexCacheName.getPath()));
                    } catch (Exception unused) {
                    }
                } else {
                    long apkIdentifier = getApkIdentifier(this.mApk, true);
                    if (apkIdentifier == 0) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("unable to get identifier of ");
                        throw AnonymousClass001.A0H(AnonymousClass001.A0b(this.mApk, sbA0k));
                    }
                    parcelObtain.writeString(this.mApk.getName());
                    parcelObtain.writeLong(apkIdentifier);
                    parcelObtain.writeString(Build.FINGERPRINT);
                }
            } finally {
                parcelObtain.recycle();
            }
        }
        if (EndToEnd.A04()) {
            parcelObtain.writeByte((byte) 0);
        }
        parcelObtain.writeByteArray(readConfig().readDepBlock());
        return parcelObtain.marshall();
    }

    private void setDifference(String[] strArr, String[] strArr2) {
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if (str != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= strArr2.length) {
                        break;
                    }
                    String str2 = strArr2[i2];
                    if (str2 != null && str.equals(str2)) {
                        strArr[i] = null;
                        break;
                    }
                    i2++;
                }
            }
        }
    }

    private void writeTxFailedStatusLocked(long j) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        writeStatusLocked((j << 4) | 1);
    }

    public boolean atomicReplaceConfig(Config config) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z = false;
        if (config != null) {
            config.isDefault();
        }
        ReentrantLockFile.Lock lockAcquire = this.mLockFile.acquire(0);
        try {
            File fileA0F = AnonymousClass001.A0F(this.root, CONFIG_FILENAME);
            Config config2 = readConfig();
            boolean zEquals = config.equals(config2);
            boolean zEqualsForBootstrapPurposes = attemptedOptimizationSinceRegeneration() ? zEquals : config.equalsForBootstrapPurposes(config2);
            if (!zEqualsForBootstrapPurposes || zEquals) {
                z = zEqualsForBootstrapPurposes;
            } else {
                if (!checkDeps()) {
                    zEqualsForBootstrapPurposes = false;
                } else if (!attemptedOptimizationSinceRegeneration()) {
                }
                z = zEqualsForBootstrapPurposes;
            }
            if (config.isDefault()) {
                C0096Fs.deleteRecursive(fileA0F);
            } else {
                File fileA0F2 = AnonymousClass001.A0F(this.root, CONFIG_TMP_FILENAME);
                config.writeAndSync(fileA0F2);
                C0096Fs.renameOrThrow(fileA0F2, fileA0F);
            }
            if (!z) {
                DalvikInternals.fsyncNamed(this.root.getAbsolutePath(), -1);
                synchronized (this) {
                    getRegenFile().delete();
                    touchRegenStamp();
                }
            } else if (!zEquals) {
                saveDeps();
            }
            boolean z2 = !z;
            if (lockAcquire != null) {
                lockAcquire.close();
            }
            return z2;
        } catch (Throwable th) {
            if (lockAcquire != null) {
                try {
                    lockAcquire.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public synchronized boolean isLoaded() {
        return this.mLoadedManifest != null;
    }

    public synchronized DexErrorRecoveryInfo loadAll(int i, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, Context context) {
        DexErrorRecoveryInfo dexErrorRecoveryInfoLoadAllImpl;
        int i2;
        C0T6.A01(AbstractC10760Rg.A0k("DexStore.loadAll[", getIdForTracing(this.root), "]"), -1978926528);
        try {
            try {
                dexErrorRecoveryInfoLoadAllImpl = loadAllImpl(i, lightweightQuickPerformanceLogger, context);
                i2 = 1014126979;
            } catch (RecoverableDexException e) {
                try {
                    dexErrorRecoveryInfoLoadAllImpl = loadAllImpl(i | 2, lightweightQuickPerformanceLogger, context);
                    dexErrorRecoveryInfoLoadAllImpl.regenRetryCause = e;
                    i2 = -1618922394;
                } catch (RecoverableDexException e2) {
                    throw AnonymousClass001.A0J(e2);
                }
            }
            C0T6.A00(i2);
            dexErrorRecoveryInfoLoadAllImpl.loadAllTime = sDexStoreClock.now();
        } catch (Throwable th) {
            C0T6.A00(1430984941);
            throw th;
        }
        return dexErrorRecoveryInfoLoadAllImpl;
    }

    public long reportStatus() {
        long statusLocked = 0;
        try {
            ReentrantLockFile.Lock lockAcquire = this.mLockFile.acquire(0);
            try {
                statusLocked = readStatusLocked();
                if (lockAcquire != null) {
                    lockAcquire.close();
                    return statusLocked;
                }
            } finally {
            }
        } catch (Throwable unused) {
        }
        return statusLocked;
    }

    public class NormalDexStoreClock implements DexStoreClock {
        @Override // com.facebook.common.dextricks.DexStore.DexStoreClock
        public long now() {
            return System.currentTimeMillis();
        }

        public /* synthetic */ NormalDexStoreClock(RunnableC00941 runnableC00941) {
        }

        public NormalDexStoreClock() {
        }
    }

    private byte adjustDesiredStateForConfig(byte b, Config config) {
        Object[] objArr;
        String str;
        byte b2 = config.mode;
        if (b2 != 0) {
            if (b2 == 1) {
                return (byte) 2;
            }
            if (b2 != 2) {
                if (b2 != 3) {
                    objArr = new Object[]{Byte.valueOf(b2)};
                    str = "ignoring unknown configured dex mode %s";
                } else if (b != 2) {
                    if (b == 7 || b == 8) {
                        return (byte) 8;
                    }
                    if (b != 9) {
                        objArr = new Object[]{Byte.valueOf(b)};
                        str = "ignoring configured xdex mode: state not whitelisted: %s";
                    }
                }
                Mlog.m61w(str, objArr);
                return b;
            }
            if (b != 2) {
                if (b == 7 || b == 8) {
                    return (byte) 7;
                }
                if (b != 9) {
                    objArr = new Object[]{Byte.valueOf(b)};
                    str = "ignoring configured turbo mode: state not whitelisted: %s";
                    Mlog.m61w(str, objArr);
                    return b;
                }
            }
        }
        return b;
    }

    private void appendDexHashForMegaZip(Context context, StringBuilder sb, DexManifest dexManifest) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA");
            messageDigest.update(OdexSchemeOreo.getPrimaryDexIdentifierString(context).getBytes());
            int i = 0;
            while (true) {
                DexManifest.Dex[] dexArr = dexManifest.dexes;
                if (i >= dexArr.length) {
                    messageDigest.update(readCurrentDepBlock());
                    sb.append(DexStoreUtils.toHex(messageDigest.digest()));
                    return;
                } else {
                    messageDigest.update(dexArr[i].hash.getBytes());
                    i++;
                }
            }
        } catch (NoSuchAlgorithmException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    private void assertLockHeld() {
        boolean z = this.mLockFile.mLockOwner == Thread.currentThread();
        Object[] objArr = new Object[0];
        if (z) {
            return;
        }
        Mlog.assertThat(z, "lock req", objArr);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int checkDirty(OdexScheme odexScheme, String[] strArr, List list) {
        boolean z;
        String[] strArr2 = odexScheme.expectedFiles;
        int i = (odexScheme.flags & 2) != 0 ? 2 : 0;
        String[] strArr3 = (String[]) strArr.clone();
        setDifference(strArr3, strArr2);
        boolean z2 = false;
        for (int i2 = 0; i2 < strArr3.length; i2++) {
            String str = strArr3[i2];
            if (str != null && !DexStoreUtils.isIgnoreDirtyFileName(str)) {
                odexScheme.toString();
                list.add(new File(this.root, strArr3[i2]));
                z2 = true;
            }
        }
        if (z2 && (odexScheme.flags & 1) != 0) {
            i = 2;
        }
        if (!checkDeps()) {
            return 2;
        }
        if (i >= 1) {
            return i;
        }
        ExpectedFileInfo[] expectedFileInfoArr = odexScheme.expectedFileInfos;
        String[] strArr4 = (String[]) strArr2.clone();
        setDifference(strArr4, strArr);
        for (int i3 = 0; i3 < strArr4.length; i3++) {
            ExpectedFileInfo expectedFileInfo = expectedFileInfoArr[i3];
            if (expectedFileInfo != null) {
                z = expectedFileInfo.mIsOptional;
            }
            if (strArr4[i3] != null && !z) {
                i = 1;
            }
        }
        return i;
    }

    private byte determineDesiredState(byte b, DexManifest dexManifest, boolean z) {
        if (dexManifest.dexes.length == 0) {
            return (byte) 9;
        }
        if (b == 5 || (("Amazon".equals(Build.BRAND) && !AbstractC17240jy.A00) || !AbstractC17240jy.A00)) {
            return (byte) 2;
        }
        return (z || !dexManifest.canLoadCanaryClass()) ? (byte) 8 : (byte) 9;
    }

    public static File determineOdexCacheName(File file) {
        if (AbstractC17240jy.A00) {
            return null;
        }
        String path = file.getPath();
        if (path.endsWith(".apk")) {
            File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(AnonymousClass001.A0d(path, path.length() - 4), DexManifest.ODEX_EXT));
            if (fileA0G.exists()) {
                return fileA0G;
            }
        }
        return C0096Fs.dexOptGenerateCacheFileName(C0096Fs.findSystemDalvikCache(), file, "classes.dex");
    }

    public static synchronized DexStore dexStoreListHead() {
        return sListHead;
    }

    public static synchronized DexStore findOpened(String str) {
        for (DexStore dexStoreDexStoreListHead = dexStoreListHead(); dexStoreDexStoreListHead != null; dexStoreDexStoreListHead = dexStoreDexStoreListHead.next) {
            String str2 = dexStoreDexStoreListHead.f3513id;
            if (str2 == null) {
                if (str == null) {
                    return dexStoreDexStoreListHead;
                }
            } else {
                if (str2.equals(str)) {
                    return dexStoreDexStoreListHead;
                }
            }
        }
        return null;
    }

    public static Long getBaseApkDexFilesIdentifier(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipEntry entry = zipFile.getEntry("classes.dex");
            if (entry == null) {
                zipFile.close();
                return null;
            }
            Long lValueOf = Long.valueOf(entry.getCrc());
            zipFile.close();
            return lValueOf;
        } catch (Throwable th) {
            try {
                zipFile.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public static DexStoreClock getClock(Class cls) {
        DexStoreClock dexStoreClock = sDexStoreClock;
        if (dexStoreClock == null) {
            return null;
        }
        return dexStoreClock;
    }

    private String getMegaZipName(Context context, DexManifest dexManifest) throws NoSuchAlgorithmException {
        StringBuilder sbA0l = AnonymousClass001.A0l(46);
        sbA0l.append("z-");
        appendDexHashForMegaZip(context, sbA0l, dexManifest);
        return AnonymousClass001.A0e(".zip", sbA0l);
    }

    public static String getStatusDescription(long j) {
        String strA0V;
        int i = (int) (j & 15);
        if (i == 0) {
            strA0V = "STATE_INVALID";
        } else if (i == 1) {
            strA0V = "STATE_TX_FAILED";
        } else if (i != 2) {
            switch (i) {
                case 5:
                    strA0V = "STATE_BAD_GEN";
                    break;
                case 6:
                    strA0V = "STATE_REGEN_FORCED";
                    break;
                case 7:
                    strA0V = "STATE_ART_TURBO";
                    break;
                case 8:
                    strA0V = "STATE_ART_XDEX";
                    break;
                case 9:
                    strA0V = "STATE_NOOP";
                    break;
                default:
                    strA0V = AbstractC10760Rg.A0V("BAD STATE ", i);
                    break;
            }
        } else {
            strA0V = "STATE_FALLBACK";
        }
        return AnonymousClass001.A0n(strA0V).toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x004c A[PHI: r1
      0x004c: PHI (r1v4 boolean) = (r1v3 boolean), (r1v8 boolean) binds: [B:58:0x0033, B:65:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void installArtHacks(Context context, DexErrorRecoveryInfo dexErrorRecoveryInfo) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 <= 32) {
            context.getPackageName();
            i = 256;
        } else {
            i = 0;
        }
        boolean zCheckAndClearGk = checkAndClearGk(context, Experiments.DISABLE_DEX_VERIFIER);
        this.mDisableVerifier = zCheckAndClearGk;
        if (zCheckAndClearGk) {
            i |= 4;
        }
        boolean zCheckAndClearGk2 = checkAndClearGk(context, Experiments.DISABLE_DEX_COLLISION_CHECK);
        if (!MultiDexClassLoaderLight.isInstalled() && zCheckAndClearGk2) {
            i |= 32;
        }
        if (!sLoadedCompressedOreo) {
            boolean zCheckAndClearGk3 = checkAndClearGk(context, Experiments.DISABLE_DEX_ISUPTODATE_CHECK);
            if (i2 != 28) {
                if (zCheckAndClearGk3) {
                    i |= 64;
                }
                C0w9 c0w9 = new C0w9();
                c0w9.A00 = context;
                if (AbstractC23830wA.A00(c0w9, Experiments.DISABLE_MONITOR_VISITLOCKS, 0) == 1) {
                    i |= 128;
                }
            } else if (!(C09280Jv.class.getClassLoader() instanceof DelegateLastClassLoader)) {
                zCheckAndClearGk3 = zCheckAndClearGk3;
                if (!C09280Jv.A00.get()) {
                }
            }
        }
        int iInstallArtHacks = DalvikInternals.installArtHacks(i, i2);
        if (i2 <= 31) {
            if ((i & 4) != 0 && (iInstallArtHacks & 4) == 0) {
                C10340Pf.A00("dex_tricks::art_disable_verifier::failed_install", DalvikInternals.getLastInstallFailures(), null);
            }
            if ((i & 256) != 0 && (iInstallArtHacks & 256) == 0) {
                C10340Pf.A00("dex_tricks::pc_line_num::failed_install", DalvikInternals.getLastInstallFailures(), null);
            }
        }
        DalvikInternals.setEnabledThreadArtHacks(i);
        dexErrorRecoveryInfo.hacksDesired = i;
        dexErrorRecoveryInfo.hacksInstalled = iInstallArtHacks;
    }

    private String[] listAndPruneRootFiles(Context context) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        String[] strArrListRootFilesForPruningLocked = listRootFilesForPruningLocked(context, arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0096Fs.deleteRecursive((File) it.next());
        }
        return strArrListRootFilesForPruningLocked;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0163  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private DexErrorRecoveryInfo loadAllCompressedOreoImpl(DexErrorRecoveryInfo dexErrorRecoveryInfo, DexManifest dexManifest, int i, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, Context context) throws IOException, RecoverableDexException {
        ?? r5;
        RuntimeException runtimeExceptionA0T;
        C0CT.A01(32L, "DexStore.loadAllOreo", 646280348);
        int i2 = i & (-2);
        try {
            File fileA0F = AnonymousClass001.A0F(this.root, getMegaZipName(context, dexManifest));
            this.mMegaZipPath = fileA0F.getPath();
            OdexSchemeOreo odexSchemeOreo = new OdexSchemeOreo(dexManifest.dexes, fileA0F, context, lightweightQuickPerformanceLogger);
            int i3 = Build.VERSION.SDK_INT;
            this.mUseBgDexOpt = i3 > 29 || (i3 == 29 && (PreviewSdkHelper.isPreviewSdk() || context.getApplicationInfo().targetSdkVersion >= 29));
            this.mUseEagerDexOpt = i3 == 29 || i3 == 30 || (PreviewSdkHelper.isPreviewSdk() && i3 >= 31);
            if (odexSchemeOreo.needsUnpack()) {
                String[] list = this.root.list();
                if (list == null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("unable to list directory ");
                    throw AnonymousClass001.A0H(AnonymousClass001.A0b(this.root, sbA0k));
                }
                for (String str : list) {
                    if (str.endsWith(DexManifest.DEX_EXT) || str.endsWith(".zlock") || str.endsWith(".prof") || ((str.endsWith(".zip") && (str.startsWith("z-") || str.startsWith("p-"))) || str.equals(OdexSchemeArtTurbo.OREO_ODEX_DIR) || str.equals("foreign-dex") || REGEN_STAMP_FILENAME.equals(str))) {
                        C0096Fs.deleteRecursiveNoThrow(AnonymousClass001.A0F(this.root, str));
                    }
                }
                runCompiler(dexManifest, odexSchemeOreo, 0, lightweightQuickPerformanceLogger, context);
                if (this.mUseEagerDexOpt && DexStoreUtils.MAIN_DEX_STORE_ID.equals(this.f3513id)) {
                    odexSchemeOreo.addEmptyDex(context);
                }
                odexSchemeOreo.finalizeZip();
                touchRegenStamp();
                r5 = 1;
            } else {
                r5 = 0;
            }
            installArtHacks(context, dexErrorRecoveryInfo);
            try {
                odexSchemeOreo.initializeClassLoader();
                if (r5 != 0) {
                    dexManifest.verifyCanaryClasses();
                }
                setUsingAppImageForMainDexStore(context, fileA0F);
                IOException[] iOExceptionArr = odexSchemeOreo.mSuppressedExceptions;
                if (iOExceptionArr != null) {
                    runtimeExceptionA0T = AnonymousClass001.A0T("ClassLoader suppressed exceptions");
                    boolean z = false;
                    for (IOException iOException : iOExceptionArr) {
                        String message = iOException.getMessage();
                        if (message.indexOf("No original dex files found for dex location") == -1 || message.indexOf("/split_") == -1) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(runtimeExceptionA0T, iOException);
                            z = true;
                        }
                    }
                    if (!z) {
                        runtimeExceptionA0T = null;
                    }
                }
                if (!dexManifest.canLoadCanaryClass()) {
                    if (runtimeExceptionA0T == null) {
                        runtimeExceptionA0T = AnonymousClass001.A0T("Failed to load canary class after classloader init");
                    }
                    C10340Pf.A00(r5 != 0 ? "OdexSchemeOreo reunpack after unpack" : "OdexSchemeOreo reunpack", "Failed to load canary class, reunpacking", runtimeExceptionA0T);
                    odexSchemeOreo.requestDexUnpack();
                    this.mLoadedManifest = null;
                    throw new RecoverableDexException(runtimeExceptionA0T);
                }
                if (runtimeExceptionA0T != null) {
                    C10340Pf.A00("OdexSchemeOreo suppressed", "OdexSchemeOreo found suppressed exceptions when initializing classloader", runtimeExceptionA0T);
                }
                this.mLoadedManifest = dexManifest;
                odexSchemeOreo.registerCodeAndProfile(this.mUseBgDexOpt, r5);
                setCompressedOreoDexErrorRecoveryInfo(dexErrorRecoveryInfo, odexSchemeOreo, r5);
                this.mLastDeri = dexErrorRecoveryInfo;
                C0CT.A00(32L, 167347100);
                return dexErrorRecoveryInfo;
            } catch (Throwable th) {
                boolean zA1N = AnonymousClass001.A1N(i2 & 2);
                Mlog.m56e(th, "Failed to teach app classloader about secondary dex files (%s); fatal: %b, regenerated: %b", this.root, Boolean.valueOf(zA1N), Boolean.valueOf((boolean) r5));
                if (zA1N) {
                    throw new FatalDexError(th);
                }
                odexSchemeOreo.requestDexUnpack();
                throw new RecoverableDexException(th);
            }
        } catch (Throwable th2) {
            C0CT.A00(32L, -96810712);
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:240:0x0222, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:192:0x00d8 A[Catch: all -> 0x02de, TryCatch #9 {all -> 0x02de, blocks: (B:179:0x0071, B:181:0x007f, B:186:0x00b0, B:190:0x00c6, B:192:0x00d8, B:212:0x0165, B:216:0x01a5, B:220:0x01b5, B:228:0x01cf, B:226:0x01c0, B:227:0x01c5, B:229:0x01dc, B:231:0x01e0, B:232:0x01e4, B:233:0x01e9, B:235:0x0200, B:240:0x0222, B:239:0x020f, B:283:0x02dd, B:241:0x0223, B:245:0x022b, B:248:0x023c, B:252:0x0262, B:255:0x0269, B:266:0x0299, B:268:0x02a1, B:269:0x02a3, B:271:0x02a9, B:272:0x02ab, B:265:0x0292, B:282:0x02d1, B:250:0x0255, B:213:0x016c, B:196:0x00ec, B:199:0x00f3, B:201:0x00fa, B:202:0x010d, B:204:0x0133, B:206:0x013e, B:280:0x02cc, B:209:0x0147, B:211:0x0159, B:189:0x00bd, B:183:0x0091, B:176:0x0054, B:178:0x005a, B:249:0x024e, B:256:0x0276, B:258:0x0283, B:263:0x0290, B:262:0x028d, B:257:0x027c, B:260:0x0288, B:205:0x0137, B:278:0x02c7), top: B:305:0x0054, inners: #0, #1, #2, #3, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0267 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x02a1 A[Catch: all -> 0x02de, TryCatch #9 {all -> 0x02de, blocks: (B:179:0x0071, B:181:0x007f, B:186:0x00b0, B:190:0x00c6, B:192:0x00d8, B:212:0x0165, B:216:0x01a5, B:220:0x01b5, B:228:0x01cf, B:226:0x01c0, B:227:0x01c5, B:229:0x01dc, B:231:0x01e0, B:232:0x01e4, B:233:0x01e9, B:235:0x0200, B:240:0x0222, B:239:0x020f, B:283:0x02dd, B:241:0x0223, B:245:0x022b, B:248:0x023c, B:252:0x0262, B:255:0x0269, B:266:0x0299, B:268:0x02a1, B:269:0x02a3, B:271:0x02a9, B:272:0x02ab, B:265:0x0292, B:282:0x02d1, B:250:0x0255, B:213:0x016c, B:196:0x00ec, B:199:0x00f3, B:201:0x00fa, B:202:0x010d, B:204:0x0133, B:206:0x013e, B:280:0x02cc, B:209:0x0147, B:211:0x0159, B:189:0x00bd, B:183:0x0091, B:176:0x0054, B:178:0x005a, B:249:0x024e, B:256:0x0276, B:258:0x0283, B:263:0x0290, B:262:0x028d, B:257:0x027c, B:260:0x0288, B:205:0x0137, B:278:0x02c7), top: B:305:0x0054, inners: #0, #1, #2, #3, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x02a9 A[Catch: all -> 0x02de, TryCatch #9 {all -> 0x02de, blocks: (B:179:0x0071, B:181:0x007f, B:186:0x00b0, B:190:0x00c6, B:192:0x00d8, B:212:0x0165, B:216:0x01a5, B:220:0x01b5, B:228:0x01cf, B:226:0x01c0, B:227:0x01c5, B:229:0x01dc, B:231:0x01e0, B:232:0x01e4, B:233:0x01e9, B:235:0x0200, B:240:0x0222, B:239:0x020f, B:283:0x02dd, B:241:0x0223, B:245:0x022b, B:248:0x023c, B:252:0x0262, B:255:0x0269, B:266:0x0299, B:268:0x02a1, B:269:0x02a3, B:271:0x02a9, B:272:0x02ab, B:265:0x0292, B:282:0x02d1, B:250:0x0255, B:213:0x016c, B:196:0x00ec, B:199:0x00f3, B:201:0x00fa, B:202:0x010d, B:204:0x0133, B:206:0x013e, B:280:0x02cc, B:209:0x0147, B:211:0x0159, B:189:0x00bd, B:183:0x0091, B:176:0x0054, B:178:0x005a, B:249:0x024e, B:256:0x0276, B:258:0x0283, B:263:0x0290, B:262:0x028d, B:257:0x027c, B:260:0x0288, B:205:0x0137, B:278:0x02c7), top: B:305:0x0054, inners: #0, #1, #2, #3, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x02c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private DexErrorRecoveryInfo loadAllImpl(int i, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, Context context) {
        int iLoadInformationalStatus;
        OdexScheme odexSchemeSchemeForState;
        int i2;
        boolean z;
        Config config;
        File file;
        int i3 = i;
        DexErrorRecoveryInfo dexErrorRecoveryInfo = new DexErrorRecoveryInfo();
        if (isLoaded()) {
            DexErrorRecoveryInfo dexErrorRecoveryInfo2 = this.mLastDeri;
            if (dexErrorRecoveryInfo2 != null) {
                return dexErrorRecoveryInfo2;
            }
            Mlog.m61w("dex store %s has already been loaded, but did not save recovery info", this.root);
            this.mLastDeri = dexErrorRecoveryInfo;
        } else {
            DexManifest dexManifestLoadManifest = loadManifest();
            for (DexStore dexStore : getParents()) {
                if (!dexStore.isLoaded()) {
                    dexStore.loadAll(i3, lightweightQuickPerformanceLogger, context);
                }
            }
            ReentrantLockFile.Lock lockAcquire = this.mLockFile.acquire(0);
            boolean z2 = false;
            if ((i & 32) != 0) {
                z2 = true;
            } else {
                try {
                    if (shouldLoadCompressedOreoImpl(context, dexManifestLoadManifest)) {
                        Mlog.m61w("Loading %s with compressed oreo startup logic", this.root);
                        loadAllCompressedOreoImpl(dexErrorRecoveryInfo, dexManifestLoadManifest, i3, lightweightQuickPerformanceLogger, context);
                    }
                    if (lockAcquire != null) {
                        lockAcquire.close();
                        return dexErrorRecoveryInfo;
                    }
                } catch (Throwable th) {
                    if (lockAcquire != null) {
                        lockAcquire.close();
                    }
                    throw th;
                }
            }
            long statusLocked = readStatusLocked();
            byte b = (byte) (statusLocked & 15);
            if (b >= 10) {
                Mlog.m61w("found invalid state %s: nuking dex store %s", Byte.valueOf(b), this.root);
            } else {
                if (b == 1) {
                    long j = statusLocked >> 4;
                    Mlog.m61w("found abandoned transaction (prev stateno %s status %x) on dex store %s: nuking store", Long.valueOf(j & 15), Long.valueOf(j), this.root);
                    iLoadInformationalStatus = 16;
                }
                odexSchemeSchemeForState = schemeForState(context, dexManifestLoadManifest, statusLocked);
                String[] strArrListAndPruneRootFiles = listAndPruneRootFiles(context);
                int iCheckDirty = checkDirty(odexSchemeSchemeForState, strArrListAndPruneRootFiles);
                if (odexSchemeSchemeForState instanceof OdexSchemeUncompressedExo) {
                    if (iCheckDirty == 0) {
                        i2 = i3;
                        z = false;
                    } else {
                        if (iCheckDirty == 1 && (odexSchemeSchemeForState.flags & 1) != 0) {
                            iCheckDirty = 2;
                        }
                        int length = dexManifestLoadManifest.dexes.length;
                        if (length > 58) {
                            Mlog.m61w("too many dexes, forcing turbo mode: have %s but maximum per dex store is %s", Integer.valueOf(length), 58);
                            i3 = i | 1;
                        }
                        writeTxFailedStatusLocked(statusLocked);
                        File regenFile = getRegenFile();
                        C0096Fs.deleteRecursive(regenFile);
                        new FileOutputStream(regenFile).close();
                        File file2 = new File(this.root, ODEX_LOCK_FILENAME);
                        if (file2.exists()) {
                            ReentrantLockFile reentrantLockFileOpen = ReentrantLockFile.open(file2);
                            try {
                                reentrantLockFileOpen.acquire(0).close();
                                reentrantLockFileOpen.close();
                            } catch (Throwable th2) {
                                try {
                                    reentrantLockFileOpen.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                    throw th2;
                                }
                            }
                        }
                        i2 = i3;
                        z = true;
                        if (iCheckDirty == 1) {
                            try {
                                runCompiler(dexManifestLoadManifest, odexSchemeSchemeForState, 1, lightweightQuickPerformanceLogger, context);
                                iCheckDirty = 0;
                            } catch (Exception e) {
                                Mlog.m62w(e, "incremental regeneration error in dex store %s: regenerating", this.root);
                                iCheckDirty = 2;
                            }
                        }
                    }
                    try {
                        config = Config.readFromRoot(this.root);
                    } catch (FileNotFoundException unused) {
                        config = new Config((byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, -1, -1, -1, -1, -1, false, false, false, false, false, false, (byte) 0, false, 0L, (byte) 0, 0, 0);
                    }
                    if (iCheckDirty != 0) {
                        saveDeps();
                        byte bDetermineDesiredState = determineDesiredState(b, dexManifestLoadManifest, z2);
                        if ((i3 & 1) != 0 && bDetermineDesiredState == 8) {
                            bDetermineDesiredState = 7;
                        }
                        byte b2 = config.sync;
                        if (b2 != 0) {
                            if (b2 == 1) {
                                Mlog.m61w("forcing async optimization mode from config file: dangerous!", new Object[0]);
                                i2 = i3 | 4;
                            } else if (b2 != 2) {
                                Mlog.m61w("config file has unknown sync control mode %s: ignoring", Byte.valueOf(b2));
                            } else {
                                i2 = (i3 & (-5)) | 8;
                            }
                        }
                        if (config.mode != 0) {
                            bDetermineDesiredState = adjustDesiredStateForConfig(bDetermineDesiredState, config);
                        }
                        while (true) {
                            odexSchemeSchemeForState = schemeForState(context, dexManifestLoadManifest, bDetermineDesiredState);
                            try {
                                deleteFiles(strArrListAndPruneRootFiles);
                                new File(this.root, OPTIMIZATION_LOG_FILENAME).delete();
                                if ((odexSchemeSchemeForState.flags & 16) != 0) {
                                    break;
                                }
                                runCompiler(dexManifestLoadManifest, odexSchemeSchemeForState, 0, lightweightQuickPerformanceLogger, context);
                                break;
                            } catch (Exception e2) {
                                if (bDetermineDesiredState == 2) {
                                    throw e2;
                                }
                                Mlog.m62w(e2, "dex store %s: failed turbodex: using fallback", this.root);
                                dexErrorRecoveryInfo.fallbackCause = e2;
                                strArrListAndPruneRootFiles = listAndPruneRootFiles(context);
                                bDetermineDesiredState = 2;
                            }
                        }
                    }
                    boolean z3 = false;
                    if ((i2 & 4) != 0) {
                        z3 = true;
                        if (!z2) {
                            loadDexFiles(dexErrorRecoveryInfo, z, odexSchemeSchemeForState, dexManifestLoadManifest, context, i2);
                        }
                    }
                    if (!z) {
                        file = null;
                        setUsingAppImageForMainDexStore(context, file);
                        if (!z3 && !z2) {
                            loadDexFiles(dexErrorRecoveryInfo, z, odexSchemeSchemeForState, dexManifestLoadManifest, context, i2);
                        }
                        try {
                            TmpDir tmpDirMakeTemporaryDirectory = makeTemporaryDirectory("dexopt");
                            try {
                                iLoadInformationalStatus |= odexSchemeSchemeForState.loadInformationalStatus(this.root, statusLocked);
                                tmpDirMakeTemporaryDirectory.close();
                            } finally {
                            }
                        } catch (Throwable th4) {
                            Mlog.m56e(th4, "Failure while checking oat file provenance.", new Object[0]);
                        }
                        dexErrorRecoveryInfo.odexSchemeName = odexSchemeSchemeForState.getSchemeName();
                        if (z) {
                            iLoadInformationalStatus |= 1;
                        }
                        if ((odexSchemeSchemeForState.flags & 8) != 0) {
                            iLoadInformationalStatus |= 8;
                        }
                        dexErrorRecoveryInfo.loadResult = iLoadInformationalStatus;
                        OreoFileUtils oreoFileUtils = OreoFileUtils.$redex_init_class;
                        dexErrorRecoveryInfo.dex2oatCmdLine = OreoFileUtils.getBaseOdexKeyValue(context, "dex2oat-cmdline");
                        dexErrorRecoveryInfo.storageKind = DexStoreUtils.getBaseApkStorageKind(context);
                        this.mLastDeri = dexErrorRecoveryInfo;
                    } else if (z3) {
                        FinishRegenerationThread finishRegenerationThread = new FinishRegenerationThread(odexSchemeSchemeForState, lockAcquire, statusLocked);
                        this.mLockFile.donateLock(finishRegenerationThread);
                        try {
                            finishRegenerationThread.start();
                            file = null;
                            lockAcquire = null;
                            setUsingAppImageForMainDexStore(context, file);
                            if (!z3) {
                                loadDexFiles(dexErrorRecoveryInfo, z, odexSchemeSchemeForState, dexManifestLoadManifest, context, i2);
                            }
                            TmpDir tmpDirMakeTemporaryDirectory2 = makeTemporaryDirectory("dexopt");
                            iLoadInformationalStatus |= odexSchemeSchemeForState.loadInformationalStatus(this.root, statusLocked);
                            tmpDirMakeTemporaryDirectory2.close();
                            dexErrorRecoveryInfo.odexSchemeName = odexSchemeSchemeForState.getSchemeName();
                            if (z) {
                            }
                            if ((odexSchemeSchemeForState.flags & 8) != 0) {
                            }
                            dexErrorRecoveryInfo.loadResult = iLoadInformationalStatus;
                            OreoFileUtils oreoFileUtils2 = OreoFileUtils.$redex_init_class;
                            dexErrorRecoveryInfo.dex2oatCmdLine = OreoFileUtils.getBaseOdexKeyValue(context, "dex2oat-cmdline");
                            dexErrorRecoveryInfo.storageKind = DexStoreUtils.getBaseApkStorageKind(context);
                            this.mLastDeri = dexErrorRecoveryInfo;
                        } catch (Throwable th5) {
                            Mlog.m61w("failed to start syncer thread", new Object[0]);
                            this.mLockFile.stealLock();
                            throw th5;
                        }
                    } else {
                        C0096Fs.fsyncRecursive(this.root, Prio.unchanged());
                        writeStatusLocked(statusLocked);
                        file = null;
                        setUsingAppImageForMainDexStore(context, file);
                        if (!z3) {
                        }
                        TmpDir tmpDirMakeTemporaryDirectory22 = makeTemporaryDirectory("dexopt");
                        iLoadInformationalStatus |= odexSchemeSchemeForState.loadInformationalStatus(this.root, statusLocked);
                        tmpDirMakeTemporaryDirectory22.close();
                        dexErrorRecoveryInfo.odexSchemeName = odexSchemeSchemeForState.getSchemeName();
                        if (z) {
                        }
                        if ((odexSchemeSchemeForState.flags & 8) != 0) {
                        }
                        dexErrorRecoveryInfo.loadResult = iLoadInformationalStatus;
                        OreoFileUtils oreoFileUtils22 = OreoFileUtils.$redex_init_class;
                        dexErrorRecoveryInfo.dex2oatCmdLine = OreoFileUtils.getBaseOdexKeyValue(context, "dex2oat-cmdline");
                        dexErrorRecoveryInfo.storageKind = DexStoreUtils.getBaseApkStorageKind(context);
                        this.mLastDeri = dexErrorRecoveryInfo;
                    }
                } else {
                    loadDexFiles(dexErrorRecoveryInfo, false, odexSchemeSchemeForState, dexManifestLoadManifest, context, i3);
                }
                if (lockAcquire != null) {
                }
            }
            iLoadInformationalStatus = 0;
            if (b == 5) {
                Mlog.m61w("crashed last time while loading generated files; trying fallback", new Object[0]);
                iLoadInformationalStatus = 64;
            } else if (b == 6) {
                Mlog.m61w("force dex regeneration requested", new Object[0]);
                iLoadInformationalStatus = 32;
            }
            odexSchemeSchemeForState = schemeForState(context, dexManifestLoadManifest, statusLocked);
            String[] strArrListAndPruneRootFiles2 = listAndPruneRootFiles(context);
            int iCheckDirty2 = checkDirty(odexSchemeSchemeForState, strArrListAndPruneRootFiles2);
            if (odexSchemeSchemeForState instanceof OdexSchemeUncompressedExo) {
            }
            if (lockAcquire != null) {
            }
        }
        return dexErrorRecoveryInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00d0 A[Catch: all -> 0x00f2, TryCatch #0 {all -> 0x00f2, blocks: (B:74:0x004b, B:76:0x0060, B:78:0x0066, B:79:0x0081, B:89:0x00d0, B:90:0x00d3, B:80:0x0085, B:82:0x008f, B:84:0x0095, B:85:0x00b7, B:87:0x00c3), top: B:118:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void loadDexFiles(DexErrorRecoveryInfo dexErrorRecoveryInfo, boolean z, OdexScheme odexScheme, DexManifest dexManifest, Context context, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z2;
        String str;
        Object[] objArr;
        int i2 = dexManifest.locators ? 2 : 0;
        if ((i & 16) != 0) {
            i2 |= 4;
        }
        installArtHacks(context, dexErrorRecoveryInfo);
        boolean zCheckAndClearGk = checkAndClearGk(context, Experiments.ENABLE_IO_LOGGING_ACROSS_ADD_DEXES);
        logDexAddPageFaults = zCheckAndClearGk;
        if (zCheckAndClearGk) {
            C14430da c14430daA00 = AbstractC14440db.A00();
            majPageFaultsDelta = c14430daA00.A03;
            pageInBytesDelta = c14430daA00.A02;
        }
        ClassLoaderConfiguration classLoaderConfiguration = new ClassLoaderConfiguration(i2, DalvikConstants.FB_REDEX_COLD_START_SET_DEX_COUNT, this.mDisableVerifier);
        int size = classLoaderConfiguration.mDexFiles.size();
        odexScheme.configureClassLoader(this.root, classLoaderConfiguration);
        this.mLoadedDexFiles = new ArrayList(classLoaderConfiguration.mDexFiles);
        C0T6.A01("MDCL.install", 1224522321);
        try {
            ClassLoaderConfigurationHelper.mergeConfiguration(classLoaderConfiguration);
            ClassLoaderConfigurationHelper.sImpl.getConfig().disableVerifier = this.mDisableVerifier;
            boolean z3 = C09280Jv.A00.get();
            if (z3 && !isCustomClassLoaderInstalled()) {
                Class<?> cls = getClass();
                classLoaderConfiguration.addDexFileToClassLoaderPath((BaseDexClassLoader) cls.getClassLoader());
                str = "DexStore loads dex files into %s, using vanilla class loader=%b";
                objArr = new Object[]{cls.getClassLoader(), Boolean.valueOf(z3)};
            } else {
                if (!(C09280Jv.class.getClassLoader() instanceof DelegateLastClassLoader) || ReflectionClassLoader.install() == null) {
                    ClassLoader classLoaderInstall = MultiDexClassLoader.install(context, this.primaryDexes, this.auxiliaryDexes);
                    if (classLoaderInstall instanceof MultiDexClassLoader) {
                        ((MultiDexClassLoader) classLoaderInstall).configure(ClassLoaderConfigurationHelper.sImpl.getConfig());
                    }
                    if (z) {
                        dexManifest.verifyCanaryClasses();
                    }
                    this.mLoadedManifest = dexManifest;
                    C0T6.A00(368336853);
                    if (logDexAddPageFaults) {
                        return;
                    }
                    C14430da c14430daA002 = AbstractC14440db.A00();
                    majPageFaultsDelta = c14430daA002.A03 - majPageFaultsDelta;
                    pageInBytesDelta = c14430daA002.A02 - pageInBytesDelta;
                    return;
                }
                Class<?> cls2 = getClass();
                classLoaderConfiguration.addDexFileToClassLoaderPath((BaseDexClassLoader) cls2.getClassLoader());
                str = "DexStore loads dex files into %s, using delegate last class loader=%b";
                objArr = new Object[]{cls2.getClassLoader(), Boolean.valueOf(C09280Jv.class.getClassLoader() instanceof DelegateLastClassLoader)};
            }
            Mlog.m61w(str, objArr);
            if (z) {
            }
            this.mLoadedManifest = dexManifest;
            C0T6.A00(368336853);
            if (logDexAddPageFaults) {
            }
        } catch (Throwable th) {
            if ((i & 2) == 0) {
                try {
                    z2 = ClassLoaderConfigurationHelper.sImpl.getConfig().mDexFiles.size() != size;
                } catch (Throwable th2) {
                    C0T6.A00(729215959);
                    throw th2;
                }
            }
            Mlog.m56e(th, "%s error in store %s scheme %s regen %s", z2 ? "fatal" : "recoverable", this.root, odexScheme, Boolean.valueOf(z));
            writeStatusLocked(z ? 5L : 0L);
            if (z2) {
                throw new FatalDexError(th);
            }
            Mlog.m61w("retrying dex store load after reset", new Object[0]);
        }
    }

    public static long nowTimestamp() {
        return sDexStoreClock.now();
    }

    private byte[] readSavedDepBlock() throws IOException {
        File file = new File(this.root, DEPS_FILENAME);
        if (!file.exists()) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile.length();
                if (length <= 16777216) {
                    byte[] bArr = new byte[(int) length];
                    if (randomAccessFile.read(bArr) >= length) {
                        return bArr;
                    }
                }
                return null;
            } finally {
                C0096Fs.safeClose(randomAccessFile);
            }
        } catch (FileNotFoundException e) {
            Mlog.m62w(e, "unable to open deps file %s", file);
            return null;
        }
    }

    private OdexScheme schemeForState(Context context, DexManifest dexManifest, long j) {
        if (dexManifest.isExoPackage ? dexManifest.isUncompressedExo() : false) {
            Mlog.m61w("Uncompressed exo package detected, using OdexSchemeUncompressedExo scheme", new Object[0]);
            return new OdexSchemeUncompressedExo(dexManifest, this.mResProvider);
        }
        if (dexManifest.isArtMainStore) {
            Mlog.m61w("This is the main store for art builds, using noop scheme", new Object[0]);
        } else {
            DexManifest.Dex[] dexArr = dexManifest.dexes;
            byte b = (byte) (15 & j);
            if (b == 2) {
                return new OdexSchemeBoring(dexArr);
            }
            if (b == 7) {
                return new OdexSchemeArtTurbo(dexArr);
            }
            if (b == 8) {
                return new OdexSchemeArtXdex(dexArr, j);
            }
            if (b != 9) {
                return new OdexSchemeInvalid(j);
            }
        }
        return new OdexSchemeNoop();
    }

    private void setCompressedOreoDexErrorRecoveryInfo(DexErrorRecoveryInfo dexErrorRecoveryInfo, OdexSchemeOreo odexSchemeOreo, int i) {
        File file = odexSchemeOreo.mZipFile;
        int iMarkLoadResult = odexSchemeOreo.markLoadResult(i, this.mUseEagerDexOpt);
        dexErrorRecoveryInfo.loadResult = iMarkLoadResult;
        dexErrorRecoveryInfo.odexSize = OreoFileUtils.getOdex(file).length();
        dexErrorRecoveryInfo.odexLastModified = OreoFileUtils.getOdex(file).lastModified();
        dexErrorRecoveryInfo.odexSchemeName = "OdexSchemeOreo";
        dexErrorRecoveryInfo.dexoptDuringColdStart = (iMarkLoadResult & 1) != 0;
        dexErrorRecoveryInfo.dex2oatCmdLine = OreoFileUtils.getMegazipOdexKeyValue(file, "dex2oat-cmdline");
        dexErrorRecoveryInfo.vdexSize = OreoFileUtils.getVdex(file).length();
        dexErrorRecoveryInfo.vdexLastModified = OreoFileUtils.getVdex(file).lastModified();
    }

    private void setUsingAppImageForMainDexStore(Context context, File file) {
        String str = this.f3513id;
        if (str == null || !DexStoreUtils.MAIN_DEX_STORE_ID.equals(str)) {
            return;
        }
        new Thread(file != null ? new Runnable() { // from class: com.facebook.common.dextricks.DexStore.1
            public final /* synthetic */ Context val$context;
            public final /* synthetic */ File val$megaZip;

            @NeverInline
            public RunnableC00941(Context context2, File file2) {
                context = context2;
                file = file2;
            }

            @Override // java.lang.Runnable
            public void run() {
                DexErrorRecoveryInfoAsync.setMainDexStoreLoadInformation(OreoFileUtils.collectAsyncInfoWithSecondary(context, file));
            }
        } : new Runnable() { // from class: com.facebook.common.dextricks.DexStore.2
            public final /* synthetic */ Context val$context;

            public RunnableC00952(Context context2) {
                context = context2;
            }

            @Override // java.lang.Runnable
            public void run() {
                DexErrorRecoveryInfoAsync.setMainDexStoreLoadInformation(OreoFileUtils.collectBaseAsyncInfo(context));
            }
        }).start();
    }

    private boolean shouldLoadCompressedOreoImpl(Context context, DexManifest dexManifest) {
        if (sLoadedCompressedOreo) {
            return true;
        }
        context.getApplicationInfo();
        return false;
    }

    @NeverInline
    public void addChild(DexStore dexStore) {
        if (this.mChildStores.contains(dexStore)) {
            return;
        }
        this.mChildStores.add(dexStore);
    }

    public boolean attemptedOptimizationSinceRegeneration() {
        return AnonymousClass001.A1R(this.root, OPTIMIZATION_LOG_FILENAME);
    }

    public void forceRegenerateOnNextLoad() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ReentrantLockFile.Lock lockAcquire = this.mLockFile.acquire(0);
        try {
            writeStatusLocked(6L);
            if (lockAcquire != null) {
                lockAcquire.close();
            }
        } catch (Throwable th) {
            if (lockAcquire != null) {
                try {
                    lockAcquire.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public long getApkLastModified() {
        return this.mApk.lastModified();
    }

    public Map getDiagnostics(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jReportStatus = reportStatus();
        Config config = readConfig();
        schemeForState(context, loadManifest(), jReportStatus);
        linkedHashMap.put("loadNotOptimized", Boolean.toString(true));
        linkedHashMap.put("scheme", getStatusDescription(jReportStatus));
        linkedHashMap.put("status", Long.toHexString(jReportStatus));
        linkedHashMap.put("config.enablePgoCompile", Boolean.toString(config.tryPeriodicPgoCompilation));
        if (config.tryPeriodicPgoCompilation) {
            linkedHashMap.put("config.minPgoDuration", Long.toString(config.minTimeBetweenPgoCompilationMs));
            linkedHashMap.put("config.timeleft", "<no info>");
        }
        return linkedHashMap;
    }

    public List getLoadedDexFiles() {
        return this.mLoadedDexFiles;
    }

    public DexManifest getLoadedManifest() {
        return this.mLoadedManifest;
    }

    public String getMegaZipPath() {
        return this.mMegaZipPath;
    }

    public File getRegenFile() {
        return new File(this.root, REGEN_STAMP_FILENAME);
    }

    public ResProvider getResProvider() {
        return this.mResProvider;
    }

    public boolean hasChildren() {
        return this.mChildStores.isEmpty();
    }

    public boolean isArtMainStore() {
        return this.mIsArtMainStore;
    }

    public DexManifest loadManifest() {
        C0T6.A01("DexStore.loadManifest", -1473556854);
        if (this.mManifest == null) {
            synchronized (this) {
                if (this.mManifest == null) {
                    DexManifest dexManifest = this.mIsArtMainStore ? new DexManifest(this.mResProvider.isExoResProvider()) : DexManifest.loadManifestFrom(this.mResProvider, DexStoreUtils.SECONDARY_DEX_MANIFEST, true);
                    this.f3513id = dexManifest.f3512id;
                    this.mManifest = dexManifest;
                }
            }
        }
        C0T6.A00(-235082202);
        return this.mManifest;
    }

    public TmpDir makeTemporaryDirectory(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        File fileCreateTempFile;
        File file;
        ReentrantLockFile reentrantLockFileOpen;
        ReentrantLockFile.Lock lockAcquire = this.mLockFile.acquire(0);
        try {
            fileCreateTempFile = File.createTempFile(str, TMPDIR_LOCK_SUFFIX, this.root);
        } catch (Throwable th) {
            th = th;
            fileCreateTempFile = null;
            file = null;
        }
        try {
            file = new File(this.root, AbstractC10760Rg.A0Z(C0096Fs.stripLastExtension(fileCreateTempFile.getName()), TMPDIR_SUFFIX));
            C0096Fs.mkdirOrThrow(file);
            try {
                reentrantLockFileOpen = ReentrantLockFile.open(fileCreateTempFile);
            } catch (Throwable th2) {
                th = th2;
                reentrantLockFileOpen = null;
            }
        } catch (Throwable th3) {
            th = th3;
            file = null;
            reentrantLockFileOpen = null;
            try {
                C0096Fs.safeClose((Closeable) null);
                C0096Fs.safeClose(reentrantLockFileOpen);
                C0096Fs.deleteRecursiveNoThrow(fileCreateTempFile);
                C0096Fs.deleteRecursiveNoThrow(file);
                throw th;
            } catch (Throwable th4) {
                if (lockAcquire != null) {
                    try {
                        lockAcquire.close();
                        throw th4;
                    } catch (Throwable th5) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th4, th5);
                        throw th4;
                    }
                }
                throw th4;
            }
        }
        try {
            ReentrantLockFile.Lock lockTryAcquire = reentrantLockFileOpen.tryAcquire(1);
            if (lockTryAcquire == null) {
                throw AnonymousClass001.A0T("should have been able to acquire tmpdir lock");
            }
            TmpDir tmpDir = new TmpDir(lockTryAcquire, file);
            if (lockAcquire != null) {
                lockAcquire.close();
            }
            return tmpDir;
        } catch (Throwable th6) {
            th = th6;
            C0096Fs.safeClose((Closeable) null);
            C0096Fs.safeClose(reentrantLockFileOpen);
            C0096Fs.deleteRecursiveNoThrow(fileCreateTempFile);
            C0096Fs.deleteRecursiveNoThrow(file);
            throw th;
        }
    }

    public void markArtMainStore(Context context) {
        if (C0w6.A04(context, Experiments.SKIP_MANIFEST_RELEASE) || C0w6.A04(context, Experiments.SKIP_MANIFEST)) {
            Mlog.m61w("Marking ArtMainStore true!", new Object[0]);
            this.mIsArtMainStore = true;
        }
    }

    public Config readConfig() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Config configBuild;
        ReentrantLockFile.Lock lockAcquire = this.mLockFile.acquire(0);
        try {
            File file = new File(this.root, CONFIG_FILENAME);
            try {
                try {
                    try {
                        configBuild = Config.read(file);
                    } catch (UnsupportedOperationException unused) {
                        C0096Fs.deleteRecursive(file);
                        configBuild = new Config.Builder().build();
                    }
                } catch (Exception e) {
                    Mlog.m62w(e, "error reading dex store config file %s: deleting and proceeding", new Object[0]);
                    C0096Fs.deleteRecursive(file);
                    configBuild = new Config.Builder().build();
                }
            } catch (FileNotFoundException unused2) {
                configBuild = new Config.Builder().build();
            }
            if (lockAcquire != null) {
                lockAcquire.close();
            }
            return configBuild;
        } catch (Throwable th) {
            if (lockAcquire != null) {
                try {
                    lockAcquire.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public void setResProvider(ResProvider resProvider) {
        this.mResProvider = resProvider;
        this.mDexIteratorFactory = new DexIteratorFactory(resProvider);
    }

    public boolean useBgDexOpt() {
        return this.mUseBgDexOpt;
    }

    public boolean useEagerDexOpt() {
        return this.mUseEagerDexOpt;
    }

    public DexStore(File file, File file2, ResProvider resProvider, ArrayList arrayList, ArrayList arrayList2) throws IOException {
        this.mApk = file2;
        this.root = file;
        C0096Fs.mkdirOrThrow(file);
        this.mLockFile = ReentrantLockFile.open(new File(file, MDEX_LOCK_FILENAME));
        this.mResProvider = resProvider;
        this.mDexIteratorFactory = new DexIteratorFactory(resProvider);
        this.primaryDexes = arrayList;
        this.auxiliaryDexes = arrayList2;
    }

    private boolean checkDeps() throws IOException {
        byte[] currentDepBlock = readCurrentDepBlock();
        byte[] savedDepBlock = readSavedDepBlock();
        return savedDepBlock != null && Arrays.equals(currentDepBlock, savedDepBlock);
    }

    public static long getApkIdentifier(File file, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iA01 = BuildConstants.A01();
        if (iA01 > 1) {
            Mlog.m61w("Build id used for apk identification", new Object[0]);
            return iA01;
        }
        try {
            Long baseApkDexFilesIdentifier = getBaseApkDexFilesIdentifier(file);
            if (baseApkDexFilesIdentifier != null) {
                Mlog.m61w("CRC used for apk identification", new Object[0]);
                return baseApkDexFilesIdentifier.longValue();
            }
            if (z) {
                long jLastModified = file.lastModified();
                if (jLastModified > 0) {
                    return jLastModified;
                }
            }
            throw AbstractC10760Rg.A06("No usable identifier for apk ", file.getPath());
        } catch (IOException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static String getIdForTracing(File file) {
        int iIndexOf;
        String path = file.getPath();
        int length = path.length();
        if (length <= 64) {
            return path;
        }
        if (path.startsWith("/data/data/")) {
            iIndexOf = path.indexOf(47, 11) + 1;
            if (length <= iIndexOf + 64) {
                return path.substring(iIndexOf);
            }
        } else {
            iIndexOf = 0;
        }
        return path.substring(iIndexOf, iIndexOf + 64);
    }

    @NeverInline
    private boolean isCustomClassLoaderInstalled() {
        return ReflectionClassLoader.isInstalled() || MultiDexClassLoader.sInstalledClassLoader != null;
    }

    private String[] listRootFilesForPruningLocked(Context context, List list) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int length;
        String str;
        assertLockHeld();
        String[] list2 = this.root.list();
        if (list2 == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("unable to list directory ");
            throw AnonymousClass001.A0H(AnonymousClass001.A0b(this.root, sbA0k));
        }
        int i = 0;
        while (true) {
            length = list2.length;
            if (i >= length) {
                break;
            }
            String str2 = list2[i];
            if (str2.equals(MDEX_LOCK_FILENAME) || str2.equals(MDEX_STATUS_FILENAME) || str2.equals(ODEX_LOCK_FILENAME) || str2.equals(DEPS_FILENAME) || str2.equals(REGEN_STAMP_FILENAME) || str2.equals(OPTIMIZATION_LOG_FILENAME) || str2.equals(OPTIMIZATION_HISTORY_LOG_FILENAME) || str2.equals(CONFIG_FILENAME)) {
                list2[i] = null;
            }
            if (str2.equals(CONFIG_TMP_FILENAME)) {
                list.add(AnonymousClass001.A0F(this.root, str2));
                list2[i] = null;
            }
            i++;
        }
        for (int i2 = 0; i2 < length; i2++) {
            String str3 = list2[i2];
            if (str3 != null) {
                if (str3.endsWith(TMPDIR_LOCK_SUFFIX)) {
                    list2[i2] = null;
                    int iFindInArray = findInArray(list2, AbstractC10760Rg.A0Z(C0096Fs.stripLastExtension(str3), TMPDIR_SUFFIX));
                    if (iFindInArray >= 0) {
                        str = list2[iFindInArray];
                        list2[iFindInArray] = null;
                    } else {
                        str = null;
                    }
                } else if (str3.endsWith(TMPDIR_SUFFIX)) {
                    list2[i2] = null;
                    int iFindInArray2 = findInArray(list2, AbstractC10760Rg.A0Z(C0096Fs.stripLastExtension(str3), TMPDIR_LOCK_SUFFIX));
                    if (iFindInArray2 >= 0) {
                        String str4 = list2[iFindInArray2];
                        list2[iFindInArray2] = null;
                        str = str3;
                        str3 = str4;
                    } else {
                        str = str3;
                        str3 = null;
                    }
                } else {
                    str3 = null;
                    str = null;
                }
                if (str3 != null && str != null) {
                    File fileA0F = AnonymousClass001.A0F(this.root, str3);
                    ReentrantLockFile reentrantLockFileOpen = ReentrantLockFile.open(fileA0F);
                    try {
                        ReentrantLockFile.Lock lockTryAcquire = reentrantLockFileOpen.tryAcquire(0);
                        if (lockTryAcquire != null) {
                            try {
                                list.add(fileA0F);
                                list.add(AnonymousClass001.A0F(this.root, str));
                                lockTryAcquire.close();
                            } finally {
                            }
                        }
                        reentrantLockFileOpen.close();
                    } catch (Throwable th) {
                        try {
                            reentrantLockFileOpen.close();
                            throw th;
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            throw th;
                        }
                    }
                } else if (str3 != null) {
                    list.add(AnonymousClass001.A0F(this.root, str3));
                } else if (str != null) {
                    list.add(AnonymousClass001.A0F(this.root, str));
                }
            }
        }
        return list2;
    }

    public static DexStore open(File file, File file2, ResProvider resProvider) {
        return open(file, file2, resProvider, AnonymousClass001.A0t(), AnonymousClass001.A0t());
    }

    private long readStatusLocked() throws IOException {
        assertLockHeld();
        File file = new File(this.root, MDEX_STATUS_FILENAME);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[16];
                if (fileInputStream.read(bArr, 0, 16) >= 16) {
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    long j = byteBufferWrap.getLong();
                    long j2 = byteBufferWrap.getLong();
                    Long lValueOf = Long.valueOf(j);
                    Long lValueOf2 = Long.valueOf(j2);
                    long j3 = j ^ MDEX_STATUS_XOR;
                    if (j3 == j2) {
                        return j;
                    }
                    Mlog.m55e("check mismatch: status:%x expected-check:%x actual-check:%x", lValueOf, Long.valueOf(j3), lValueOf2);
                }
                C0096Fs.deleteRecursiveNoThrow(file);
                return 0L;
            } finally {
                C0096Fs.safeClose(fileInputStream);
            }
        } catch (FileNotFoundException unused) {
            return 0L;
        }
    }

    private void runCompiler(DexManifest dexManifest, OdexScheme odexScheme, int i, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        OdexScheme.Compiler compilerMakeCompiler = odexScheme.makeCompiler(this, i);
        try {
            InputDexIterator inputDexIteratorOpenDexIterator = this.mDexIteratorFactory.openDexIterator(this.f3513id, dexManifest, lightweightQuickPerformanceLogger, context);
            while (inputDexIteratorOpenDexIterator.hasNext()) {
                try {
                    InputDex next = inputDexIteratorOpenDexIterator.next();
                    try {
                        compilerMakeCompiler.compile(next);
                        next.close();
                    } finally {
                    }
                } finally {
                }
            }
            compilerMakeCompiler.performFinishActions();
            inputDexIteratorOpenDexIterator.close();
            compilerMakeCompiler.close();
        } catch (Throwable th) {
            if (compilerMakeCompiler != null) {
                try {
                    compilerMakeCompiler.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    private void saveDeps() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        byte[] currentDepBlock = readCurrentDepBlock();
        RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.root, DEPS_FILENAME), "rw");
        try {
            randomAccessFile.write(currentDepBlock);
            randomAccessFile.setLength(randomAccessFile.getFilePointer());
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    private void touchRegenStamp() throws IOException {
        File regenFile = getRegenFile();
        regenFile.createNewFile();
        if (!regenFile.setLastModified(sDexStoreClock.now())) {
            throw AnonymousClass001.A0H(AnonymousClass001.A0Z(regenFile, "could not set modtime of ", AnonymousClass001.A0k()));
        }
    }

    public String[] getParentNames() {
        return loadManifest().requires;
    }

    public void writeStatusLocked(long j) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        assertLockHeld();
        if (((byte) (15 & j)) != 1) {
            DalvikInternals.fsyncNamed(this.root.getAbsolutePath(), -1);
        }
        File file = new File(this.root, MDEX_STATUS_FILENAME);
        long j2 = MDEX_STATUS_XOR ^ j;
        byte[] bArr = new byte[16];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putLong(j);
        byteBufferWrap.putLong(j2);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr, 0, 16);
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public final class RecoverableDexException extends Exception {
        public RecoverableDexException(Throwable th) {
            super(th);
        }
    }

    public static void setClock(DexStoreClock dexStoreClock) {
        sDexStoreClock = dexStoreClock;
    }

    public static void setIsSynchronizedDexConfig(boolean z) {
        ClassLoaderConfigurationHelper.setIsSynchronized(z);
    }

    private int checkDirty(OdexScheme odexScheme, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        int iCheckDirty = checkDirty(odexScheme, strArr, arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0096Fs.deleteRecursive((File) it.next());
        }
        return iCheckDirty;
    }

    public static synchronized DexStore findOpened(File file) {
        File absoluteFile = file.getAbsoluteFile();
        for (DexStore dexStoreDexStoreListHead = dexStoreListHead(); dexStoreDexStoreListHead != null; dexStoreDexStoreListHead = dexStoreDexStoreListHead.next) {
            if (dexStoreDexStoreListHead.root.equals(absoluteFile)) {
                return dexStoreDexStoreListHead;
            }
        }
        return null;
    }

    private OdexScheme schemeForState(Context context, DexManifest dexManifest, long j, int i) {
        return schemeForState(context, dexManifest, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x002f, code lost:
    
        r4 = new com.facebook.common.dextricks.DexStore(r5, r6, r7, r8, r9);
        com.facebook.common.dextricks.DexStore.sListHead = r4;
        r0 = -125056790;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized DexStore open(File file, File file2, ResProvider resProvider, ArrayList arrayList, ArrayList arrayList2) {
        DexStore dexStoreDexStoreListHead;
        int i;
        C0T6.A01(AbstractC10760Rg.A0k("DexStore.open[", getIdForTracing(file), "]"), 1483972656);
        try {
            File absoluteFile = file.getAbsoluteFile();
            dexStoreDexStoreListHead = dexStoreListHead();
            while (true) {
                if (dexStoreDexStoreListHead == null) {
                    break;
                }
                if (!dexStoreDexStoreListHead.root.equals(absoluteFile)) {
                    dexStoreDexStoreListHead = dexStoreDexStoreListHead.next;
                } else {
                    i = -974165148;
                    break;
                }
            }
            C0T6.A00(i);
        } catch (Throwable th) {
            C0T6.A00(-320691276);
            throw th;
        }
        return dexStoreDexStoreListHead;
    }
}
