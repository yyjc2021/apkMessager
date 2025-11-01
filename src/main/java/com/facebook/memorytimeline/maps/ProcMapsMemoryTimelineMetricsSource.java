package com.facebook.memorytimeline.maps;

import com.facebook.common.dextricks.DexManifest;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p000X.AbstractC10450Ps;
import p000X.AbstractC19000nL;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.C20050pB;
import p000X.EnumC10440Pr;
import p000X.InterfaceC24060wq;
import p000X.L8S;
import p000X.MFA;

/* loaded from: classes9.dex */
public class ProcMapsMemoryTimelineMetricsSource implements InterfaceC24060wq {
    public static final ProcMapsMemoryTimelineMetricsSource $redex_init_class = null;
    public final MFA[] mMapEntryCategories;
    public final boolean mUseNativeParser;

    static {
        C20050pB.loadLibrary("mapsreader");
    }

    public ProcMapsMemoryTimelineMetricsSource(boolean z, boolean z2) {
        this.mMapEntryCategories = z ? new MFA[]{MFA.A07} : MFA.values();
        this.mUseNativeParser = z2;
    }

    public static native void nativeParseMaps(String[] strArr, long[] jArr);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0172  */
    @Override // p000X.InterfaceC24060wq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Collection getDataPoints() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i;
        int iIndexOf;
        boolean zEquals;
        String str;
        boolean zContains;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        boolean z = this.mUseNativeParser;
        int i2 = 0;
        MFA[] mfaArr = this.mMapEntryCategories;
        if (z) {
            int length = mfaArr.length;
            String[] strArr = new String[length];
            for (int i3 = 0; i3 < length; i3++) {
                strArr[i3] = mfaArr[i3].name();
            }
            long[] jArr = new long[length];
            nativeParseMaps(strArr, jArr);
            while (i2 < jArr.length) {
                AbstractC76803hP.A0W(this.mMapEntryCategories[i2].mMetric, arrayListA0t, jArr[i2] / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
                i2++;
            }
        } else {
            int length2 = mfaArr.length;
            long[] jArr2 = new long[length2];
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
                try {
                    for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                        int iIndexOf2 = line.indexOf(45);
                        if (iIndexOf2 != -1 && (iIndexOf = line.indexOf(32, (i = iIndexOf2 + 1))) != -1) {
                            int i4 = 0;
                            long j = Long.parseLong(line.substring(i, iIndexOf), 16) - Long.parseLong(line.substring(0, iIndexOf2), 16);
                            if (j > 0) {
                                int iLastIndexOf = line.lastIndexOf("   ");
                                String strTrim = iLastIndexOf >= 0 ? line.substring(iLastIndexOf + 3).trim() : "";
                                if (strTrim.endsWith(" (deleted)")) {
                                    strTrim = strTrim.substring(0, strTrim.length() - 10);
                                }
                                while (true) {
                                    if (i4 < length2) {
                                        switch (((L8S) mfaArr[i4]).f2656$t) {
                                            case 0:
                                                zEquals = strTrim.equals("/dev/kgsl-3d0");
                                                break;
                                            case 1:
                                                str = "/dev/ashmem";
                                                zEquals = strTrim.startsWith(str);
                                                break;
                                            case 2:
                                                zEquals = true;
                                                break;
                                            case 3:
                                                if (!strTrim.startsWith("/dmabuf")) {
                                                    zContains = strTrim.contains("anon_inode:dmabuf");
                                                    if (zContains) {
                                                        zEquals = false;
                                                        break;
                                                    }
                                                }
                                                zEquals = true;
                                                break;
                                            case 4:
                                                if (!strTrim.equals("[anon:libc_malloc]") && !strTrim.equals("[heap]")) {
                                                    zContains = strTrim.startsWith("/dev/ashmem/libc malloc");
                                                    if (zContains) {
                                                    }
                                                }
                                                zEquals = true;
                                                break;
                                            case 5:
                                                str = "/dev/ashmem/gralloc";
                                                zEquals = strTrim.startsWith(str);
                                                break;
                                            case 6:
                                                if (strTrim.startsWith("/")) {
                                                    zContains = strTrim.endsWith(".so");
                                                    if (zContains) {
                                                    }
                                                }
                                                zEquals = false;
                                                break;
                                            case 7:
                                                if (strTrim.startsWith("/")) {
                                                    if (!strTrim.endsWith(".apk") && !strTrim.endsWith(".jar")) {
                                                        zContains = strTrim.endsWith(".zip");
                                                        if (zContains) {
                                                        }
                                                    }
                                                    zEquals = true;
                                                    break;
                                                }
                                                zEquals = false;
                                                break;
                                            case 8:
                                                if (strTrim.startsWith("/")) {
                                                    if (!strTrim.endsWith(".art") && !strTrim.endsWith(".oat") && !strTrim.endsWith(DexManifest.ODEX_EXT) && !strTrim.endsWith(".vdex")) {
                                                        zContains = strTrim.endsWith(DexManifest.DEX_EXT);
                                                        if (zContains) {
                                                        }
                                                    }
                                                    zEquals = true;
                                                    break;
                                                }
                                                zEquals = false;
                                                break;
                                            case 9:
                                                if (!strTrim.startsWith("/dev/ashmem/dalvik")) {
                                                    zContains = strTrim.startsWith("[anon:dalvik");
                                                    if (zContains) {
                                                    }
                                                }
                                                zEquals = true;
                                                break;
                                            case 10:
                                                if (!strTrim.startsWith("[stack:")) {
                                                    zContains = strTrim.equals("[stack]");
                                                    if (zContains) {
                                                    }
                                                }
                                                zEquals = true;
                                                break;
                                            default:
                                                if (strTrim.length() != 0) {
                                                    zContains = strTrim.startsWith("[anon:");
                                                    if (zContains) {
                                                    }
                                                }
                                                zEquals = true;
                                                break;
                                        }
                                        if (zEquals) {
                                            jArr2[i4] = jArr2[i4] + j;
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException | NumberFormatException e) {
                AbstractC19000nL.A04("ProcMapsMemoryTimelineMetricsSource", "Failed to parse /proc/self/maps", e);
                jArr2 = null;
            }
            if (jArr2 != null) {
                while (true) {
                    MFA[] mfaArr2 = this.mMapEntryCategories;
                    if (i2 < mfaArr2.length) {
                        AbstractC76803hP.A0W(mfaArr2[i2].mMetric, arrayListA0t, jArr2[i2] / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
                        i2++;
                    }
                }
            }
        }
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ Map getIndexedDataPoints() {
        return null;
    }

    @Override // p000X.InterfaceC24060wq
    public boolean shouldCollectMetrics(int i) {
        return (i & 32) != 0;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ boolean supportsIndexedDataPoints() {
        return false;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ boolean shouldCollectMetrics(int i, EnumC10440Pr enumC10440Pr) {
        return AbstractC10450Ps.A00(enumC10440Pr, this, i);
    }
}
