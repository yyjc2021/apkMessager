package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.JtW */
/* loaded from: classes8.dex */
public final class C42000JtW {
    public String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final C0K4 A05;
    public final C41310Jfa A06;

    public C42000JtW(String str, String str2, String str3, String str4) {
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A01 = str4;
        this.A05 = AnonymousClass016.A01(C43573Khe.A00);
        C41310Jfa c41310Jfa = C41310Jfa.A00;
        C24750yX.A0C(c41310Jfa);
        this.A06 = c41310Jfa;
    }

    public static QuickPerformanceLogger A00(C42000JtW c42000JtW) {
        return (QuickPerformanceLogger) c42000JtW.A05.getValue();
    }

    public static final void A01(C42000JtW c42000JtW, String str, String str2) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(c42000JtW);
        if (str2 == null) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        quickPerformanceLoggerA00.markerAnnotate(325715839, str, str2);
    }

    private final void A02(String str, String str2) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        if (str2 == null) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        quickPerformanceLoggerA00.markerAnnotate(325726718, str, str2);
    }

    private final void A03(String str, String str2) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        if (str2 == null) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        quickPerformanceLoggerA00.markerAnnotate(325724260, str, str2);
    }

    public final void A04() {
        C0K4 c0k4 = this.A05;
        AbstractC36435HSq.A0y(c0k4).markerStart(325726718);
        AbstractC36435HSq.A0y(c0k4).markerPoint(325726718, "query_begin");
        A02("entry_point", this.A02);
        A02("surface_session_id", this.A04);
        A02("bottom_sheet_session_id", this.A01);
    }

    public final void A05() {
        A00(this).markerStart(325724260);
        A08("query_begin");
        A03("entry_point", this.A02);
        A03("surface_session_id", this.A04);
        A03("bottom_sheet_session_id", this.A01);
    }

    public final void A06(String str) {
        if (str != null) {
            C0K4 c0k4 = this.A05;
            AbstractC36435HSq.A0y(c0k4).markerAnnotate(325715894, "error_message", str);
            AbstractC36435HSq.A0y(c0k4).markerAnnotate(325725822, "error_message", str);
            AbstractC36435HSq.A0y(c0k4).markerAnnotate(325715839, "error_message", str);
            AbstractC36435HSq.A0y(c0k4).markerAnnotate(325724260, "error_message", str);
        }
        C0K4 c0k42 = this.A05;
        AbstractC36435HSq.A0y(c0k42).markerEnd(325715894, (short) 3);
        AbstractC36441HSw.A0n(c0k42, (short) 3);
        this.A00 = null;
    }

    public final void A07(String str) {
        C0K4 c0k4 = this.A05;
        AbstractC36435HSq.A0y(c0k4).markerPoint(325715839, "rendered");
        AbstractC36435HSq.A0y(c0k4).markerEnd(325715839, (short) 2);
        String str2 = this.A00;
        if (str2 != null && str2.equals(str)) {
            AbstractC36435HSq.A0y(c0k4).markerPoint(325715894, "rendered");
            AbstractC36435HSq.A0y(c0k4).markerEnd(325715894, (short) 2);
        }
        this.A00 = null;
    }

    public final void A08(String str) {
        A00(this).markerPoint(325724260, str);
    }

    public final void A09(String str, String str2) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        if (str2 == null) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        quickPerformanceLoggerA00.markerAnnotate(325715894, str, str2);
    }

    public final void A0A(String str, String str2, int i) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        if (str2 == null) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        quickPerformanceLoggerA00.markerAnnotate(325725822, i, str, str2);
    }

    public final void A0B(boolean z, String str) {
        this.A00 = str;
        A09("is_personalized", String.valueOf(z));
        C0K4 c0k4 = this.A05;
        AbstractC36435HSq.A0y(c0k4).markerPoint(325715894, "query_end");
        AbstractC36435HSq.A0y(c0k4).markerPoint(325715839, "query_end");
    }
}
