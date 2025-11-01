package p000X;

import android.util.Pair;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0aD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC12520aD {
    public static String A00;
    public static String A01;
    public static String A02;
    public static final Object A03 = AnonymousClass001.A0S();
    public static final List A04 = new CopyOnWriteArrayList();

    /* JADX WARN: Removed duplicated region for block: B:64:0x00f8 A[Catch: all -> 0x0134, TryCatch #0 {, blocks: (B:52:0x00de, B:54:0x00e2, B:56:0x00e8, B:64:0x00f8, B:65:0x00f9, B:67:0x0101, B:68:0x0102, B:70:0x0106, B:71:0x0107, B:58:0x00ec, B:60:0x00f0, B:72:0x012f, B:73:0x0132), top: B:82:0x00de }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C03W A00(String str) {
        Pair pairA00;
        Pair pairA002;
        Pair pairA003;
        synchronized (A03) {
            String str2 = A00;
            pairA00 = str2 == null ? AbstractC17930lJ.A00("/proc/self/oom_adj") : AbstractC17930lJ.A00(str2);
            if (pairA00.first == null && A00 == null && str != null) {
                String strA0k = AbstractC10760Rg.A0k("/proc/", str, "/oom_adj");
                A00 = strA0k;
                pairA00 = AbstractC17930lJ.A00(strA0k);
            }
            String str3 = A02;
            pairA002 = str3 == null ? AbstractC17930lJ.A00("/proc/self/oom_score") : AbstractC17930lJ.A00(str3);
            if (pairA002.first == null && A02 == null && str != null) {
                String strA0k2 = AbstractC10760Rg.A0k("/proc/", str, "/oom_score");
                A02 = strA0k2;
                pairA002 = AbstractC17930lJ.A00(strA0k2);
            }
            String str4 = A01;
            pairA003 = str4 == null ? AbstractC17930lJ.A00("/proc/self/oom_score_adj") : AbstractC17930lJ.A00(str4);
            if (pairA003.first == null && A01 == null && str != null) {
                String strA0k3 = AbstractC10760Rg.A0k("/proc/", str, "/oom_score_adj");
                A01 = strA0k3;
                pairA003 = AbstractC17930lJ.A00(strA0k3);
            }
        }
        C03W c03w = new C03W();
        Object obj = pairA00.first;
        if (obj != null) {
            c03w.mOomAdj = Integer.parseInt(((String) obj).trim());
        }
        c03w.A00 = AnonymousClass001.A01(pairA00.second);
        Object obj2 = pairA002.first;
        if (obj2 != null) {
            c03w.mOomScore = Integer.parseInt(((String) obj2).trim());
        }
        c03w.A02 = AnonymousClass001.A01(pairA002.second);
        Object obj3 = pairA003.first;
        if (obj3 != null) {
            c03w.mOomScoreAdj = Integer.parseInt(((String) obj3).trim());
        }
        c03w.A01 = AnonymousClass001.A01(pairA003.second);
        Iterator it = A04.iterator();
        while (it.hasNext()) {
            C20650qH c20650qH = ((C20610qC) it.next()).A00;
            synchronized (c20650qH) {
                if (c20650qH.A0G != null) {
                    int i = c03w.mOomAdj;
                    if (i == Integer.MIN_VALUE || c20650qH.A01 == i) {
                        int i2 = c03w.mOomScoreAdj;
                        if (i2 == Integer.MIN_VALUE || c20650qH.A02 == i2) {
                            C20650qH.A00(c20650qH);
                        } else {
                            byte b = i != Integer.MIN_VALUE ? (byte) i : (byte) -128;
                            int i3 = c03w.mOomScore;
                            short s = i3 != Integer.MIN_VALUE ? (short) i3 : Short.MIN_VALUE;
                            int i4 = c03w.mOomScoreAdj;
                            short s2 = i4 != Integer.MIN_VALUE ? (short) i4 : Short.MIN_VALUE;
                            C20650qH.A02(c20650qH, C0RG.A1G, b, (byte) (s >>> 8), (byte) s, (byte) (s2 >>> 8), (byte) s2);
                            c20650qH.A01 = c03w.mOomAdj;
                            c20650qH.A02 = c03w.mOomScoreAdj;
                        }
                    }
                }
            }
        }
        return c03w;
    }
}
