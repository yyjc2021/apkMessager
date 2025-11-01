package p000X;

import android.text.TextUtils;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.3oH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80403oH implements InterfaceC93424Zc {
    public boolean A00;
    public final LightweightQuickPerformanceLogger A01;

    public C80403oH(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger) {
        this.A01 = lightweightQuickPerformanceLogger;
    }

    public static EventBuilder A00(C80403oH c80403oH, CharSequence charSequence, String str, String str2, int i) {
        EventBuilder eventBuilderA01 = A01(c80403oH, str, str2, System.currentTimeMillis());
        eventBuilderA01.annotate(AnonymousClass000.A00(42), i);
        eventBuilderA01.annotate("hprof_id", charSequence.toString());
        return eventBuilderA01;
    }

    public static EventBuilder A01(C80403oH c80403oH, String str, String str2, long j) {
        EventBuilder eventBuilderMarkEventBuilder = c80403oH.A01.markEventBuilder(21370350, str);
        eventBuilderMarkEventBuilder.annotate("stage", str2);
        if (j > 0) {
            eventBuilderMarkEventBuilder.annotate("timestamp", j);
        }
        if (c80403oH.A00) {
            eventBuilderMarkEventBuilder.annotate("from_disk", true);
        }
        return eventBuilderMarkEventBuilder;
    }

    public void A02(CharSequence charSequence, String str, String str2, int i, int i2, int i3, int i4, long j) {
        EventBuilder eventBuilderA00 = A00(this, charSequence, str, "compression_failed", i);
        eventBuilderA00.annotate("original_file_size", j);
        eventBuilderA00.annotate(TraceFieldType.CompressionType, i2);
        eventBuilderA00.annotate("compression_level", i3);
        eventBuilderA00.annotate("time_spent_compressing_ms", i4);
        eventBuilderA00.annotate("reason", str2);
        eventBuilderA00.report();
    }

    public void A03(CharSequence charSequence, String str, String str2, long j, long j2) {
        EventBuilder eventBuilderA01 = A01(this, str, "dump_succeeded", j);
        eventBuilderA01.annotate("hprof_id", charSequence.toString());
        eventBuilderA01.annotate("file_size", j2);
        if (!TextUtils.isEmpty(str2)) {
            eventBuilderA01.annotate("asl_session_id", str2);
        }
        eventBuilderA01.report();
    }

    public void A04(CharSequence charSequence, String str, String str2, String str3, int i, int i2, long j) {
        EventBuilder eventBuilderA01 = A01(this, str, "dump_finished", j);
        eventBuilderA01.annotate("result_code", i);
        eventBuilderA01.annotate("hprof_id", charSequence.toString());
        eventBuilderA01.annotate("async_behavior", i2);
        if (!TextUtils.isEmpty(str2)) {
            eventBuilderA01.annotate(AbstractC93724aA.A00(148), str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            eventBuilderA01.annotate("asl_session_id", str3);
        }
        eventBuilderA01.report();
    }

    public void A05(CharSequence charSequence, String str, String str2, String str3, long j) {
        EventBuilder eventBuilderA01 = A01(this, str, "dump_failed", j);
        eventBuilderA01.annotate("hprof_id", charSequence.toString());
        if (str2 != null) {
            eventBuilderA01.annotate("reason", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            eventBuilderA01.annotate("asl_session_id", str3);
        }
        eventBuilderA01.report();
    }

    @Override // p000X.InterfaceC93424Zc
    public void Cqi(String str, String str2, String str3, String str4) {
        EventBuilder eventBuilderA01 = A01(this, str, "dump_declined", System.currentTimeMillis());
        if (str3 != null) {
            eventBuilderA01.annotate("asl_session_id", str3);
        }
        eventBuilderA01.annotate("reason", str4);
        if (str2 != null) {
            eventBuilderA01.annotate("cause_details", str2);
        }
        eventBuilderA01.report();
    }

    @Override // p000X.InterfaceC93424Zc
    public void Cqj(CharSequence charSequence, String str, String str2, String str3) {
        A05(charSequence, str, str3, str2, System.currentTimeMillis());
    }

    @Override // p000X.InterfaceC93424Zc
    public void Cqk(CharSequence charSequence, CharSequence charSequence2, String str, String str2, int i, int i2) {
        A04(charSequence, str, charSequence2.toString(), str2, i, i2, System.currentTimeMillis());
    }

    @Override // p000X.InterfaceC93424Zc
    public void Cql(String str, String str2, String str3) {
        EventBuilder eventBuilderA01 = A01(this, str, "dump_requested", System.currentTimeMillis());
        eventBuilderA01.annotate("asl_session_id", str3);
        if (str2 != null) {
            eventBuilderA01.annotate("cause_details", str2);
        }
        eventBuilderA01.report();
    }

    @Override // p000X.InterfaceC93424Zc
    public void Cqm(CharSequence charSequence, String str, String str2, String str3) {
        EventBuilder eventBuilderA01 = A01(this, str, "dump_started", System.currentTimeMillis());
        eventBuilderA01.annotate("hprof_id", charSequence.toString());
        eventBuilderA01.annotate("asl_session_id", str3);
        if (str2 != null) {
            eventBuilderA01.annotate("cause_details", str2);
        }
        eventBuilderA01.report();
    }

    @Override // p000X.InterfaceC93424Zc
    public void Cqn(CharSequence charSequence, String str, String str2, long j) {
        A03(charSequence, str, str2, System.currentTimeMillis(), j);
    }

    @Override // p000X.InterfaceC93424Zc
    public void Cqy(String str, long j, long j2, long j3, long j4) {
        EventBuilder eventBuilderA01 = A01(this, "OOM", "oom", j);
        if (eventBuilderA01.isSampled()) {
            eventBuilderA01.annotate("asl_session_id", str);
            eventBuilderA01.annotate("free_heap", j2);
            eventBuilderA01.annotate("total_heap", j3);
            eventBuilderA01.annotate("max_heap", j4);
            eventBuilderA01.report();
        }
    }
}
