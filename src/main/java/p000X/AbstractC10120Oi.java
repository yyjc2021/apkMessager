package p000X;

import android.os.StrictMode;
import android.system.Os;
import android.system.OsConstants;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC10120Oi {
    public static long A00;
    public static boolean A01;

    public static double A00(String[] strArr, int i, long j) {
        double d = 0.0d;
        if (i >= strArr.length) {
            return 0.0d;
        }
        if (j <= 0) {
            throw AnonymousClass001.A0L("clockTicksPerSecond should be positive.");
        }
        String str = strArr[i];
        try {
            d = Long.parseLong(str) / j;
            return d;
        } catch (NumberFormatException e) {
            C18960nH.A0I("CpuInfoUtils", String.format(Locale.US, "Error parsing %d /proc/[pid]/stat field as long: %s", Integer.valueOf(i), str), e);
            return d;
        }
    }

    public static C10130Oj A01(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        if (!A01) {
            A00 = Os.sysconf(OsConstants._SC_CLK_TCK);
            A01 = true;
        }
        long j = A00;
        double dA00 = A00(strArr, 13, j);
        double dA002 = A00(strArr, 14, j);
        double dA003 = A00(strArr, 15, j);
        double dA004 = A00(strArr, 16, j);
        C10130Oj c10130Oj = new C10130Oj();
        c10130Oj.A03 = dA00;
        c10130Oj.A02 = dA002;
        c10130Oj.A01 = dA003;
        c10130Oj.A00 = dA004;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c10130Oj;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] A02(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        if (!AnonymousClass001.A1V(str)) {
            C18960nH.A0F("CpuInfoUtils", AbstractC10760Rg.A0Z("stat file not found ", str));
            return null;
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                randomAccessFile = new RandomAccessFile(str, "r");
            } catch (Exception e) {
                e = e;
                randomAccessFile = null;
            } catch (Throwable th) {
                th = th;
                randomAccessFile = null;
                if (randomAccessFile != null) {
                }
                throw th;
            }
            try {
                String line = randomAccessFile.readLine();
                try {
                    randomAccessFile.close();
                } catch (IOException e2) {
                    C18960nH.A0I("CpuInfoUtils", String.format(Locale.US, "Error closing procfs file: %s", str), e2);
                }
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                if (line != null) {
                    return line.split(" ");
                }
            } catch (Exception e3) {
                e = e3;
                Locale locale = Locale.US;
                C18960nH.A0I("CpuInfoUtils", String.format(locale, "Error reading cpu time from procfs file: %s", str), e);
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException e4) {
                        C18960nH.A0I("CpuInfoUtils", String.format(locale, "Error closing procfs file: %s", str), e4);
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    return null;
                }
                return null;
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e5) {
                    C18960nH.A0I("CpuInfoUtils", String.format(Locale.US, "Error closing procfs file: %s", str), e5);
                }
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
            throw th;
        }
    }
}
