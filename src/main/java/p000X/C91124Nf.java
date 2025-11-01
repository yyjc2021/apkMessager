package p000X;

import android.os.SystemClock;
import com.facebook.memorytimeline.MemoryTimeline;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.4Nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C91124Nf implements InterfaceC24070ws {
    public long A00;
    public C19440o4 A01;
    public MemoryTimeline A02;
    public QuickPerformanceLogger A03;
    public EventBuilder A04;

    private void A00(C10470Pv c10470Pv, EventBuilder eventBuilder) {
        long j;
        long j2;
        long jUptimeMillis = SystemClock.uptimeMillis();
        eventBuilder.annotate("uptime_ms_since_process_start", jUptimeMillis - this.A00);
        C19440o4 c19440o4 = this.A01;
        if (c19440o4 != null) {
            synchronized (c19440o4) {
                j = c19440o4.A04;
            }
            if (j > 0) {
                eventBuilder.annotate("uptime_ms_since_first_fg", jUptimeMillis - j);
            }
            synchronized (c19440o4) {
                j2 = c19440o4.A01;
            }
            if (j2 > 0) {
                eventBuilder.annotate("uptime_ms_since_last_fg", jUptimeMillis - j2);
            }
        }
        Iterator itA12 = AnonymousClass001.A12(c10470Pv.A01);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            eventBuilder.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        for (C10460Pt c10460Pt : c10470Pv.A00) {
            C0G0 c0g0 = c10460Pt.A02;
            eventBuilder.annotate(c0g0.A01(":"), c10460Pt.A00);
            long j3 = c10460Pt.A01;
            if (j3 != -1) {
                eventBuilder.annotate(c0g0.A02(":"), j3);
            }
        }
        eventBuilder.report();
    }

    @Override // p000X.InterfaceC24070ws
    public int BAU() {
        return this instanceof C7L1 ? -262177 : -1;
    }

    @Override // p000X.InterfaceC24070ws
    public void C3b(C0QZ c0qz) {
        if (c0qz.mType == EnumC10510Qa.A01) {
            EventBuilder eventBuilderAnnotate = this.A03.markEventBuilder(21364746, "trim").annotate("trim_type", c0qz.mName);
            C10470Pv c10470PvAvP = this.A02.AvP();
            if (c10470PvAvP != null) {
                for (C10460Pt c10460Pt : c10470PvAvP.A00) {
                    C0G0 c0g0 = c10460Pt.A02;
                    eventBuilderAnnotate.annotate(c0g0.A01(":"), Long.toString(c10460Pt.A00));
                    long j = c10460Pt.A01;
                    if (j != -1) {
                        eventBuilderAnnotate.annotate(c0g0.A02(":"), Long.toString(j));
                    }
                }
            }
            eventBuilderAnnotate.report();
        }
    }

    @Override // p000X.InterfaceC24070ws
    public synchronized void CHT(MemoryTimeline memoryTimeline, C10470Pv c10470Pv) {
        boolean z = this instanceof C7L1;
        synchronized (this) {
            if (z) {
                A00(c10470Pv, this.A03.markEventBuilder(21373284, "periodic_info"));
            } else {
                EventBuilder eventBuilder = this.A04;
                if (eventBuilder != null) {
                    A00(c10470Pv, eventBuilder);
                    this.A04 = null;
                }
            }
        }
    }

    @Override // p000X.InterfaceC24070ws
    public synchronized boolean DLO() {
        boolean z = this instanceof C7L1;
        synchronized (this) {
            if (!z) {
                EventBuilder eventBuilderMarkEventBuilder = this.A03.markEventBuilder(21364745, "periodic_info");
                if (!eventBuilderMarkEventBuilder.isSampled()) {
                    eventBuilderMarkEventBuilder.report();
                    return false;
                }
                this.A04 = eventBuilderMarkEventBuilder;
            }
            return true;
        }
    }
}
