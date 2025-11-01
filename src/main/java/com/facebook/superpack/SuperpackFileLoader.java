package com.facebook.superpack;

import android.text.TextUtils;
import android.util.Log;
import com.facebook.breakpad.BreakpadManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC19130nY;
import p000X.AnonymousClass001;
import p000X.C20050pB;
import p000X.InterfaceC23710vm;

/* loaded from: classes.dex */
public class SuperpackFileLoader implements InterfaceC23710vm {
    public static boolean sLoadedSuperpack;
    public final String mLocalLdLibraryPath;
    public final String mLocalLdLibraryPathNoZips;
    public final Method mNativeLoadRuntimeMethod;
    public final Runtime mRuntime = Runtime.getRuntime();
    public static final String[] COMPRESSION_EXTENSIONS = {".lz4", ".zst", ".xz", ".zstd", ".br", BuildConfig.NATIVE_LIB_COMPRESSION_TYPE};
    public static final Map sPendingMappings = Collections.synchronizedMap(AnonymousClass001.A0w());
    public static final Set HOLDOUT_LIBRARIES = AnonymousClass001.A0y(new String[]{"libliger.so"});
    public static final String[] SIGMUX_LIB = {"libdistractmerged.so", "libsigmux.so"};

    public static native boolean canLoadInMemoryNative();

    public static native MappingInfo[] loadBytesNative(String str, byte[] bArr);

    public static native MappingInfo[] loadFdNative(String str, int i, long j, long j2);

    public static native void loadFileNative(String str);

    public class MappingInfo {
        public final byte[] buildId;
        public final long fileOffset;
        public final long mappingSize;
        public final String name;
        public final long startAddress;

        public MappingInfo(String str, byte[] bArr, long j, long j2, long j3) {
            this.name = str;
            this.buildId = bArr;
            this.startAddress = j;
            this.mappingSize = j2;
            this.fileOffset = j3;
        }
    }

    @Override // p000X.InterfaceC23710vm
    public void load(String str, int i) throws IllegalAccessException, NoSuchAlgorithmException, IOException, IllegalArgumentException, InvocationTargetException {
        String strA0Z;
        String string;
        if (this.mNativeLoadRuntimeMethod == null) {
            if (!sLoadedSuperpack) {
                System.load(str);
                if (str.regionMatches(str.lastIndexOf(File.separatorChar) + 1, "libsuperpack-jni.so", 0, 19)) {
                    sLoadedSuperpack = true;
                    return;
                }
                return;
            }
            try {
                loadFileNative(str);
            } catch (UnsatisfiedLinkError e) {
                if (!str.endsWith(".so")) {
                    throw e;
                }
                System.load(str);
            }
            if (BreakpadManager.initialized) {
                Map map = sPendingMappings;
                if (map.isEmpty()) {
                    return;
                }
                ArrayList arrayListA0u = AnonymousClass001.A0u(map.size());
                synchronized (map) {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        arrayListA0u.add((MappingInfo) AnonymousClass001.A13(itA12).getValue());
                        itA12.remove();
                    }
                }
                Iterator it = arrayListA0u.iterator();
                while (it.hasNext()) {
                    MappingInfo mappingInfo = (MappingInfo) it.next();
                    String str2 = mappingInfo.name;
                    byte[] bArr = mappingInfo.buildId;
                    BreakpadManager.addMappingInfo(str2, bArr, bArr.length, mappingInfo.startAddress, mappingInfo.mappingSize, mappingInfo.fileOffset);
                }
                return;
            }
            return;
        }
        String str3 = (i & 4) == 4 ? this.mLocalLdLibraryPath : this.mLocalLdLibraryPathNoZips;
        try {
            try {
                synchronized (this.mRuntime) {
                    try {
                        String str4 = (String) this.mNativeLoadRuntimeMethod.invoke(this.mRuntime, str, C20050pB.class.getClassLoader(), str3);
                        if (str4 != null) {
                            throw new UnsatisfiedLinkError(str4);
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        strA0Z = null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
            e = e2;
        } catch (Throwable th3) {
            throw th3;
        }
        try {
            try {
                throw th;
            } catch (Throwable th4) {
                if (strA0Z == null) {
                    throw th4;
                }
                try {
                    File fileA0G = AnonymousClass001.A0G(str);
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    FileInputStream fileInputStream = new FileInputStream(fileA0G);
                    try {
                        byte[] bArr2 = new byte[4096];
                        while (true) {
                            int i2 = fileInputStream.read(bArr2);
                            if (i2 <= 0) {
                                break;
                            } else {
                                messageDigest.update(bArr2, 0, i2);
                            }
                        }
                        string = StringFormatUtil.formatStrLocaleSafe("%32x", new BigInteger(1, messageDigest.digest()));
                        fileInputStream.close();
                    } catch (Throwable th5) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th6) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                        }
                        throw th5;
                    }
                } catch (IOException | SecurityException | NoSuchAlgorithmException e3) {
                    string = e3.toString();
                }
                Log.e("SuperpackFileLoader", AbstractC10760Rg.A13("Error when loading library: ", strA0Z, ", library hash is ", string, ", LD_LIBRARY_PATH is ", str3));
                throw th4;
            }
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e4) {
            e = e4;
            strA0Z = AbstractC10760Rg.A0Z("Error: Cannot load ", str);
            throw new RuntimeException(strA0Z, e);
        }
    }

    public SuperpackFileLoader() throws NoSuchMethodException, SecurityException {
        String strJoin;
        Method methodA02 = AbstractC19130nY.A02();
        this.mNativeLoadRuntimeMethod = methodA02;
        String strA01 = methodA02 != null ? AbstractC19130nY.A01() : null;
        this.mLocalLdLibraryPath = strA01;
        if (strA01 == null) {
            strJoin = null;
        } else {
            String[] strArrSplit = strA01.split(":");
            ArrayList arrayListA0u = AnonymousClass001.A0u(strArrSplit.length);
            for (String str : strArrSplit) {
                if (!str.contains("!")) {
                    arrayListA0u.add(str);
                }
            }
            strJoin = TextUtils.join(":", arrayListA0u);
        }
        this.mLocalLdLibraryPathNoZips = strJoin;
    }
}
