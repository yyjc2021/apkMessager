package p000X;

import com.facebook.common.perfcounter.PerfCounter;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1U9 */
/* loaded from: classes2.dex */
public final class C1U9 extends AbstractC882549g {
    public static long A00(String str, Map map) {
        Number numberA0m = C18N.A0m(str, map);
        if (numberA0m != null) {
            return numberA0m.longValue();
        }
        return -1L;
    }

    public static void A01(InterfaceC09780Mr interfaceC09780Mr, String str, long j, long j2) {
        if (j == -1 || j2 == -1) {
            return;
        }
        interfaceC09780Mr.B04().A03(str, j2 - j);
    }

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        C69953Ii c69953Ii = new C69953Ii();
        HashMap mapA0w = AnonymousClass001.A0w();
        synchronized (PerfCounter.locK) {
            if (PerfCounter.callerCount != 0) {
                PerfCounter.nativeReport(mapA0w);
            }
        }
        c69953Ii.A05 = A00("user-only-instructions", mapA0w);
        c69953Ii.A02 = A00("user-kernel-instructions", mapA0w);
        c69953Ii.A07 = A00("process-user-only-instructions", mapA0w);
        c69953Ii.A04 = A00("process-user-kernel-instructions", mapA0w);
        c69953Ii.A06 = A00("main-th-user-only-instructions", mapA0w);
        c69953Ii.A03 = A00("main-th-user-kernel-instructions", mapA0w);
        c69953Ii.A00 = A00("perf_cpu_clock", mapA0w);
        c69953Ii.A01 = A00("perf_task_clock", mapA0w);
        return c69953Ii;
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        C69953Ii c69953Ii = (C69953Ii) obj;
        C69953Ii c69953Ii2 = (C69953Ii) obj2;
        if (c69953Ii != null && c69953Ii2 != null) {
            A01(quickEventImpl, "user_instruction_count", c69953Ii.A05, c69953Ii2.A05);
            A01(quickEventImpl, "user_instruction_count_ps", c69953Ii.A07, c69953Ii2.A07);
            A01(quickEventImpl, "user_instruction_count_main_th", c69953Ii.A06, c69953Ii2.A06);
            A01(quickEventImpl, "user_kernel_instruction_count", c69953Ii.A02, c69953Ii2.A02);
            A01(quickEventImpl, "user_kernel_instruction_count_ps", c69953Ii.A04, c69953Ii2.A04);
            A01(quickEventImpl, "user_kernel_instruction_count_main_th", c69953Ii.A03, c69953Ii2.A03);
            A01(quickEventImpl, "perf_cpu_clock", c69953Ii.A00, c69953Ii2.A00);
            A01(quickEventImpl, "perf_task_clock", c69953Ii.A01, c69953Ii2.A01);
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "perf_event_info";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 33;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C69953Ii.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return PerfCounter.isEnabled();
    }

    @Override // p000X.AbstractC882549g, p000X.C4J1
    public /* bridge */ /* synthetic */ void DDB(Object obj) {
        PerfCounter.end();
    }
}
