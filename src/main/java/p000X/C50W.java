package p000X;

import android.os.Process;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import java.util.Random;

/* renamed from: X.50W, reason: invalid class name */
/* loaded from: classes4.dex */
public class C50W {
    public static String A06;
    public InterfaceC161997i1 A00;
    public InterfaceC161357gz A01;
    public InterfaceC162007i2 A02;
    public InterfaceC162017i3 A03;
    public C7Pe A04;
    public C50U A05;

    public synchronized String A00() {
        String strA0k;
        strA0k = A06;
        if (strA0k == null) {
            strA0k = AbstractC10760Rg.A0k(Integer.toString(Process.myPid()), "_", Integer.toString(new Random().nextInt(1000000)));
            A06 = strA0k;
        }
        return strA0k;
    }

    public final void A01(int i) {
        int i2;
        InterfaceC161357gz interfaceC161357gz = this.A01;
        C50T c50t = (C50T) interfaceC161357gz;
        c50t.A01 = C1MV.A02(c50t.A00, C0RG.A00, null, "mobile_memory_metrics", false);
        C50T c50t2 = (C50T) interfaceC161357gz;
        if (c50t2.A01.A0F()) {
            C7N1 c7n1B0N = this.A00.B0N();
            this.A02.Cr2(c7n1B0N, interfaceC161357gz);
            C50U c50u = this.A05;
            c50t2.A01.A0B(TraceFieldType.IsForeground, Boolean.valueOf(!((C1GO) c50u.A00.A03.get()).A0I()));
            String strA00 = AbstractC1069950s.A00(i);
            c50t2.A01.A0D("memory_event_type", strA00);
            c50t2.A01.A0D("session_id", A00());
            C0M4 c0m4 = c50u.A00.A03;
            c50t2.A01.A0D("asl_session_id", ((C1GO) c0m4.get()).A01);
            c50t2.A01.A0D("navigation_module", C19510oB.A04 == null ? "" : C19510oB.A04.A04);
            c50t2.A01.A0C("elapsed_cpu_time_ms", Long.valueOf(Process.getElapsedCpuTime()));
            c50t2.A01.A09();
            C7Pe c7Pe = this.A04;
            if (c7Pe != null) {
                boolean z = !AbstractC93734aB.A0O(c0m4).A0I();
                String strA002 = A00();
                String str = AbstractC93734aB.A0O(c0m4).A01;
                C18O.A1M(strA002, 2, c7n1B0N);
                if (c7n1B0N instanceof C1069050j) {
                    if (i == 3 || i == 9) {
                        i2 = 1;
                        if (C7Pe.A01 == i) {
                            i2 = C7Pe.A02 + 1;
                        }
                    } else {
                        i2 = 0;
                    }
                    C7Pe.A02 = i2;
                    C7Pe.A01 = i;
                    EventBuilder eventBuilderMarkEventBuilder = C18N.A0V(c7Pe.A00).markEventBuilder(50334796, strA00);
                    eventBuilderMarkEventBuilder.annotate(TraceFieldType.IsForeground, z);
                    eventBuilderMarkEventBuilder.annotate("session_id", strA002);
                    eventBuilderMarkEventBuilder.annotate("asl_session_id", str);
                    eventBuilderMarkEventBuilder.annotate("memory_event_type", strA00);
                    eventBuilderMarkEventBuilder.annotate(C18M.A00(2128), C7Pe.A02);
                    C1069050j c1069050j = (C1069050j) c7n1B0N;
                    C7N1 c7n1A00 = c1069050j.A00(C106754zq.class);
                    C24750yX.A0C(c7n1A00);
                    C106754zq c106754zq = (C106754zq) c7n1A00;
                    eventBuilderMarkEventBuilder.annotate("vm_hwm", c106754zq.A02);
                    eventBuilderMarkEventBuilder.annotate("vm_rss", c106754zq.A04);
                    eventBuilderMarkEventBuilder.annotate("vm_data", c106754zq.A01);
                    eventBuilderMarkEventBuilder.annotate("vm_lib", c106754zq.A03);
                    eventBuilderMarkEventBuilder.annotate("threads", c106754zq.A00);
                    C7N1 c7n1A002 = c1069050j.A00(C106794zu.class);
                    C24750yX.A0C(c7n1A002);
                    C106794zu c106794zu = (C106794zu) c7n1A002;
                    eventBuilderMarkEventBuilder.annotate("system_memory_total_kb", c106794zu.A05);
                    eventBuilderMarkEventBuilder.annotate("system_memory_anonymous_kb", c106794zu.A00);
                    eventBuilderMarkEventBuilder.annotate("system_memory_available_kb", c106794zu.A01);
                    eventBuilderMarkEventBuilder.annotate("system_memory_shared_kb", c106794zu.A04);
                    eventBuilderMarkEventBuilder.annotate("system_memory_disk_buffer_kb", c106794zu.A02);
                    eventBuilderMarkEventBuilder.annotate("system_memory_kernel_kb", c106794zu.A03);
                    C7N1 c7n1A003 = c1069050j.A00(C106814zw.class);
                    C24750yX.A0C(c7n1A003);
                    C106814zw c106814zw = (C106814zw) c7n1A003;
                    Long l = c106814zw.A00;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        Long l2 = c106814zw.A01;
                        if (l2 != null) {
                            long jLongValue2 = l2.longValue();
                            eventBuilderMarkEventBuilder.annotate("oom_score", jLongValue);
                            eventBuilderMarkEventBuilder.annotate("oom_score_adj", jLongValue2);
                        }
                    }
                    C7N1 c7n1A004 = c1069050j.A00(AnonymousClass502.class);
                    C24750yX.A0C(c7n1A004);
                    AnonymousClass502 anonymousClass502 = (AnonymousClass502) c7n1A004;
                    Long l3 = anonymousClass502.A05;
                    C24750yX.A0B(l3);
                    eventBuilderMarkEventBuilder.annotate("total_bytes_freed", l3.longValue());
                    Long l4 = anonymousClass502.A04;
                    C24750yX.A0B(l4);
                    eventBuilderMarkEventBuilder.annotate("total_alloc_count_bytes", l4.longValue());
                    Long l5 = anonymousClass502.A02;
                    C24750yX.A0B(l5);
                    eventBuilderMarkEventBuilder.annotate("gc_count", l5.longValue());
                    Long l6 = anonymousClass502.A03;
                    C24750yX.A0B(l6);
                    eventBuilderMarkEventBuilder.annotate("gc_time", l6.longValue());
                    Long l7 = anonymousClass502.A00;
                    C24750yX.A0B(l7);
                    eventBuilderMarkEventBuilder.annotate("blocking_gc_count", l7.longValue());
                    Long l8 = anonymousClass502.A01;
                    C24750yX.A0B(l8);
                    eventBuilderMarkEventBuilder.annotate("blocking_gc_time", l8.longValue());
                    C7N1 c7n1A005 = c1069050j.A00(AnonymousClass506.class);
                    C24750yX.A0C(c7n1A005);
                    AnonymousClass506 anonymousClass506 = (AnonymousClass506) c7n1A005;
                    eventBuilderMarkEventBuilder.annotate("java_heap_max_size_kb", anonymousClass506.A01);
                    eventBuilderMarkEventBuilder.annotate("java_heap_allocated_size_kb", anonymousClass506.A00);
                    eventBuilderMarkEventBuilder.annotate("native_heap_size_kb", anonymousClass506.A03);
                    eventBuilderMarkEventBuilder.annotate("native_heap_allocated_size_kb", anonymousClass506.A02);
                    C7N1 c7n1A006 = c1069050j.A00(AnonymousClass508.class);
                    C24750yX.A0C(c7n1A006);
                    AnonymousClass508 anonymousClass508 = (AnonymousClass508) c7n1A006;
                    eventBuilderMarkEventBuilder.annotate("fresco_bitmap_cache_used_kb", anonymousClass508.A01);
                    eventBuilderMarkEventBuilder.annotate("fresco_bitmaps_in_use_kb", anonymousClass508.A02);
                    eventBuilderMarkEventBuilder.annotate("fresco_bitmap_cache_max_size_kb", anonymousClass508.A00);
                    C7N1 c7n1A007 = c1069050j.A00(C50A.class);
                    C24750yX.A0C(c7n1A007);
                    C50A c50a = (C50A) c7n1A007;
                    eventBuilderMarkEventBuilder.annotate("app_process_info_importance", c50a.A00);
                    eventBuilderMarkEventBuilder.annotate("app_process_info_importance_reason_code", c50a.A01);
                    eventBuilderMarkEventBuilder.annotate("app_process_info_last_trim_level", c50a.A02);
                    eventBuilderMarkEventBuilder.annotate("app_process_info_lru", c50a.A03);
                    eventBuilderMarkEventBuilder.annotate("app_process_info_low_memory", c50a.A05);
                    eventBuilderMarkEventBuilder.annotate("app_process_info_threshold_kb", c50a.A04);
                    eventBuilderMarkEventBuilder.report();
                }
            }
        }
    }
}
