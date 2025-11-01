package p000X;

import android.app.ActivityManager;
import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: X.05y */
/* loaded from: classes.dex */
public abstract class AbstractC064005y {
    public static final FileFilter A00 = new AnonymousClass182(0);

    /* JADX WARN: Code restructure failed: missing block: B:121:0x008b, code lost:
    
        if (r2 >= 1024) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x008d, code lost:
    
        r1 = r6[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0091, code lost:
    
        if (r1 == 10) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0097, code lost:
    
        if (java.lang.Character.isDigit(r1) == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x009a, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x009d, code lost:
    
        r1 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x009f, code lost:
    
        if (r1 >= 1024) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x00a7, code lost:
    
        if (java.lang.Character.isDigit(r6[r1]) == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x00a9, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x00ac, code lost:
    
        r0 = java.lang.Integer.parseInt(new java.lang.String(r6, 0, r2, r1 - r2)) * com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x00b8, code lost:
    
        if (r0 <= r5) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x00ba, code lost:
    
        r5 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0088, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0073 A[Catch: IOException | NumberFormatException -> 0x00bb, all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:93:0x002b, B:94:0x002f, B:97:0x0039, B:98:0x003c, B:105:0x0057, B:106:0x005d, B:108:0x0064, B:115:0x0073, B:117:0x007d, B:119:0x0085, B:122:0x008d, B:124:0x0093, B:128:0x009d, B:130:0x00a1, B:132:0x00a9, B:133:0x00ac, B:127:0x009a, B:120:0x0088, B:112:0x006e), top: B:145:0x002b, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00() throws IOException {
        FileInputStream fileInputStream;
        int i;
        int i2 = -1;
        for (int i3 = 0; i3 < A01(); i3++) {
            try {
                File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0i("/sys/devices/system/cpu/cpu", "/cpufreq/cpuinfo_max_freq", i3));
                if (fileA0G.exists() && fileA0G.canRead()) {
                    byte[] bArr = new byte[128];
                    fileInputStream = new FileInputStream(fileA0G);
                    try {
                        try {
                            fileInputStream.read(bArr);
                            int i4 = 0;
                            while (Character.isDigit(bArr[i4]) && i4 < 128) {
                                i4++;
                            }
                            int i5 = Integer.parseInt(new String(bArr, 0, i4));
                            if (i5 > i2) {
                                i2 = i5;
                            }
                        } finally {
                            fileInputStream.close();
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            } catch (IOException unused2) {
                return -1;
            }
        }
        if (i2 != -1) {
            return i2;
        }
        fileInputStream = new FileInputStream("/proc/cpuinfo");
        byte[] bArr2 = new byte[1024];
        try {
            int i6 = fileInputStream.read(bArr2);
            int i7 = 0;
            while (true) {
                if (i7 >= i6) {
                    break;
                }
                byte b = bArr2[i7];
                if (b != 10) {
                    if (i7 != 0) {
                        continue;
                        i7++;
                    } else {
                        if (b == 10) {
                        }
                        i = i7;
                        while (i < i6) {
                            int i8 = i - i7;
                            if (bArr2[i] == "cpu MHz".charAt(i8)) {
                                if (i8 == "cpu MHz".length() - 1) {
                                    break;
                                }
                                i++;
                            }
                        }
                        i7++;
                    }
                }
                i7++;
                i = i7;
                while (i < i6) {
                }
                i7++;
            }
        } catch (IOException | NumberFormatException unused3) {
        }
        return i2;
    }

    public static int A01() {
        try {
            int iA02 = A02("/sys/devices/system/cpu/possible");
            if (iA02 == -1) {
                iA02 = A02("/sys/devices/system/cpu/present");
            }
            return iA02 == -1 ? AnonymousClass001.A0G("/sys/devices/system/cpu/").listFiles(A00).length : iA02;
        } catch (NullPointerException | SecurityException unused) {
            return -1;
        }
    }

    public static int A02(String str) throws IOException {
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(str);
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    int iIntValue = (line == null || !line.matches("0-[\\d]+$")) ? -1 : Integer.valueOf(line.substring(2)).intValue() + 1;
                    try {
                        fileInputStream.close();
                    } catch (IOException unused) {
                    }
                    return iIntValue;
                } catch (IOException unused2) {
                    fileInputStream.close();
                    return -1;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (IOException unused3) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (IOException unused4) {
            return -1;
        }
    }

    public static long A03(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }
}
