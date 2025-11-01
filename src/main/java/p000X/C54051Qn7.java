package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.Qn7 */
/* loaded from: classes10.dex */
public final class C54051Qn7 {
    public Map A00 = AnonymousClass001.A0w();
    public long A01 = System.currentTimeMillis() - 200;

    public C54051Qn7() {
        A04();
    }

    public static int A00(String str) throws NumberFormatException {
        int i = Integer.MIN_VALUE;
        if (str == null || str.length() == 0) {
            return Integer.MIN_VALUE;
        }
        try {
            i = Integer.parseInt(str);
            return i;
        } catch (Exception e) {
            AbstractC19000nL.A04("ThermalManager", "Failed to parse temperature string", e);
            return i;
        }
    }

    public static int A01(Map map, String[] strArr) {
        int iMax = Integer.MIN_VALUE;
        for (String str : strArr) {
            if (map.containsKey(str)) {
                iMax = Math.max(iMax, AbstractC50866Og1.A0A(str, map));
            }
        }
        return iMax;
    }

    public static String A02(File file) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        try {
            return bufferedReader.readLine();
        } finally {
            bufferedReader.close();
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.Qn7) */
    public static synchronized Map A03(C54051Qn7 c54051Qn7) {
        Map map;
        synchronized (c54051Qn7) {
            c54051Qn7.A04();
            map = c54051Qn7.A00;
        }
        return map;
    }

    private synchronized void A04() {
        File[] fileArrListFiles;
        int length;
        File fileA0G;
        StringBuilder sbA0k;
        if (System.currentTimeMillis() >= this.A01 + 100) {
            HashMap mapA0w = AnonymousClass001.A0w();
            A05("/sys/class/thermal/", mapA0w);
            if (mapA0w.size() == 0) {
                A05("/sys/devices/virtual/thermal/", mapA0w);
            }
            if (mapA0w.size() == 0) {
                File fileA0G2 = AnonymousClass001.A0G("/sys/class/hwmon/");
                if (fileA0G2.exists() && (fileArrListFiles = fileA0G2.listFiles()) != null && (length = fileArrListFiles.length) != 0) {
                    int i = 0;
                    do {
                        File file = fileArrListFiles[i];
                        try {
                            File fileA0G3 = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(file.getCanonicalPath(), "/device"));
                            if (fileA0G3.exists() && fileA0G3.isDirectory()) {
                                fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(fileA0G3.getCanonicalPath(), "/name"));
                                sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(fileA0G3.getCanonicalPath());
                                sbA0k.append("/temperature");
                            } else {
                                fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(file.getCanonicalPath(), "/name"));
                                sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(file.getCanonicalPath());
                                sbA0k.append("/temp1_input");
                            }
                            File fileA0G4 = AnonymousClass001.A0G(sbA0k.toString());
                            if (fileA0G.canRead() && fileA0G4.canRead()) {
                                AnonymousClass001.A1E(A02(fileA0G), mapA0w, A00(A02(fileA0G4)));
                            }
                        } catch (Exception e) {
                            C18960nH.A0N("ThermalManager", "can't read %s, err=%s", file.getName(), e.getMessage());
                        }
                        i++;
                    } while (i < length);
                }
            }
            this.A00 = mapA0w;
            this.A01 = System.currentTimeMillis();
        }
    }

    public static void A05(String str, Map map) {
        File[] fileArrListFiles;
        int length;
        File fileA0G = AnonymousClass001.A0G(str);
        if (!fileA0G.exists() || (fileArrListFiles = fileA0G.listFiles()) == null || (length = fileArrListFiles.length) == 0) {
            return;
        }
        int i = 0;
        do {
            File file = fileArrListFiles[i];
            try {
                String strA0Z = AbstractC10760Rg.A0Z(file.getCanonicalPath(), "/type");
                String strA0Z2 = AbstractC10760Rg.A0Z(file.getCanonicalPath(), "/temp");
                File fileA0G2 = AnonymousClass001.A0G(strA0Z);
                File fileA0G3 = AnonymousClass001.A0G(strA0Z2);
                if (fileA0G2.canRead() && fileA0G3.canRead()) {
                    C18N.A1N(A02(fileA0G2), map, A00(A02(fileA0G3)));
                }
            } catch (Exception e) {
                C18960nH.A0N("ThermalManager", "can't read %s, err=%s", file.getName(), e.getMessage());
            }
            i++;
        } while (i < length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0022, code lost:
    
        r6 = p000X.C18O.A0v(r2);
        r4 = 0;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x002f, code lost:
    
        if (r6.hasNext() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0031, code lost:
    
        r1 = p000X.AnonymousClass001.A0h(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0039, code lost:
    
        if (r1.startsWith("tsens_tz_sensor") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x003b, code lost:
    
        r3 = r3 + p000X.AbstractC50866Og1.A0A(r1, r2);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0046, code lost:
    
        if (r4 == 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0048, code lost:
    
        r3 = r3 / r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0049, code lost:
    
        if (r3 != Integer.MIN_VALUE) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x004b, code lost:
    
        r3 = A01(r2, new java.lang.String[]{"cpu0-gold-usr", "cpu1-gold-usr", "cpu2-gold-usr", "cpu3-gold-usr"});
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x005b, code lost:
    
        if (r3 != Integer.MIN_VALUE) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x005d, code lost:
    
        r3 = A01(r2, new java.lang.String[]{"therm_zone0", "therm_zone1"});
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x006b, code lost:
    
        if (r3 != Integer.MIN_VALUE) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x006d, code lost:
    
        r3 = A01(r2, new java.lang.String[]{"cluster0", "cluster1"});
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0079, code lost:
    
        if (r3 != Integer.MIN_VALUE) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x007b, code lost:
    
        r3 = A01(r2, new java.lang.String[]{"apc1-cpu0-usr", "apc1-cpu1-usr", "apc1-cpu2-usr", "apc1-cpu3-usr"});
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x008b, code lost:
    
        if (r3 != Integer.MIN_VALUE) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x008d, code lost:
    
        r3 = A01(r2, new java.lang.String[]{"cpu-1-0-usr", "cpu-1-1-usr", "cpu-1-2-usr", "cpu-1-3-usr", "cpu-1-4-usr", "cpu-1-5-usr", "cpu-1-6-usr", "cpu-1-7-usr"});
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00a5, code lost:
    
        if (r3 != Integer.MIN_VALUE) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b3, code lost:
    
        return A01(r2, new java.lang.String[]{"BIG", "LITTLE"});
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A06() {
        int iA01;
        Map mapA03 = A03(this);
        String[] strArr = {"mtktscpu", "exynos-therm", "soc_thermal"};
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            String str = strArr[i];
            if (mapA03.containsKey(str)) {
                iA01 = AbstractC50866Og1.A0A(str, mapA03);
                if (iA01 == Integer.MIN_VALUE) {
                    break;
                }
            } else {
                i++;
            }
        }
        return iA01;
    }

    public int A07() {
        int iA0A;
        Map mapA03 = A03(this);
        if (mapA03.containsKey("gpu") && (iA0A = AbstractC50866Og1.A0A("gpu", mapA03)) != Integer.MIN_VALUE) {
            return iA0A;
        }
        int iA01 = A01(mapA03, new String[]{"gpu0-usr", "gpu1-usr"});
        return iA01 == Integer.MIN_VALUE ? A01(mapA03, new String[]{"gpuss-0-usr", "gpuss-1-usr"}) : iA01;
    }

    public int A08(Context context) {
        int iA0A;
        Intent intentRegisterReceiver;
        Map mapA03 = A03(this);
        int i = 0;
        String[] strArr = {"battery", "mtktsbattery", "Battery"};
        while (true) {
            String str = strArr[i];
            if (mapA03.containsKey(str)) {
                iA0A = AbstractC50866Og1.A0A(str, mapA03);
                break;
            }
            i++;
            if (i >= 3) {
                iA0A = Integer.MIN_VALUE;
                break;
            }
        }
        return (iA0A != Integer.MIN_VALUE || context == null || (intentRegisterReceiver = context.registerReceiver(null, new IntentFilter(AnonymousClass000.A00(196)))) == null) ? iA0A : intentRegisterReceiver.getIntExtra(AbstractC36434HSp.A00(26), Integer.MIN_VALUE);
    }
}
