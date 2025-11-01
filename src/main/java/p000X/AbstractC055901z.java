package p000X;

import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.01z */
/* loaded from: classes.dex */
public abstract class AbstractC055901z {
    public static volatile boolean A00;

    @NeverInline
    public static ArrayList A03() {
        return A04(0);
    }

    public static void A05() {
        C055401p c055401p;
        Iterator it = A04(0).iterator();
        while (it.hasNext()) {
            long jA07 = AnonymousClass001.A07(it.next());
            if (A00 && (c055401p = C055401p.A0C) != null) {
                C01Z.A01().A05("BlackBoxApi", "abortBlackBoxTrace()");
                C055401p.A07(c055401p, null, C00Q.A00, 0, 2, jA07);
            }
        }
    }

    public static void A06() {
        A00 = true;
    }

    public static C00Q A01() {
        C055401p c055401p = C055401p.A0C;
        if (c055401p != null) {
            C00Q c00q = (C00Q) ((C0KV) c055401p.A01.get(C00Q.A00));
            if (c00q != null) {
                return c00q;
            }
        }
        return null;
    }

    public static ArrayList A04(int i) {
        if (A00) {
            Object objA01 = A01();
            C055401p c055401p = C055401p.A0C;
            if (objA01 != null && c055401p != null) {
                AtomicReference atomicReference = c055401p.A04;
                if (atomicReference.get() != null) {
                    C0Mj c0Mj = (C0Mj) atomicReference.get();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((C06L) ((AbstractC09650Lw) objA01).A07(c0Mj)).A00.iterator();
                    while (it.hasNext()) {
                        long j = ((C06M) it.next()).A02;
                        int i2 = (int) j;
                        if (i == 0 || i == i2) {
                            arrayList.add(Long.valueOf(j));
                        }
                    }
                    return arrayList;
                }
            }
        }
        return AnonymousClass001.A0t();
    }

    public static void A07(TraceContext traceContext, String str, String[] strArr, int i) {
        Buffer buffer = traceContext.A09;
        BufferLogger.writeStandardEntry(buffer, 6, 46, 0L, 0, i, 0, QplEventsProvider.TRIGGER_EVENT_FLAG);
        if (str != null) {
            BufferLogger.writeBytesEntry(buffer, 0, 57, BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 59, 0L, 0, i, 0, QplEventsProvider.TRIGGER_EVENT_FLAG), "type"), str);
        }
        int i2 = 0;
        while (true) {
            int length = strArr.length;
            if (i2 >= length || i2 + 1 >= length) {
                return;
            }
            String str2 = strArr[i2];
            BufferLogger.writeBytesEntry(buffer, 0, 57, BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 59, 0L, 0, i, 0, QplEventsProvider.TRIGGER_EVENT_FLAG), str2), strArr[i2 + 1]);
            i2 += 2;
        }
    }

    public static boolean A08() {
        boolean z = false;
        if (A00) {
            Iterator it = A04(0).iterator();
            while (it.hasNext()) {
                if (A0A(((Number) it.next()).longValue())) {
                    z = true;
                }
            }
        }
        return z;
    }

    public static boolean A09(int i) {
        C055401p c055401p;
        if (!A00 || (c055401p = C055401p.A0C) == null) {
            return false;
        }
        Iterator it = A04(i).iterator();
        while (it.hasNext()) {
            TraceContext traceContextA02 = C055401p.A02(c055401p, null, C00Q.A00, ((Number) it.next()).longValue());
            if (traceContextA02 != null && traceContextA02.A06 != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0A(long j) {
        if (A00) {
            if (A01() == null) {
                C01Z.A01().A05("BlackBoxApi", "UNABLE TO START: No bb controller");
            } else if (C055401p.A0C != null) {
                C055401p c055401p = C055401p.A0C;
                C00Q c00qA01 = A01();
                if (c055401p == null || c00qA01 == null) {
                    C01Z.A01().A05("BlackBoxApi", "UNABLE TO START: No traceControl");
                    return false;
                }
                int i = C00Q.A00;
                boolean zA0E = c055401p.A0E(j, i, 2);
                C01Z.A01().A03(Boolean.valueOf(zA0E), c00qA01.AA7(j), "BlackBoxApi", "TRACE START: success: %b; context: %s");
                if (zA0E) {
                    final String str = null;
                    for (TraceContext traceContext : c055401p.A0B()) {
                        if (traceContext.A01 == i) {
                            long j2 = traceContext.A05;
                            if (j2 == j) {
                                BufferLogger.writeStandardEntry(traceContext.A09, 6, 43, 0L, 0, (int) j2, 0, 0L);
                                if (str == null && j != 30539777) {
                                    str = traceContext.A0D;
                                }
                            }
                        }
                    }
                    if (str == null) {
                        return true;
                    }
                    C19540oE c19540oEA00 = C19540oE.A00();
                    synchronized (c19540oEA00) {
                        C21000qu c21000qu = c19540oEA00.A00;
                        if (c21000qu != null) {
                            final C21070r1 c21070r1 = c21000qu.A00;
                            if (c21070r1.A0B != null) {
                                C20570q8.A04.execute(new Runnable() { // from class: X.0qw
                                    public static final String __redex_internal_original_name = "LacrimaConfig$$ExternalSyntheticLambda4";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C21070r1 c21070r12 = c21070r1;
                                        String str2 = str;
                                        C0v3 c0v3 = c21070r12.A0B;
                                        if (c0v3 != null) {
                                            try {
                                                FileWriter fileWriter = new FileWriter(AnonymousClass001.A0F(c0v3.A02(), "blackbox_trace_id.txt"));
                                                try {
                                                    fileWriter.write(str2);
                                                    fileWriter.close();
                                                } finally {
                                                }
                                            } catch (Throwable th) {
                                                AbstractC23000uN.A00().C3q("OnBlackBoxTraceId", th, null);
                                            }
                                        }
                                    }
                                });
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static C24710yT A00(String str, String[] strArr, int i, boolean z) {
        int i2;
        TraceContext traceContextA09;
        Iterator it = A04(i).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            long jLongValue = number.longValue();
            if (A00) {
                C055401p c055401p = C055401p.A0C;
                C00Q c00qA01 = A01();
                C24710yT c24710yT = null;
                if (c055401p != null && c00qA01 != null && (traceContextA09 = c055401p.A09((i2 = C00Q.A00), jLongValue)) != null) {
                    C01Z.A01().A03(c00qA01.AA7(jLongValue), str == null ? StrictModeDI.empty : str, "DelayedTraceHandle", "stopTraceAndDelayUpload(blackbox context = %s, type = %s)");
                    String str2 = traceContextA09.A0D;
                    final C24710yT c24710yT2 = new C24710yT();
                    c24710yT2.A02 = str2;
                    c24710yT2.A00 = new C0JP() { // from class: X.0yS
                        @Override // p000X.C0JP, p000X.C01a
                        public boolean ADp(TraceContext traceContext, File file) {
                            boolean z2;
                            String str3 = traceContext.A0D;
                            C24710yT c24710yT3 = c24710yT2;
                            if (!str3.equals(c24710yT3.A02)) {
                                return true;
                            }
                            synchronized (c24710yT3) {
                                c24710yT3.A03 = true;
                                c24710yT3.A01 = file;
                                c24710yT3.notifyAll();
                                C01l.A00().A0A(this);
                                z2 = c24710yT3.A04;
                            }
                            return z2;
                        }

                        @Override // p000X.C0JP, p000X.C0NV
                        public void Cat(TraceContext traceContext, int i3) {
                            C24710yT c24710yT3 = c24710yT2;
                            synchronized (c24710yT3) {
                                c24710yT3.A03 = true;
                                c24710yT3.notifyAll();
                                C01l.A00().A0A(this);
                            }
                        }
                    };
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A07(traceContextA09, str, strArr, (int) traceContextA09.A05);
                    C01l c01lA00 = C01l.A00();
                    C01a c01a = c24710yT2.A00;
                    c01lA00.A07.A00.add(c01a);
                    boolean zA0F = c055401p.A0F(null, i2, jLongValue);
                    AbstractC24970zY abstractC24970zYA01 = C01Z.A01();
                    if (zA0F) {
                        abstractC24970zYA01.A03(number, traceContextA09.A0D, "DelayedTraceHandle", "TRACE STOP. context: %s; Trace ID: %s");
                        c24710yT = c24710yT2;
                    } else {
                        abstractC24970zYA01.A04(number, "DelayedTraceHandle", "UNABLE TO STOP: No trace is active. context: %s");
                        C01l.A00().A0A(c01a);
                    }
                }
                if (z) {
                    A0A(jLongValue);
                }
                if (c24710yT != null) {
                    return c24710yT;
                }
            }
        }
        return null;
    }

    public static String A02() {
        Iterator it = A04(7209072).iterator();
        while (it.hasNext()) {
            long jA07 = AnonymousClass001.A07(it.next());
            if (A00) {
                C055401p c055401p = C055401p.A0C;
                C00Q c00qA01 = A01();
                if (c055401p != null && c00qA01 != null) {
                    C01Z.A01().A03(c00qA01.AA7(jA07), "cpu_spin", "BlackBoxApi", "stopBlackBoxTrace(context: %s, type: %s)");
                    int i = C00Q.A00;
                    TraceContext traceContextA09 = c055401p.A09(i, jA07);
                    if (traceContextA09 == null) {
                        C01Z.A01().A04(c00qA01.AA7(jA07), "BlackBoxApi", "UNABLE TO STOP: No trace is active. context: %s");
                    } else {
                        A07(traceContextA09, "cpu_spin", new String[0], (int) traceContextA09.A05);
                        C01Z.A01().A02(c00qA01.AA7(traceContextA09.A05), "cpu_spin", traceContextA09.A0D, "BlackBoxApi", "TRACE STOP. context=%s; type: %s, Trace ID: %s");
                        c055401p.A0F(null, i, jA07);
                        String str = traceContextA09.A0D;
                        if (str != null) {
                            return str;
                        }
                    }
                }
            }
        }
        return null;
    }
}
