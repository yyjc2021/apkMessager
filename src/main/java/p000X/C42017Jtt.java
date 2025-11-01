package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Jtt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42017Jtt {
    public final QuickPerformanceLogger A00;
    public final AtomicBoolean A01;
    public final AtomicBoolean A02;
    public final AtomicBoolean A03;
    public final C40971Ja0 A04;

    public C42017Jtt(C40971Ja0 c40971Ja0) {
        C24750yX.A0G(c40971Ja0, 1);
        this.A04 = c40971Ja0;
        this.A00 = QuickPerformanceLoggerProvider.getQPLInstance();
        this.A03 = AbstractC36435HSq.A1K(false);
        this.A01 = AbstractC36435HSq.A1K(false);
        this.A02 = AbstractC36435HSq.A1K(false);
    }

    public static final void A00(C42017Jtt c42017Jtt) {
        QuickPerformanceLogger quickPerformanceLogger = c42017Jtt.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(325713921, (short) 3);
        }
    }

    public static final void A01(C42017Jtt c42017Jtt) {
        QuickPerformanceLogger quickPerformanceLogger;
        if (c42017Jtt.A03.get() || (quickPerformanceLogger = c42017Jtt.A00) == null) {
            return;
        }
        quickPerformanceLogger.markerEnd(325720704, (short) 3);
    }

    public static final void A02(C42017Jtt c42017Jtt, String str) {
        QuickPerformanceLogger quickPerformanceLogger = c42017Jtt.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(325713921, str);
        }
    }

    public static final void A03(C42017Jtt c42017Jtt, String str) {
        QuickPerformanceLogger quickPerformanceLogger;
        if (c42017Jtt.A03.get() || (quickPerformanceLogger = c42017Jtt.A00) == null) {
            return;
        }
        quickPerformanceLogger.markerPoint(325720704, str);
    }

    public static final void A04(C42017Jtt c42017Jtt, String str, String str2) {
        QuickPerformanceLogger quickPerformanceLogger = c42017Jtt.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(325713921, str, str2);
        }
    }

    public static final void A05(C42017Jtt c42017Jtt, String str, String str2) {
        QuickPerformanceLogger quickPerformanceLogger;
        if (c42017Jtt.A03.get() || (quickPerformanceLogger = c42017Jtt.A00) == null) {
            return;
        }
        quickPerformanceLogger.markerAnnotate(325720704, str, str2);
    }

    public final void A06() {
        A04(this, "error_message", "empty_response");
        A05(this, "error_message", "empty_response");
        A00(this);
        A01(this);
    }

    public final void A07() {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(325713921);
        }
        A02(this, "query_begin");
        C40971Ja0 c40971Ja0 = this.A04;
        A04(this, "bottom_sheet_session_id", c40971Ja0.A07);
        A04(this, "surface_session_id", c40971Ja0.A0A);
        A04(this, "entry_point", C24750yX.A04(AbstractC41152Jd1.A01(c40971Ja0.A05)));
        A04(this, "sub_entry_point", "");
        if (this.A03.get()) {
            return;
        }
        A03(this, "query_begin");
    }

    public final void A08() {
        if (this.A03.get()) {
            return;
        }
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(325720704);
        }
        C40971Ja0 c40971Ja0 = this.A04;
        A05(this, "bottom_sheet_session_id", c40971Ja0.A07);
        A05(this, "surface_session_id", c40971Ja0.A0A);
        A05(this, "entry_point", C24750yX.A04(AbstractC41152Jd1.A01(c40971Ja0.A05)));
        A05(this, "sub_entry_point", "");
    }
}
