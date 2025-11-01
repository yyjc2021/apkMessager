package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.QUu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53650QUu {
    public static volatile QO9 A00;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061 A[PHI: r13
      0x0061: PHI (r13v1 int) = (r13v0 int), (r13v9 int) binds: [B:13:0x0041, B:20:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static QO9 A00() {
        C55244RdG c55244RdG;
        C09H c09hA1O;
        int i;
        int i2;
        C09H c09hA1O2;
        C55189RcB c55189RcB;
        if (A00 == null) {
            synchronized (C53650QUu.class) {
                QO9 qo9 = new QO9();
                qo9.A02 = new SynchronousQueue();
                RYS rys = new RYS();
                try {
                    c55244RdG = new C55244RdG(qo9.A02, rys, TimeUnit.SECONDS);
                } catch (IllegalArgumentException unused) {
                    c55244RdG = new C55244RdG(qo9.A02, rys, TimeUnit.SECONDS);
                }
                qo9.A03 = c55244RdG;
                CopyOnWriteArrayList copyOnWriteArrayListA16 = AbstractC50863Ofy.A16();
                qo9.A01 = copyOnWriteArrayListA16;
                QJO qjo = QJO.A03;
                if (qjo == null) {
                    qjo = new QJO();
                    QJO.A03 = qjo;
                }
                int iMax = qjo.A01;
                if (iMax == 0) {
                    try {
                        File[] fileArrListFiles = AnonymousClass001.A0G(AnonymousClass000.A00(91)).listFiles(C54702RJb.A00);
                        iMax = fileArrListFiles != null ? fileArrListFiles.length : -1;
                        qjo.A01 = iMax;
                    } catch (Exception e) {
                        C18960nH.A0I(C18M.A00(830), C18M.A00(863), e);
                        qjo.A01 = -1;
                    }
                    if (iMax == 0) {
                        qjo.A01 = -1;
                    } else {
                        if (iMax == -1) {
                        }
                        int[][] iArr = C53707QYn.A07;
                        if ("1:3,2,1,1,1;9,10,11,12,19".length() > 0) {
                            try {
                                String strA0r = AbstractC93744aC.A0r("1:3,2,1,1,1;9,10,11,12,19");
                                int[] iArr2 = new int[5];
                                int[] iArr3 = new int[5];
                                try {
                                    int i3 = -1;
                                    for (String str : AbstractC93764aE.A1M(strA0r, "/", 0)) {
                                        String[] strArrA1M = AbstractC93764aE.A1M(str, ":", 0);
                                        int iA01 = AbstractC93734aB.A01(0, strArrA1M);
                                        if (i3 + 1 <= iA01 && iA01 <= iMax) {
                                            String[] strArrA1M2 = AbstractC93764aE.A1M(strArrA1M[1], ";", 0);
                                            String[] strArrA1M3 = AbstractC93764aE.A1M(strArrA1M2[0], InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                                            String[] strArrA1M4 = AbstractC93764aE.A1M(strArrA1M2[1], InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                                            int i4 = 0;
                                            do {
                                                iArr2[i4] = AbstractC93734aB.A01(i4, strArrA1M3);
                                                iArr3[i4] = AbstractC93734aB.A01(i4, strArrA1M4);
                                                i4++;
                                            } while (i4 < 5);
                                            i3 = iA01;
                                        }
                                    }
                                    iArr = new int[][]{iArr2, iArr3};
                                } catch (IndexOutOfBoundsException unused2) {
                                    throw AbstractC10760Rg.A04("The format of TaskAndThreadManagerSpec is malformed: ", strA0r);
                                } catch (NumberFormatException unused3) {
                                    throw AbstractC10760Rg.A04("The values of TaskAndThreadManagerSpec are malformed: ", strA0r);
                                }
                            } catch (IllegalArgumentException unused4) {
                            }
                        }
                        int[] iArr4 = iArr[0];
                        int[] iArr5 = iArr[1];
                        C24750yX.A0H(iArr4, 1, iArr5);
                        C53707QYn c53707QYn = new C53707QYn();
                        c53707QYn.A06 = iArr4;
                        c09hA1O = AbstractC16950jO.A1O();
                        i = 1;
                        i2 = 1;
                        do {
                            c09hA1O.add(new ConcurrentLinkedQueue());
                            i2++;
                        } while (i2 < 6);
                        c53707QYn.A03 = AbstractC16950jO.A1P(c09hA1O);
                        c09hA1O2 = AbstractC16950jO.A1O();
                        do {
                            c09hA1O2.add(new ConcurrentLinkedQueue());
                            i++;
                        } while (i < 6);
                        c53707QYn.A04 = AbstractC16950jO.A1P(c09hA1O2);
                        c53707QYn.A05 = AbstractC50863Ofy.A18(0);
                        c53707QYn.A02 = C676034v.A01;
                        c53707QYn.A00 = 5;
                        C55189RcB c55189RcB2 = new C55189RcB();
                        List listSynchronizedList = Collections.synchronizedList(AnonymousClass001.A0t());
                        C24750yX.A0C(listSynchronizedList);
                        c55189RcB2.A02 = listSynchronizedList;
                        c55189RcB2.A03 = AnonymousClass001.A0w();
                        c55189RcB2.A00 = 500;
                        c55189RcB2.setName("IgExecutorSimpleMonitor");
                        c55189RcB2.A01 = c53707QYn;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c53707QYn.A01 = c55189RcB2;
                        c55189RcB2.start();
                        c55189RcB = c53707QYn.A01;
                        if (c55189RcB != null) {
                            int i5 = 1;
                            do {
                                int i6 = i5 - 1;
                                int i7 = c53707QYn.A06[i6];
                                int i8 = iArr5[i6];
                                int i9 = 0;
                                while (i9 < i7) {
                                    i9++;
                                    String strA0s = AbstractC10760Rg.A0s("SWPool", "_t", "of", i5, i9, i7);
                                    AbstractC22360AkL.A1N(c53707QYn, copyOnWriteArrayListA16);
                                    C24750yX.A0G(strA0s, 6);
                                    C55198RcK c55198RcK = new C55198RcK();
                                    c55198RcK.A02 = c53707QYn;
                                    c55198RcK.A01 = i5;
                                    c55198RcK.A00 = i8;
                                    c55198RcK.A04 = copyOnWriteArrayListA16;
                                    c55198RcK.A06 = true;
                                    c55198RcK.A03 = strA0s;
                                    c55198RcK.A05 = AbstractC50863Ofy.A18(i8);
                                    c55198RcK.setName(strA0s);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c53707QYn.A05.incrementAndGet();
                                    c55198RcK.start();
                                    c55189RcB.A02.add(c55198RcK);
                                }
                                i5++;
                            } while (i5 < 6);
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        qo9.A00 = c53707QYn;
                        QO9.A04.set(true);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A00 = qo9;
                    }
                    iMax = qjo.A00;
                    if (iMax == 0) {
                        iMax = Math.max(Runtime.getRuntime().availableProcessors(), 1);
                        qjo.A00 = iMax;
                    }
                    int[][] iArr6 = C53707QYn.A07;
                    if ("1:3,2,1,1,1;9,10,11,12,19".length() > 0) {
                    }
                    int[] iArr42 = iArr6[0];
                    int[] iArr52 = iArr6[1];
                    C24750yX.A0H(iArr42, 1, iArr52);
                    C53707QYn c53707QYn2 = new C53707QYn();
                    c53707QYn2.A06 = iArr42;
                    c09hA1O = AbstractC16950jO.A1O();
                    i = 1;
                    i2 = 1;
                    do {
                        c09hA1O.add(new ConcurrentLinkedQueue());
                        i2++;
                    } while (i2 < 6);
                    c53707QYn2.A03 = AbstractC16950jO.A1P(c09hA1O);
                    c09hA1O2 = AbstractC16950jO.A1O();
                    do {
                        c09hA1O2.add(new ConcurrentLinkedQueue());
                        i++;
                    } while (i < 6);
                    c53707QYn2.A04 = AbstractC16950jO.A1P(c09hA1O2);
                    c53707QYn2.A05 = AbstractC50863Ofy.A18(0);
                    c53707QYn2.A02 = C676034v.A01;
                    c53707QYn2.A00 = 5;
                    C55189RcB c55189RcB22 = new C55189RcB();
                    List listSynchronizedList2 = Collections.synchronizedList(AnonymousClass001.A0t());
                    C24750yX.A0C(listSynchronizedList2);
                    c55189RcB22.A02 = listSynchronizedList2;
                    c55189RcB22.A03 = AnonymousClass001.A0w();
                    c55189RcB22.A00 = 500;
                    c55189RcB22.setName("IgExecutorSimpleMonitor");
                    c55189RcB22.A01 = c53707QYn2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c53707QYn2.A01 = c55189RcB22;
                    c55189RcB22.start();
                    c55189RcB = c53707QYn2.A01;
                    if (c55189RcB != null) {
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    qo9.A00 = c53707QYn2;
                    QO9.A04.set(true);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A00 = qo9;
                }
            }
        }
        return A00;
    }
}
