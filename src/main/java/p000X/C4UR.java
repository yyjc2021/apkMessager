package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.4UR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4UR {
    public final C0M4 A00 = C271818c.A00(16494);

    public void A00(Map map) {
        String str;
        String str2;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0G(contextA00, 0);
        C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            C79593mu c79593mu = (C79593mu) itA0u.next();
            C0M4 c0m4 = this.A00;
            C18N.A0V(c0m4).markerStart(769665656);
            QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
            switch (c79593mu.A0C.intValue()) {
                case 1:
                    str = "THREAD_FACTORY";
                    break;
                case 2:
                    str = "LOOPER_THREADS";
                    break;
                default:
                    str = "COMBINED_THREAD_POOL";
                    break;
            }
            quickPerformanceLoggerA0V.markerAnnotate(769665656, "group", str);
            C18N.A0V(c0m4).markerAnnotate(769665656, "task_name", c79593mu.A0G);
            C18N.A0V(c0m4).markerAnnotate(769665656, "executor", c79593mu.A0F);
            QuickPerformanceLogger quickPerformanceLoggerA0V2 = C18N.A0V(c0m4);
            switch (c79593mu.A0D.intValue()) {
                case 1:
                    str2 = "FUTURE_CALLABLE";
                    break;
                case 2:
                    str2 = "FUTURE_RUNNABLE_T";
                    break;
                case 3:
                    str2 = "FUTURE_RUNNABLE";
                    break;
                case 4:
                    str2 = "SCHEDULE_RUNNABLE";
                    break;
                case 5:
                    str2 = "SCHEDULE_CALLABLE";
                    break;
                case 6:
                    str2 = "SCHEDULE_FIXED_RATE";
                    break;
                case 7:
                    str2 = "SCHEDULE_FIXED_DELAY";
                    break;
                default:
                    str2 = "RUNNABLE";
                    break;
            }
            quickPerformanceLoggerA0V2.markerAnnotate(769665656, "runnable_type", str2);
            QuickPerformanceLogger quickPerformanceLoggerA0V3 = C18N.A0V(c0m4);
            EnumC275319x enumC275319x = c79593mu.A0A;
            quickPerformanceLoggerA0V3.markerAnnotate(769665656, "priority", enumC275319x == null ? null : enumC275319x.name());
            C18N.A0V(c0m4).markerAnnotate(769665656, "queued_time_nanos", c79593mu.A07);
            C18N.A0V(c0m4).markerAnnotate(769665656, "execute_time_nanos", c79593mu.A01);
            C18N.A0V(c0m4).markerAnnotate(769665656, "timer_delay_nanos", c79593mu.A09);
            C18N.A0V(c0m4).markerAnnotate(769665656, "cpu_time_ms", c79593mu.A00);
            C18N.A0V(c0m4).markerAnnotate(769665656, "initial_running_size", c79593mu.A04);
            C18N.A0V(c0m4).markerAnnotate(769665656, "initial_ready_queue_size", c79593mu.A03);
            C18N.A0V(c0m4).markerAnnotate(769665656, "initial_executor_queue_size", c79593mu.A02);
            C18N.A0V(c0m4).markerAnnotate(769665656, "initial_timed_queue_size", c79593mu.A06);
            C18N.A0V(c0m4).markerAnnotate(769665656, "initial_thread_count", c79593mu.A05);
            C18N.A0V(c0m4).markerAnnotate(769665656, "task_count", c79593mu.A08);
            QuickPerformanceLogger quickPerformanceLoggerA0V4 = C18N.A0V(c0m4);
            String strA00 = AbstractC50862Ofx.A00(6);
            String str3 = c16390h0A01.A2v;
            C16390h0.A00(str3);
            quickPerformanceLoggerA0V4.markerAnnotate(769665656, strA00, str3);
            C18N.A0V(c0m4).markerEnd(769665656, (short) 2);
        }
    }
}
