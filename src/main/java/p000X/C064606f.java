package p000X;

import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

/* renamed from: X.06f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C064606f {
    public C0zU A00;
    public long A01;
    public final int A02;
    public final long A03;
    public final MultiBufferLogger A04;
    public final String A05;
    public final ThreadLocal A06 = new ThreadLocal();
    public final boolean A07;
    public final int[] A08;

    public static long A00(int i) {
        return (i << 16) & QplEventsProvider.UNIQUE_ID_MASK;
    }

    public static void A02(C064606f c064606f, int i, int i2, int i3, long j, boolean z, boolean z2) {
        if (A06(c064606f, i, z)) {
            long jA00 = A00(i2);
            if (z2) {
                jA00 |= QplEventsProvider.SUSPECT_TIMESTAMP_FLAG;
            }
            c064606f.A04.writeStandardEntry(4, 48, j, 0, i, 0, jA00);
        }
        C055401p c055401p = C055401p.A0C;
        if (c055401p != null) {
            long j2 = c064606f.A03;
            long j3 = (i3 << 32) | i;
            if (j2 == j3) {
                C055401p.A07(c055401p, null, AnonymousClass009.A01 | C00A.A01, 0, 2, j3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C064606f c064606f, int i, int i2, int i3, long j, boolean z, boolean z2, boolean z3) {
        C055401p c055401p;
        if (!A06(c064606f, i, z) || (c055401p = C055401p.A0C) == null) {
            return;
        }
        long jA00 = A00(i2);
        if (z2) {
            jA00 |= QplEventsProvider.SUSPECT_TIMESTAMP_FLAG;
        }
        if (c064606f.A03 != ((i3 << 32) | i)) {
            int i4 = 0;
            int i5 = 0;
            if (c055401p.A03.get() != 0) {
                do {
                    TraceContext traceContext = (TraceContext) c055401p.A05.get(i4);
                    if (traceContext != null) {
                        i5 |= traceContext.A01;
                    }
                    i4++;
                } while (i4 < 4);
            }
            if ((i5 & C00A.A01) != 0 && C055401p.A03(c055401p, i) != null) {
                jA00 |= QplEventsProvider.TRIGGER_EVENT_FLAG;
                if (z3) {
                    c064606f.A01 = j;
                }
            }
        }
        c064606f.A04.writeStandardEntry(4, 46, j, 0, i, 0, jA00);
    }

    public static boolean A06(C064606f c064606f, int i, boolean z) {
        if (!z || !c064606f.A07) {
            int[] iArr = c064606f.A08;
            if ((iArr.length < 1 || iArr[0] != -1) && Arrays.binarySearch(iArr, i) < 0) {
                return false;
            }
        }
        return true;
    }

    public C064606f(MultiBufferLogger multiBufferLogger, String str, int[] iArr, int i, long j, boolean z) {
        this.A03 = j;
        this.A05 = str;
        this.A02 = i;
        this.A08 = iArr;
        this.A07 = z;
        this.A04 = multiBufferLogger;
    }

    public void A07(InterfaceC09780Mr interfaceC09780Mr) {
        String strA03;
        if (A06(this, interfaceC09780Mr.getMarkerId(), interfaceC09780Mr.BcL())) {
            C0zU c0zU = this.A00;
            if (c0zU != null) {
                C0zU.A05(c0zU, interfaceC09780Mr, 32L);
                C0zU.A04(c0zU, interfaceC09780Mr);
                if (C0zU.A07(c0zU, interfaceC09780Mr)) {
                    return;
                } else {
                    c0zU.A05.add(InterfaceC09780Mr.A00(interfaceC09780Mr));
                }
            }
            A03(this, interfaceC09780Mr.getMarkerId(), interfaceC09780Mr.BLs(), interfaceC09780Mr.Atq(), interfaceC09780Mr.B11(), interfaceC09780Mr.BcL(), !interfaceC09780Mr.BcP(), false);
            C055401p c055401p = C055401p.A0C;
            if (c055401p == null || (strA03 = C055401p.A03(c055401p, interfaceC09780Mr.getMarkerId())) == null) {
                return;
            }
            interfaceC09780Mr.A8W("loom_id", strA03);
        }
    }

    public static void A04(C064606f c064606f, String str, String str2, int i, int i2, int i3, long j, short s, boolean z) {
        int length;
        int length2;
        int i4;
        String strA0Z = str;
        if (str != null && str2 != null && (length = strA0Z.length()) != 0 && (length2 = str2.length()) != 0 && A06(c064606f, i, z) && !strA0Z.equals("loom_id")) {
            if (length > 512) {
                strA0Z = AbstractC10760Rg.A0Z(AnonymousClass001.A0d(strA0Z, 509), "...");
            }
            long jA00 = s | A00(i2);
            MultiBufferLogger multiBufferLogger = c064606f.A04;
            int iWriteBytesEntry = multiBufferLogger.writeBytesEntry(1, 56, multiBufferLogger.writeStandardEntry(5, 59, j, 0, i, 0, jA00 | QplEventsProvider.SUSPECT_TIMESTAMP_FLAG), strA0Z);
            if (length2 > 512) {
                int i5 = 0;
                do {
                    i4 = i5 + 512;
                    iWriteBytesEntry = multiBufferLogger.writeBytesEntry(1, 57, iWriteBytesEntry, str2.substring(i5, Math.min(length2, i4)));
                    i5 = i4;
                } while (i4 < length2);
            } else {
                multiBufferLogger.writeBytesEntry(1, 57, iWriteBytesEntry, str2);
            }
            C055401p c055401p = C055401p.A0C;
            if (c055401p != null) {
                long j2 = (i3 << 32) | i;
                if (c064606f.A03 == j2) {
                    String strA0k = AbstractC10760Rg.A0k(strA0Z, ":", str2);
                    TraceContext traceContextA02 = C055401p.A02(c055401p, null, AnonymousClass009.A01 | C00A.A01, j2);
                    if (traceContextA02 != null) {
                        synchronized (c055401p) {
                            C055401p.A04(c055401p);
                            C06Z c06z = c055401p.A00;
                            synchronized (c06z) {
                                C08690Gm c08690Gm = new C08690Gm();
                                c08690Gm.A00 = traceContextA02;
                                c08690Gm.A01 = strA0k;
                                c06z.sendMessage(c06z.obtainMessage(7, c08690Gm));
                            }
                        }
                    }
                }
            }
        }
    }

    public static void A05(C064606f c064606f, String str, String str2, int i, int i2, long j, long j2, boolean z, boolean z2) {
        int i3;
        int i4;
        long j3;
        int i5;
        if (i2 > c064606f.A02 || !A06(c064606f, i, z)) {
            return;
        }
        MultiBufferLogger multiBufferLogger = c064606f.A04;
        long j4 = j2 | ((i2 << 60) & QplEventsProvider.EVENT_LEVEL_MASK);
        if (z2) {
            i3 = 5;
            i4 = 50;
            i5 = 0;
            j3 = j;
        } else {
            i3 = 7;
            i4 = 50;
            j3 = 0;
            i5 = 0;
        }
        int iWriteStandardEntry = multiBufferLogger.writeStandardEntry(i3, i4, j3, i5, i, i5, j4);
        multiBufferLogger.writeBytesEntry(1, 83, iWriteStandardEntry, str);
        if (str2 != null) {
            multiBufferLogger.writeBytesEntry(1, 57, multiBufferLogger.writeBytesEntry(1, 56, iWriteStandardEntry, "QPL::data"), str2);
        }
    }

    public static void A01(C064606f c064606f, int i, int i2, int i3, int i4, long j, short s, boolean z, boolean z2, boolean z3) {
        int millis = i4;
        if (A06(c064606f, i, z)) {
            long jA00 = s | A00(i2);
            if (z2) {
                jA00 |= QplEventsProvider.SUSPECT_TIMESTAMP_FLAG;
            }
            c064606f.A04.writeStandardEntry(4, 47, j, 0, i, 0, jA00);
        }
        C055401p c055401p = C055401p.A0C;
        if (c055401p != null) {
            long j2 = (i3 << 32) | i;
            if (c064606f.A03 == j2) {
                int i5 = AnonymousClass009.A01 | C00A.A01;
                if (z3) {
                    millis = (int) TimeUnit.NANOSECONDS.toMillis(j - c064606f.A01);
                }
                TraceContext traceContextA02 = C055401p.A02(c055401p, null, i5, j2);
                if (traceContextA02 != null) {
                    synchronized (c055401p) {
                        C055401p.A04(c055401p);
                        C06Z c06z = c055401p.A00;
                        synchronized (c06z) {
                            c06z.sendMessage(c06z.obtainMessage(5, millis, 0, traceContextA02));
                        }
                    }
                }
            }
            TraceContext traceContextA022 = C055401p.A02(c055401p, null, AnonymousClass009.A01 | C00A.A01, j2);
            if (traceContextA022 != null) {
                C055401p.A05(c055401p, traceContextA022);
                AbstractC10760Rg.A1F("STOP PROFILO_TRACEID: ", C06N.A02(traceContextA022.A06), "Profilo/TraceControl");
                synchronized (c055401p) {
                    C055401p.A04(c055401p);
                    C06Z c06z2 = c055401p.A00;
                    synchronized (c06z2) {
                        c06z2.sendMessage(c06z2.obtainMessage(6, traceContextA022));
                    }
                }
            }
        }
    }
}
