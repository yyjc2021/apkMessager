package p000X;

import android.content.Context;
import android.util.SparseArray;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.api.ProfiloLogger;
import com.facebook.profilo.provider.aslsession.AslSessionIdProvider;
import com.facebook.profilo.provider.device_info.DeviceInfoProvider;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.005, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class AnonymousClass005 {
    public static void A02(Context context) throws ClassNotFoundException {
        A03(context, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.021] */
    public static void A03(Context context, C01a c01a, C01X c01x) throws ClassNotFoundException {
        C01a c01aA00;
        C01X c01x2 = c01x;
        SparseArray sparseArray = new SparseArray(5);
        sparseArray.put(AnonymousClass006.A00, AnonymousClass006.A00());
        sparseArray.put(AnonymousClass009.A01, new AnonymousClass009());
        sparseArray.put(C00A.A01, new C00A());
        C16390h0 c16390h0A00 = C00F.A00(context);
        sparseArray.put(C00Q.A00, new C00S());
        AbstractC24870yj[] abstractC24870yjArrA04 = A04(context);
        if (c01x == null) {
            c01x2 = new C01X(context);
        }
        if (!c16390h0A00.A01()) {
            C01Z.A02();
        }
        c01x2.A04();
        QplEventsProvider qplEventsProvider = QplEventsProvider.get();
        if (C00F.A00(context).A02()) {
            qplEventsProvider.enableNativeQPLTracing();
        }
        if (c16390h0A00.A03()) {
            C19510oB.A00();
            c01aA00 = C0zf.A00();
        } else {
            c01aA00 = null;
        }
        ArrayList arrayList = new ArrayList();
        if (c01aA00 != null) {
            arrayList.add(c01aA00);
        }
        if (c01a != null) {
            arrayList.add(c01a);
        }
        if (C01Z.A03()) {
            arrayList.add(new C0JP() { // from class: X.0zZ
                @Override // p000X.C0JP, p000X.C01a
                public void Bx6() {
                    C055401p c055401p = C055401p.A0C;
                    if (c055401p != null) {
                        C0Mj c0Mj = C01l.A00().A0C;
                        C00Q c00q = (C00Q) ((C0KV) c055401p.A01.get(C00Q.A00));
                        if (c00q != null) {
                            Iterator it = AbstractC055901z.A04(0).iterator();
                            while (it.hasNext()) {
                                long jA07 = AnonymousClass001.A07(it.next());
                                C01Z.A01().A02(c00q.AA7(jA07), Integer.valueOf(c00q.BBd(c0Mj, jA07)), Long.valueOf(c0Mj.getID()), "TraceListener", "Config was updated: Black Box config for context = %s (Sampling rate = %d, cfg_id = %d)");
                            }
                        }
                    }
                }

                @Override // p000X.C0JP, p000X.C01a
                public void onTraceAbort(TraceContext traceContext) {
                    if ((traceContext.A03 & 2) != 0) {
                        C01Z.A01().A03(traceContext.A0D, Integer.valueOf(traceContext.A00), "TraceListener", "Trace Abort: %s (reason = %d)");
                    }
                }

                @Override // p000X.C0JP, p000X.C01a
                public void onTraceStart(TraceContext traceContext) {
                    if ((traceContext.A03 & 2) != 0) {
                        C01Z.A01().A04(traceContext.A0D, "TraceListener", "Trace Start: %s");
                    }
                }

                @Override // p000X.C0JP, p000X.C01a
                public void onTraceStop(TraceContext traceContext) {
                    if ((traceContext.A03 & 2) != 0) {
                        C01Z.A01().A04(traceContext.A0D, "TraceListener", "Trace Stop: %s");
                    }
                }

                @Override // p000X.C0JP, p000X.C0Kt
                public void Ccd(File file, int i) {
                    C01Z.A01().A03(file.getName(), Integer.valueOf(i), "TraceListener", "Trace Upload Failed: %s (reason = %d)");
                }

                @Override // p000X.C0JP, p000X.C0Kt
                public void Cck(File file) {
                    C01Z.A01().A04(file.getName(), "TraceListener", "Trace Upload Success: %s");
                }
            });
        }
        AbstractC054801b.A00(context, sparseArray, c01x2, "main", abstractC24870yjArrA04, (C01a[]) arrayList.toArray(new C01a[arrayList.size()]), true);
        C16390h0 c16390h0A002 = C00F.A00(context);
        C055401p c055401pA00 = C055401p.A00();
        if (c16390h0A002.A04() && c055401pA00 != null) {
            c055401pA00.A0C();
        }
        if (C01Z.A03()) {
            C0Mj c0MjA07 = C01l.A00().A07();
            Iterator it = AbstractC055901z.A03().iterator();
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                C00Q c00qA01 = AbstractC055901z.A01();
                if (c00qA01 != null) {
                    C01Z.A00().A02(c00qA01.AA7(jLongValue), Integer.valueOf(c00qA01.BBd(c0MjA07, jLongValue)), Long.valueOf(c0MjA07.getID()), "ProfiloColdStartTraceInitializer", "maybeTraceColdStartWithArgs(); Blackbox context = %s, Sampling rate = %d, cfg_id = %d");
                }
            }
        }
        ProfiloLogger.A00 = true;
        ProfiloLogger.installClassLoadTracer();
        AbstractC055801y.A00();
        AbstractC055901z.A06();
        AnonymousClass020.A01();
        C19540oE.A00().A01(new Object() { // from class: X.021
        });
        A00();
        A01();
        C055401p c055401pA002 = C055401p.A00();
        if (c055401pA002 != null) {
            c055401pA002.A0E(c01x2.A03(), C00A.A01, 0);
        }
    }

    public static void A00() {
    }

    public static void A01() {
    }

    public static AbstractC24870yj[] A04(Context context) {
        AbstractC24870yj[] abstractC24870yjArrA00 = C00W.A00(context);
        AbstractC24870yj[] abstractC24870yjArr = (AbstractC24870yj[]) Arrays.copyOf(abstractC24870yjArrA00, abstractC24870yjArrA00.length + 5);
        int length = abstractC24870yjArr.length;
        abstractC24870yjArr[length - 5] = new AslSessionIdProvider(null, null);
        abstractC24870yjArr[length - 4] = new DeviceInfoProvider(context);
        abstractC24870yjArr[length - 3] = new C01P(context);
        abstractC24870yjArr[length - 2] = C01V.A01;
        abstractC24870yjArr[length - 1] = QplEventsProvider.sInstance;
        return abstractC24870yjArr;
    }
}
