package p000X;

import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.messenger.platform_logger.mplsyncmonitor.MPLSyncMonitor;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2tM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63122tM {
    public final C273418w A01 = C273518x.A00(16494);
    public final C273418w A00 = C273518x.A00(65750);

    public static final void A04(C30651Ow c30651Ow, C48v c48v, AbstractC63122tM abstractC63122tM, boolean z) {
        Set set = c30651Ow.A04;
        if (set.add(c48v)) {
            Iterator it = c48v.B6U().iterator();
            while (it.hasNext()) {
                MPLTracker.expectPoint(c30651Ow.A01, c30651Ow.A00, (String) it.next(), true);
            }
            for (C55362dh c55362dh : c48v.B8N()) {
                int i = c30651Ow.A01;
                int i2 = c30651Ow.A00;
                String str = c55362dh.A02;
                int i3 = c55362dh.A00;
                MPLTracker.expectQuery(i, i2, str, i3, c55362dh.A01, z ? ((C0Js) abstractC63122tM.A00.A00.get()).now() : 0L);
                String str2 = c55362dh.A03;
                if (str2 != null) {
                    MPLTracker.addStoredProcedureName(i, i2, str, i3, str2);
                }
                Iterator it2 = c48v.BKn().iterator();
                while (it2.hasNext()) {
                    MPLTracker.trackQuery(i, i2, AnonymousClass001.A0h(it2));
                }
                Iterator it3 = c48v.BKo().iterator();
                while (it3.hasNext()) {
                    MPLTracker.trackSyncGroup(i, i2, C18P.A08(it3));
                }
            }
            QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(abstractC63122tM.A01);
            int i4 = c30651Ow.A01;
            int i5 = c30651Ow.A00;
            ArrayList arrayListA1R = AnonymousClass177.A1R(set);
            Iterator it4 = set.iterator();
            while (it4.hasNext()) {
                arrayListA1R.add(((C48v) it4.next()).getTag());
            }
            quickPerformanceLoggerA0C.markerAnnotate(i4, i5, "strategy", C18N.A1b(arrayListA1R, 0));
        }
    }

    @NeverInline
    public static final void A05(C30651Ow c30651Ow, AbstractC63122tM abstractC63122tM, String str, String str2) {
        int i = c30651Ow.A01;
        int i2 = c30651Ow.A00;
        MPLSyncMonitor.syncMonitorStartForegroundTTRC(i, i2, str, str2, false);
        C0M4 c0m4 = abstractC63122tM.A01.A00;
        C18N.A0W(c0m4).markerAnnotate(i, i2, "sync_monitor_query", str);
        C18N.A0W(c0m4).markerAnnotate(i, i2, "sync_monitor_sproc", str2);
    }

    public static final void A06(C30651Ow c30651Ow, String str, long j) {
        C24750yX.A0G(str, 1);
        MPLTracker.recordPoint(c30651Ow.A01, c30651Ow.A00, str, j);
    }

    public final MarkerEditor A07(C30651Ow c30651Ow) {
        MarkerEditor markerEditorWithMarker = C273418w.A0C(this.A01).withMarker(c30651Ow.A01, c30651Ow.A00);
        C24750yX.A0C(markerEditorWithMarker);
        return markerEditorWithMarker;
    }

    public final void A08(C30651Ow c30651Ow, PRELoggingEvent pRELoggingEvent, boolean z) {
        int i = c30651Ow.A01;
        C0M4 c0m4 = this.A01.A00;
        if (((QuickPerformanceLogger) c0m4.get()).isMarkerOn(i)) {
            if (!z) {
                pRELoggingEvent.A02((QuickPerformanceLogger) c0m4.get(), i, c30651Ow.A00);
                return;
            }
            String str = pRELoggingEvent.A01;
            String str2 = pRELoggingEvent.A02;
            String strA0Z = AbstractC10760Rg.A0Z(str, str2);
            Map map = c30651Ow.A03;
            Object obj = map.get(strA0Z);
            if (obj == null) {
                obj = 0;
            }
            int iIntValue = ((Number) obj).intValue() + 1;
            if (iIntValue <= 5) {
                map.put(strA0Z, Integer.valueOf(iIntValue));
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m4.get();
                int i2 = c30651Ow.A00;
                C24750yX.A0G(quickPerformanceLogger, 0);
                MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(i, i2);
                if (markerEditorWithMarker == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                markerEditorWithMarker.point(AbstractC10760Rg.A0e(str, str2, '/', iIntValue), pRELoggingEvent.A00);
                PRELoggingEvent.A00(markerEditorWithMarker, pRELoggingEvent);
                markerEditorWithMarker.markerEditingCompleted();
            }
        }
    }

    @NeverInline
    public final void A09(C30651Ow c30651Ow, String str, long j) {
        boolean z = AbstractC07660Bt.A03;
        int i = c30651Ow.A01;
        if (z) {
            C273418w.A0C(this.A01).markerAnnotate(i, c30651Ow.A00, "activity_recreate_during_splash", true);
        } else {
            MPLTracker.surfaceLeft(i, c30651Ow.A00, j, str);
        }
    }
}
