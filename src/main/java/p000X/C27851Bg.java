package p000X;

import android.util.ArrayMap;
import com.facebook.common.stringformat.StringFormatUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.1Bg */
/* loaded from: classes2.dex */
public final class C27851Bg {
    public static final C27851Bg A0Q = new C27851Bg();
    public int A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public List A0J;
    public String[] A0N;
    public int A0O;
    public int A00 = 0;
    public int A01 = Integer.MAX_VALUE;
    public boolean A0L = false;
    public boolean A0M = false;
    public boolean A0K = false;
    public final ArrayMap A0P = new ArrayMap();

    public static String A00(Object obj, Object obj2, Method method, Object[] objArr) {
        objArr[0] = obj;
        return (String) method.invoke(obj2, objArr);
    }

    public static String A01(String str) throws Throwable {
        FileReader fileReader;
        String line = null;
        try {
            fileReader = new FileReader(str);
            try {
                line = new BufferedReader(fileReader, 128).readLine();
            } catch (IOException unused) {
                if (fileReader == null) {
                    return line;
                }
                fileReader.close();
                return line;
            } catch (Throwable th) {
                th = th;
                if (fileReader != null) {
                    try {
                        fileReader.close();
                        throw th;
                    } catch (IOException e) {
                        C18960nH.A0M("ProcessorInfoUtil", "Error closing file reader for %s", e, str);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
            fileReader = null;
        }
        try {
            fileReader.close();
            return line;
        } catch (IOException e2) {
            C18960nH.A0M("ProcessorInfoUtil", "Error closing file reader for %s", e2, str);
            return line;
        }
    }

    private void A02(int i) throws IOException {
        File fileA0G = AnonymousClass001.A0G(StringFormatUtil.formatStrLocaleSafe("/sys/devices/system/cpu/cpu%d/cpufreq/cpuinfo_max_freq", Integer.valueOf(i)));
        if (fileA0G.exists()) {
            BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(fileA0G);
            try {
                String line = bufferedReaderA0E.readLine();
                if (line != null) {
                    int i2 = Integer.parseInt(line);
                    if (i2 > this.A00) {
                        this.A00 = i2;
                    }
                    if (i2 < this.A01) {
                        this.A01 = i2;
                    }
                }
            } finally {
                bufferedReaderA0E.close();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0036, code lost:
    
        r1 = (int) (java.lang.Float.parseFloat(r1.substring(r1.lastIndexOf(58) + 2)) * 1000.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x004c, code lost:
    
        if (r1 <= r4.A00) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x004e, code lost:
    
        r4.A00 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0052, code lost:
    
        if (r1 >= r4.A01) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0054, code lost:
    
        r4.A01 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C27851Bg c27851Bg) throws IOException {
        try {
            c27851Bg.A02(0);
            if (c27851Bg.A08() > 1) {
                c27851Bg.A02(c27851Bg.A08() - 1);
            }
            if (c27851Bg.A00 == 0) {
                File fileA0G = AnonymousClass001.A0G("/proc/cpuinfo");
                if (fileA0G.exists()) {
                    BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(fileA0G);
                    while (true) {
                        try {
                            String line = bufferedReaderA0E.readLine();
                            if (line == null) {
                                break;
                            } else if (line.startsWith("cpu MHz")) {
                                break;
                            }
                        } catch (Throwable th) {
                            bufferedReaderA0E.close();
                            throw th;
                        }
                    }
                    bufferedReaderA0E.close();
                }
            }
        } catch (Exception e) {
            C18960nH.A0I("ProcessorInfoUtil", "Unable to read a CPU core maximum frequency", e);
            c27851Bg.A00 = -1;
        }
        int i = c27851Bg.A00;
        if (i <= c27851Bg.A01) {
            if (i == 0) {
                c27851Bg.A00 = -1;
            }
            c27851Bg.A01 = -1;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:280:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C27851Bg c27851Bg) throws Throwable {
        String str;
        File fileA0G;
        int length;
        try {
            Class<?> cls = Class.forName(AnonymousClass000.A00(60));
            Method method = cls.getMethod("get", String.class);
            Object[] objArr = {"ro.board.platform"};
            String str2 = (String) method.invoke(cls, objArr);
            if (str2 != null && str2.length() == 0) {
                str2 = null;
            }
            c27851Bg.A09 = str2;
            String strA00 = A00("ro.boot.hardware", cls, method, objArr);
            if (strA00 != null && strA00.length() == 0) {
                strA00 = null;
            }
            c27851Bg.A0A = strA00;
            String strA002 = A00("ro.mtk.hardware", cls, method, objArr);
            if (strA002 != null && strA002.length() == 0) {
                strA002 = null;
            }
            c27851Bg.A0G = strA002;
            String strA003 = A00("ro.hardware", cls, method, objArr);
            if (strA003 != null && strA003.length() == 0) {
                strA003 = null;
            }
            c27851Bg.A0D = strA003;
            String strA004 = A00("ro.hardware.alter", cls, method, objArr);
            if (strA004 != null && strA004.length() == 0) {
                strA004 = null;
            }
            c27851Bg.A0E = strA004;
            String strA005 = A00("ro.product.platform", cls, method, objArr);
            if (strA005 != null && strA005.length() == 0) {
                strA005 = null;
            }
            c27851Bg.A0I = strA005;
            String strA006 = A00("ro.mediatek.platform", cls, method, objArr);
            if (strA006 != null && strA006.length() == 0) {
                strA006 = null;
            }
            c27851Bg.A0F = strA006;
            String strA007 = A00("ro.chipname", cls, method, objArr);
            if (strA007 != null && strA007.length() == 0) {
                strA007 = null;
            }
            c27851Bg.A0B = strA007;
            String strA008 = A00("ro.arch", cls, method, objArr);
            if (strA008 != null && strA008.length() == 0) {
                strA008 = null;
            }
            c27851Bg.A08 = strA008;
            String strA009 = A00("ro.config.cpu_info_display", cls, method, objArr);
            if (strA009 != null && strA009.length() == 0) {
                strA009 = null;
            }
            c27851Bg.A0C = strA009;
            String strA0010 = A00("ro.product.cpu.abilist", cls, method, objArr);
            if (strA0010 != null && strA0010.length() == 0) {
                strA0010 = null;
            }
            c27851Bg.A0H = strA0010;
            c27851Bg.A0K = true;
        } catch (ClassNotFoundException e) {
            C18960nH.A0I("ProcessorInfoUtil", "Unable to find android.os.SystemProperties class", e);
            fileA0G = AnonymousClass001.A0G("/system/build.prop");
            if (fileA0G.exists()) {
                BufferedReader bufferedReaderA0E = null;
                try {
                    try {
                        bufferedReaderA0E = AnonymousClass001.A0E(fileA0G);
                    } catch (IOException e2) {
                        C18960nH.A0I("ProcessorInfoUtil", "Unable to read build.prop", e2);
                        if (0 != 0) {
                        }
                        c27851Bg.A0K = true;
                    }
                    while (true) {
                        try {
                            String line = bufferedReaderA0E.readLine();
                            if (line != null) {
                                int iIndexOf = line.indexOf(61);
                                if (iIndexOf != -1) {
                                    String strSubstring = line.substring(0, iIndexOf);
                                    String strSubstring2 = line.substring(iIndexOf + 1);
                                    if (strSubstring.length() > 0 && (length = strSubstring2.length()) > 0) {
                                        if (length > 92) {
                                            strSubstring2 = strSubstring2.substring(0, 92);
                                        }
                                        switch (strSubstring.hashCode()) {
                                            case -2100278214:
                                                if (!strSubstring.equals("ro.mediatek.platform")) {
                                                    break;
                                                } else {
                                                    c27851Bg.A0F = strSubstring2;
                                                    break;
                                                }
                                            case -1898584205:
                                                if (!strSubstring.equals("ro.boot.hardware")) {
                                                    break;
                                                } else {
                                                    c27851Bg.A0A = strSubstring2;
                                                    break;
                                                }
                                            case -927486879:
                                                if (!strSubstring.equals("ro.hardware.alter")) {
                                                    break;
                                                } else {
                                                    c27851Bg.A0E = strSubstring2;
                                                    break;
                                                }
                                            case -453804423:
                                                if (!strSubstring.equals("ro.hardware")) {
                                                    break;
                                                } else {
                                                    c27851Bg.A0D = strSubstring2;
                                                    break;
                                                }
                                            case -76013021:
                                                if (!strSubstring.equals("ro.product.platform")) {
                                                    break;
                                                } else {
                                                    c27851Bg.A0I = strSubstring2;
                                                    break;
                                                }
                                            case 253923299:
                                                if (!strSubstring.equals("ro.config.cpu_info_display")) {
                                                    break;
                                                } else {
                                                    c27851Bg.A0C = strSubstring2;
                                                    break;
                                                }
                                            case 288343824:
                                                if (!strSubstring.equals("ro.product.cpu.abilist")) {
                                                    break;
                                                } else {
                                                    c27851Bg.A0H = strSubstring2;
                                                    break;
                                                }
                                            case 1092788584:
                                                if (!strSubstring.equals("ro.chipname")) {
                                                    break;
                                                } else {
                                                    c27851Bg.A0B = strSubstring2;
                                                    break;
                                                }
                                            case 1319524711:
                                                if (!strSubstring.equals("ro.arch")) {
                                                    break;
                                                } else {
                                                    c27851Bg.A08 = strSubstring2;
                                                    break;
                                                }
                                            case 1386574083:
                                                if (!strSubstring.equals("ro.mtk.hardware")) {
                                                    break;
                                                } else {
                                                    c27851Bg.A0G = strSubstring2;
                                                    break;
                                                }
                                            case 2045310540:
                                                if (!strSubstring.equals("ro.board.platform")) {
                                                    break;
                                                } else {
                                                    c27851Bg.A09 = strSubstring2;
                                                    break;
                                                }
                                        }
                                    }
                                }
                            }
                            try {
                                bufferedReaderA0E.close();
                            } catch (IOException e3) {
                                C18960nH.A0I("ProcessorInfoUtil", "Unable to close reader for build.prop", e3);
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                bufferedReaderA0E.close();
                                throw th;
                            } catch (IOException e4) {
                                C18960nH.A0I("ProcessorInfoUtil", "Unable to close reader for build.prop", e4);
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                    }
                    throw th;
                }
            } else {
                C18960nH.A0F("ProcessorInfoUtil", "build.prop file missing");
            }
            c27851Bg.A0K = true;
        } catch (IllegalAccessException e5) {
            e = e5;
            str = "Method SystemProperties.get(String) is unaccessible";
            C18960nH.A0I("ProcessorInfoUtil", str, e);
            fileA0G = AnonymousClass001.A0G("/system/build.prop");
            if (fileA0G.exists()) {
            }
            c27851Bg.A0K = true;
        } catch (IllegalArgumentException unused) {
            fileA0G = AnonymousClass001.A0G("/system/build.prop");
            if (fileA0G.exists()) {
            }
            c27851Bg.A0K = true;
        } catch (LinkageError e6) {
            e = e6;
            str = "Unable to load android.os.SystemProperties class";
            C18960nH.A0I("ProcessorInfoUtil", str, e);
            fileA0G = AnonymousClass001.A0G("/system/build.prop");
            if (fileA0G.exists()) {
            }
            c27851Bg.A0K = true;
        } catch (NoSuchMethodException e7) {
            e = e7;
            str = "Unable to find SystemProperties.get(String) method";
            C18960nH.A0I("ProcessorInfoUtil", str, e);
            fileA0G = AnonymousClass001.A0G("/system/build.prop");
            if (fileA0G.exists()) {
            }
            c27851Bg.A0K = true;
        } catch (SecurityException e8) {
            e = e8;
            str = "Unable to access SystemProperties.get(String) method";
            C18960nH.A0I("ProcessorInfoUtil", str, e);
            fileA0G = AnonymousClass001.A0G("/system/build.prop");
            if (fileA0G.exists()) {
            }
            c27851Bg.A0K = true;
        } catch (InvocationTargetException e9) {
            e = e9;
            str = "Method SystemProperties.get(String) throwed an exception";
            C18960nH.A0I("ProcessorInfoUtil", str, e);
            fileA0G = AnonymousClass001.A0G("/system/build.prop");
            if (fileA0G.exists()) {
            }
            c27851Bg.A0K = true;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x022d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0022 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(C27851Bg c27851Bg) throws Throwable {
        int i;
        int i2;
        StringBuilder sbA0k;
        int i3;
        boolean z;
        String string;
        int length;
        int i4;
        int i5;
        int i6;
        int i7;
        String string2;
        File fileA0G = AnonymousClass001.A0G("/proc/cpuinfo");
        if (fileA0G.exists()) {
            BufferedReader bufferedReaderA0E = null;
            try {
                try {
                    bufferedReaderA0E = AnonymousClass001.A0E(fileA0G);
                    i = 0;
                    i2 = 0;
                } catch (Throwable th) {
                    th = th;
                    if (bufferedReaderA0E != null) {
                    }
                    throw th;
                }
                try {
                    sbA0k = AnonymousClass001.A0k();
                    i3 = 0;
                    z = false;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        bufferedReaderA0E.close();
                        throw th;
                    } catch (IOException e) {
                        C18960nH.A0I("ProcessorInfoUtil", "Unable to close reader for cpuinfo", e);
                        throw th;
                    }
                }
            } catch (IOException e2) {
                C18960nH.A0I("ProcessorInfoUtil", "Unable to read cpuinfo", e2);
                if (bufferedReaderA0E != null) {
                }
            }
            while (true) {
                String line = bufferedReaderA0E.readLine();
                if (line != null) {
                    int iIndexOf = line.indexOf(58);
                    int i8 = -1;
                    if (iIndexOf != -1) {
                        String strTrim = line.substring(0, iIndexOf).trim();
                        String strTrim2 = line.substring(iIndexOf + 1).trim();
                        if (strTrim.length() > 0 && (length = strTrim2.length()) > 0) {
                            switch (strTrim.hashCode()) {
                                case -1815500307:
                                    if (!strTrim.equals("CPU variant")) {
                                        break;
                                    } else {
                                        i4 = 15728640;
                                        i5 = 20;
                                        int i9 = i4 ^ (-1);
                                        i2 &= i9;
                                        i &= i9;
                                        if (!strTrim2.startsWith("0x")) {
                                            i6 = ((Integer.parseInt(strTrim2.substring(2), 16) << i5) & i4) | i2;
                                            i2 = i6;
                                            i |= i4;
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                case -1542724959:
                                    if (!strTrim.equals("MSM Hardware")) {
                                        break;
                                    } else {
                                        i7 = 13;
                                        if (13 - i7 != 0) {
                                            c27851Bg.A07 = strTrim2.substring(0, Math.min(128, length));
                                            break;
                                        } else {
                                            c27851Bg.A06 = strTrim2.substring(0, Math.min(128, length));
                                            break;
                                        }
                                    }
                                case -1509145992:
                                    if (!strTrim.equals("CPU implementer")) {
                                        break;
                                    } else {
                                        i4 = -16777216;
                                        i5 = 24;
                                        int i92 = i4 ^ (-1);
                                        i2 &= i92;
                                        i &= i92;
                                        if (!strTrim2.startsWith("0x")) {
                                        }
                                    }
                                    break;
                                case -1094759278:
                                    if (!strTrim.equals("processor")) {
                                        break;
                                    } else {
                                        try {
                                            i8 = Integer.parseInt(strTrim2);
                                        } catch (NumberFormatException unused) {
                                        }
                                        if (i8 != i3) {
                                            if ((i != 0 || z) && i3 >= 0) {
                                                if (sbA0k.length() > 0) {
                                                    sbA0k.append(',');
                                                }
                                                sbA0k.append(i3);
                                                sbA0k.append(':');
                                                if (i != 0) {
                                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                                    int i10 = 28;
                                                    do {
                                                        sbA0k2.append(((i >> i10) & 15) == 15 ? "0123456789ABCDEF".charAt((i2 >> i10) & 15) : '?');
                                                        i10 -= 4;
                                                    } while (i10 >= 0);
                                                    string2 = sbA0k2.toString();
                                                } else {
                                                    string2 = "?";
                                                }
                                                sbA0k.append(string2);
                                            }
                                            i2 = 0;
                                            i = 0;
                                            i3 = i8;
                                        }
                                        z = true;
                                        break;
                                    }
                                case -226015139:
                                    if (!strTrim.equals("Features")) {
                                        break;
                                    } else {
                                        c27851Bg.A04 = strTrim2.substring(0, Math.min(256, length));
                                        break;
                                    }
                                case 97513095:
                                    if (!strTrim.equals("flags")) {
                                        break;
                                    } else {
                                        c27851Bg.A04 = strTrim2.substring(0, Math.min(1024, length));
                                        break;
                                    }
                                case 104069929:
                                    if (!strTrim.equals("model")) {
                                        break;
                                    } else {
                                        i &= -983281;
                                        int i11 = Integer.parseInt(strTrim2);
                                        i2 = (((i11 >> 4) << 16) & 983040) | (((i11 & 15) << 4) & 240) | (i2 & (-983281));
                                        i4 = -267452176;
                                        i |= i4;
                                        break;
                                    }
                                case 181553672:
                                    if (!strTrim.equals("Hardware")) {
                                        break;
                                    } else {
                                        i7 = 14;
                                        if (13 - i7 != 0) {
                                        }
                                    }
                                    break;
                                case 516911339:
                                    if (!strTrim.equals("CPU architecture")) {
                                        break;
                                    } else {
                                        i2 &= -983041;
                                        i &= -983041;
                                        int i12 = 15;
                                        try {
                                            int i13 = Integer.parseInt(strTrim2);
                                            if (i13 < 7) {
                                                if (i13 != 6) {
                                                    break;
                                                } else {
                                                    i12 = 7;
                                                }
                                            }
                                        } catch (NumberFormatException unused2) {
                                            if (!strTrim2.equals("AArch64")) {
                                                if (!strTrim2.equals("5TEJ")) {
                                                    if (!strTrim2.equals("5TE")) {
                                                        break;
                                                    } else {
                                                        i12 = 5;
                                                    }
                                                } else {
                                                    i12 = 6;
                                                }
                                            }
                                        }
                                        int i14 = i12 << 16;
                                        i4 = 983040;
                                        i6 = (i14 & 983040) | i2;
                                        i2 = i6;
                                        i |= i4;
                                        break;
                                    }
                                case 542854003:
                                    if (!strTrim.equals("CPU revision")) {
                                        break;
                                    } else {
                                        i2 &= -16;
                                        i &= -16;
                                        try {
                                            i2 = ((Integer.parseInt(strTrim2) << 0) & 15) | i2;
                                            i |= 15;
                                            break;
                                        } catch (NumberFormatException unused3) {
                                            break;
                                        }
                                    }
                                case 547394780:
                                    if (!strTrim.equals("cpu family")) {
                                        break;
                                    } else {
                                        int i15 = i2 & (-267390721);
                                        i &= -267390721;
                                        int i16 = Integer.parseInt(strTrim2);
                                        int iMin = Math.min(i16, 15);
                                        i2 = (((i16 - iMin) << 20) & 267386880) | ((iMin << 8) & 3840) | i15;
                                        i4 = -1044736;
                                        i |= i4;
                                        break;
                                    }
                                case 909208690:
                                    if (!strTrim.equals("Processor")) {
                                        break;
                                    } else {
                                        c27851Bg.A05 = strTrim2.substring(0, Math.min(48, length));
                                        break;
                                    }
                                case 1256489867:
                                    if (!strTrim.equals("CPU part")) {
                                        break;
                                    } else {
                                        i2 &= -65521;
                                        i &= -65521;
                                        if (strTrim2.startsWith("0x")) {
                                            try {
                                                i2 = ((Integer.parseInt(strTrim2.substring(2), 16) << 4) & 65520) | i2;
                                                i |= 65520;
                                            } catch (NumberFormatException unused4) {
                                            }
                                        }
                                        c27851Bg.A0P.put(Integer.valueOf(i3), strTrim2);
                                        break;
                                    }
                                case 1429357118:
                                    if (!strTrim.equals("stepping")) {
                                        break;
                                    } else {
                                        i2 &= -16;
                                        i &= -16;
                                        i2 = ((Integer.parseInt(strTrim2) << 0) & 15) | i2;
                                        i |= 15;
                                        break;
                                    }
                                case 2046689570:
                                    if (!strTrim.equals("model name")) {
                                        break;
                                    } else {
                                        c27851Bg.A05 = strTrim2.substring(0, Math.min(48, length));
                                        break;
                                    }
                            }
                        }
                    }
                } else {
                    if (i3 >= 0) {
                        if (sbA0k.length() > 0) {
                            sbA0k.append(',');
                        }
                        sbA0k.append(i3);
                        sbA0k.append(':');
                        if (i != 0) {
                            StringBuilder sbA0k3 = AnonymousClass001.A0k();
                            int i17 = 28;
                            do {
                                sbA0k3.append(((i >> i17) & 15) == 15 ? "0123456789ABCDEF".charAt((i2 >> i17) & 15) : '?');
                                i17 -= 4;
                            } while (i17 >= 0);
                            string = sbA0k3.toString();
                        } else {
                            string = "?";
                        }
                        sbA0k.append(string);
                    }
                    c27851Bg.A03 = sbA0k.toString();
                    try {
                        bufferedReaderA0E.close();
                    } catch (IOException e3) {
                        C18960nH.A0I("ProcessorInfoUtil", "Unable to close reader for cpuinfo", e3);
                    }
                }
            }
        } else {
            C18960nH.A0F("ProcessorInfoUtil", "CPU Info file missing");
        }
        c27851Bg.A0M = true;
    }

    public static void A06(String str, String str2, StringBuilder sb) throws Throwable {
        String strA01 = A01(AbstractC10760Rg.A0Z(str, str2));
        sb.append('|');
        if (strA01 == null) {
            sb.append('?');
        } else {
            sb.append(strA01);
        }
    }

    public int A07() {
        int iA08 = A08();
        if (iA08 != -1) {
            return iA08;
        }
        int i = this.A02;
        if (i != 0) {
            return i;
        }
        int iMax = Math.max(Runtime.getRuntime().availableProcessors(), 1);
        this.A02 = iMax;
        return iMax;
    }

    public synchronized int A08() {
        int i;
        i = this.A0O;
        if (i == 0) {
            int i2 = -1;
            try {
                try {
                    int iA00 = AbstractC27861Bh.A00("/sys/devices/system/cpu/possible");
                    if (iA00 == -1) {
                        iA00 = AbstractC27861Bh.A00(AnonymousClass000.A00(165));
                    }
                    if (iA00 == -1) {
                        File[] fileArrListFiles = AnonymousClass001.A0G(AnonymousClass000.A00(91)).listFiles(AbstractC27861Bh.A00);
                        if (fileArrListFiles == null) {
                            throw AnonymousClass001.A0O();
                        }
                        iA00 = fileArrListFiles.length;
                    }
                    i2 = iA00;
                } catch (NullPointerException | SecurityException unused) {
                }
                this.A0O = i2;
            } catch (Exception e) {
                C18960nH.A0I("ProcessorInfoUtil", "Unable to get reliable CPU Core count", e);
            }
            i = this.A0O;
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x00e7, code lost:
    
        if (r9.equals("Unified") == false) goto L109;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:109:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00b5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A09(int i) throws Throwable {
        String[] strArr;
        boolean zEquals;
        char c;
        String string;
        if (!this.A0L) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int i2 = 0;
            do {
                int iA07 = A07();
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < iA07; i3++) {
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("/sys/devices/system/cpu/cpu%d/cache/index%d/", Integer.valueOf(i3), Integer.valueOf(i2));
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    String strA01 = A01(AbstractC10760Rg.A0Z(strLocaleSafe, "level"));
                    if (strA01 != null) {
                        sbA0k.append('L');
                        sbA0k.append(strA01);
                        String strA012 = A01(AbstractC10760Rg.A0Z(strLocaleSafe, "type"));
                        if (strA012 != null) {
                            switch (strA012.hashCode()) {
                                case 2122698:
                                    zEquals = strA012.equals("Data");
                                    c = 'D';
                                    if (!zEquals) {
                                        sbA0k.append('[');
                                        sbA0k.append(strA012);
                                        c = ']';
                                    }
                                    sbA0k.append(c);
                                    break;
                                case 1377720690:
                                    break;
                                case 1969394798:
                                    zEquals = strA012.equals("Instruction");
                                    c = 'I';
                                    if (!zEquals) {
                                    }
                                    sbA0k.append(c);
                                    break;
                            }
                            String strA013 = A01(AbstractC10760Rg.A0Z(strLocaleSafe, "size"));
                            sbA0k.append('|');
                            if (strA013 == null) {
                                sbA0k.append('?');
                            } else {
                                sbA0k.append(strA013);
                            }
                            String strA014 = A01(AbstractC10760Rg.A0Z(strLocaleSafe, "shared_cpu_list"));
                            if (strA014 == null) {
                                strA014 = "@?";
                            } else {
                                if (!strA014.equals(Integer.toString(i3))) {
                                    sbA0k.append('@');
                                }
                                A06(strLocaleSafe, "ways_of_associativity", sbA0k);
                                A06(strLocaleSafe, "number_of_sets", sbA0k);
                                A06(strLocaleSafe, "coherency_line_size", sbA0k);
                                A06(strLocaleSafe, "physical_line_partition", sbA0k);
                                A06(strLocaleSafe, "write_policy", sbA0k);
                                A06(strLocaleSafe, "allocation_policy", sbA0k);
                                string = sbA0k.toString();
                                if (string != null) {
                                    if (treeMap.containsKey(string)) {
                                        C18N.A1S((List) treeMap.get(string), i3);
                                    } else {
                                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                        AnonymousClass001.A1J(arrayListA0t2, i3);
                                        treeMap.put(string, arrayListA0t2);
                                    }
                                }
                            }
                            sbA0k.append(strA014);
                            A06(strLocaleSafe, "ways_of_associativity", sbA0k);
                            A06(strLocaleSafe, "number_of_sets", sbA0k);
                            A06(strLocaleSafe, "coherency_line_size", sbA0k);
                            A06(strLocaleSafe, "physical_line_partition", sbA0k);
                            A06(strLocaleSafe, "write_policy", sbA0k);
                            A06(strLocaleSafe, "allocation_policy", sbA0k);
                            string = sbA0k.toString();
                            if (string != null) {
                            }
                        }
                    }
                }
                if (!treeMap.isEmpty()) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    Iterator itA10 = AnonymousClass001.A10(treeMap);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        if (sbA0k2.length() != 0) {
                            sbA0k2.append(';');
                        }
                        List list = (List) entryA13.getValue();
                        Collections.sort(list);
                        StringBuilder sbA0k3 = AnonymousClass001.A0k();
                        Iterator it = list.iterator();
                        int i4 = Integer.MIN_VALUE;
                        int i5 = Integer.MIN_VALUE;
                        while (it.hasNext()) {
                            int iA08 = C18P.A08(it);
                            if (iA08 != i4 + 1) {
                                if (i4 != i5) {
                                    sbA0k3.append('-');
                                    sbA0k3.append(i4);
                                }
                                if (sbA0k3.length() != 0) {
                                    sbA0k3.append(',');
                                }
                                sbA0k3.append(iA08);
                                i5 = iA08;
                            }
                            i4 = iA08;
                        }
                        if (i4 != i5) {
                            sbA0k3.append('-');
                            sbA0k3.append(i4);
                        }
                        AnonymousClass001.A1H(sbA0k2, sbA0k3);
                        sbA0k2.append(':');
                        sbA0k2.append(AnonymousClass001.A0j(entryA13));
                    }
                    String string2 = sbA0k2.toString();
                    if (string2 != null) {
                        arrayListA0t.add(string2);
                        i2++;
                    }
                }
                if (arrayListA0t.isEmpty()) {
                    strArr = new String[arrayListA0t.size()];
                    arrayListA0t.toArray(strArr);
                } else {
                    strArr = null;
                }
                this.A0N = strArr;
                this.A0L = true;
            } while (i2 < 7);
            if (arrayListA0t.isEmpty()) {
            }
            this.A0N = strArr;
            this.A0L = true;
        }
        String[] strArr2 = this.A0N;
        if (strArr2 == null || i >= strArr2.length) {
            return null;
        }
        return strArr2[i];
    }
}
