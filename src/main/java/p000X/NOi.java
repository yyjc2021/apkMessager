package p000X;

import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes9.dex */
public final class NOi {
    public int A00;
    public boolean A01;
    public final QuickPerformanceLogger A02;
    public final C118925iq A03;

    public NOi() {
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        this.A02 = qPLInstance == null ? QuickPerformanceLoggerProvider.A01 : qPLInstance;
        this.A03 = new C118925iq(5);
    }

    public static final void A00(NOi nOi, int i) {
        if (nOi.A01) {
            QuickPerformanceLogger quickPerformanceLogger = nOi.A02;
            quickPerformanceLogger.markerPoint(716779562, "QpFetchInterstitialsQpl_clear_points_counter");
            nOi.A03.A01();
            quickPerformanceLogger.markerEnd(716779562, i, (short) 2);
            nOi.A01 = false;
        }
    }

    public static final void A01(NOi nOi, ImmutableList immutableList, String str, int i) {
        C24750yX.A0G(immutableList, 1);
        MarkerEditor markerEditorWithMarker = nOi.A02.withMarker(716779562, i);
        C24750yX.A0F(markerEditorWithMarker);
        markerEditorWithMarker.annotate("nux_ids_requested", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, immutableList, null));
        markerEditorWithMarker.point(C118925iq.A00(nOi.A03, str, false, false));
        markerEditorWithMarker.markerEditingCompleted();
    }

    public static final void A02(NOi nOi, String str, int i) {
        C24750yX.A0G(str, 0);
        if (nOi.A01) {
            QuickPerformanceLogger quickPerformanceLogger = nOi.A02;
            quickPerformanceLogger.markerPoint(716779562, "QpFetchInterstitialsQpl_clear_points_counter");
            nOi.A03.A01();
            quickPerformanceLogger.markerAnnotate(716779562, "failure_reason", str);
            quickPerformanceLogger.markerEnd(716779562, i, (short) 3);
            nOi.A01 = false;
        }
    }

    public static final void A03(NOi nOi, String str, int i) {
        C24750yX.A0G(str, 0);
        if (nOi.A01) {
            return;
        }
        if (i != nOi.A00) {
            nOi.A00 = i;
        }
        QuickPerformanceLogger quickPerformanceLogger = nOi.A02;
        quickPerformanceLogger.markerStart(716779562, i, false);
        quickPerformanceLogger.markerAnnotate(716779562, Property.SYMBOL_Z_ORDER_SOURCE, str);
        nOi.A01 = true;
    }

    public static final void A04(NOi nOi, String str, int i) {
        MarkerEditor markerEditorWithMarker = nOi.A02.withMarker(716779562, i);
        C24750yX.A0F(markerEditorWithMarker);
        markerEditorWithMarker.point(C118925iq.A00(nOi.A03, str, false, true));
        markerEditorWithMarker.markerEditingCompleted();
    }
}
