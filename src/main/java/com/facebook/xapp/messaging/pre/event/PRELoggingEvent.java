package com.facebook.xapp.messaging.pre.event;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.MainActivityRecreate;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.StartupMarkerComplete;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionContactLoadEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionError;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionRenderStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.NoteLoadEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxFrameDrawn;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayFrameDrawn;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionFetchRankingScoreEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionFetchRankingScoreStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadSuccess;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.RTCCallStartUpComplete;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallRenderStart;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallViewCreatedStart;
import com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnRecentSectionDataRendered;
import com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnSuggestedSectionDataRendered;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC63192tU;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C08540Fu;
import p000X.C0RU;
import p000X.C1ON;
import p000X.C24750yX;
import p000X.InterfaceC872644c;

/* loaded from: classes2.dex */
public class PRELoggingEvent implements InterfaceC872644c {
    public final long A00;
    public final String A01;
    public final String A02;
    public final Map A03;
    public final Map A04;
    public final Map A05;

    /* JADX WARN: Illegal instructions before constructor call */
    public PRELoggingEvent(String str) {
        C24750yX.A0G(str, 1);
        long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
        C08540Fu c08540FuA0E = C05A.A0E();
        this(str, "", c08540FuA0E, c08540FuA0E, c08540FuA0E, jNow);
    }

    public static final void A00(MarkerEditor markerEditor, PRELoggingEvent pRELoggingEvent) {
        for (Map.Entry entry : pRELoggingEvent.A05.entrySet()) {
            markerEditor.annotate((String) entry.getKey(), (String) entry.getValue());
        }
        Iterator it = pRELoggingEvent.A03.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            markerEditor.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A1U(entryA13.getValue()));
        }
        for (Map.Entry entry2 : pRELoggingEvent.A04.entrySet()) {
            markerEditor.annotate((String) entry2.getKey(), ((Number) entry2.getValue()).intValue());
        }
    }

    @NeverInline
    public static void A01(Exception exc) {
        C1ON.A00().Cjl(CloseConnectionError.A01.A00(exc));
    }

    public final void A02(QuickPerformanceLogger quickPerformanceLogger, int i, int i2) {
        C24750yX.A0G(quickPerformanceLogger, 0);
        MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(i, i2);
        if (markerEditorWithMarker == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        markerEditorWithMarker.point(AbstractC10760Rg.A0Z(this.A01, this.A02), this.A00);
        A00(markerEditorWithMarker, this);
        markerEditorWithMarker.markerEditingCompleted();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return this instanceof PrefetchCloseConnectionStart ? "com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionStart" : this instanceof PrefetchCloseConnectionFetchRankingScoreStart ? "com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionFetchRankingScoreStart" : this instanceof PrefetchCloseConnectionFetchRankingScoreEnd ? "com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionFetchRankingScoreEnd" : this instanceof CloseConnectionContactLoadEnd ? "com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionContactLoadEnd" : this instanceof PrefetchCloseConnectionEnd ? "com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionEnd" : this instanceof ThreadListLoadSuccess ? "com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadSuccess" : this instanceof MainActivityRecreate ? "com.facebook.messaging.analytics.ttrc.surface.appstart.events.MainActivityRecreate" : this instanceof NoteLoadEnd ? "com.facebook.messaging.analytics.ttrc.surface.inbox.event.NoteLoadEnd" : this instanceof OnInboxTrayFrameDrawn ? "com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayFrameDrawn" : this instanceof CloseConnectionRenderStart ? "com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionRenderStart" : this instanceof OnRecentSectionDataRendered ? "com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnRecentSectionDataRendered" : this instanceof OnSuggestedSectionDataRendered ? "com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnSuggestedSectionDataRendered" : this instanceof OnInboxFrameDrawn ? "com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxFrameDrawn" : this instanceof IncomingCallViewCreatedStart ? "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallViewCreatedStart" : this instanceof IncomingCallRenderStart ? "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallRenderStart" : this instanceof RTCCallStartUpComplete ? "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.RTCCallStartUpComplete" : this instanceof StartupMarkerComplete ? "com.facebook.messaging.analytics.ttrc.surface.appstart.events.StartupMarkerComplete" : "com.facebook.xapp.messaging.pre.event.PRELoggingEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        if (this instanceof PrefetchCloseConnectionStart) {
            return PrefetchCloseConnectionStart.A00;
        }
        if (this instanceof PrefetchCloseConnectionFetchRankingScoreStart) {
            return PrefetchCloseConnectionFetchRankingScoreStart.A00;
        }
        if (this instanceof PrefetchCloseConnectionFetchRankingScoreEnd) {
            return PrefetchCloseConnectionFetchRankingScoreEnd.A00;
        }
        if (this instanceof CloseConnectionContactLoadEnd) {
            return CloseConnectionContactLoadEnd.A00;
        }
        if (this instanceof PrefetchCloseConnectionEnd) {
            return PrefetchCloseConnectionEnd.A00;
        }
        if (this instanceof ThreadListLoadSuccess) {
            return ThreadListLoadSuccess.A02;
        }
        if (this instanceof MainActivityRecreate) {
            return MainActivityRecreate.A04;
        }
        if (this instanceof NoteLoadEnd) {
            return NoteLoadEnd.A00;
        }
        if (this instanceof OnInboxTrayFrameDrawn) {
            return OnInboxTrayFrameDrawn.A01;
        }
        if (this instanceof CloseConnectionRenderStart) {
            return CloseConnectionRenderStart.A00;
        }
        if (this instanceof OnRecentSectionDataRendered) {
            return OnRecentSectionDataRendered.A00;
        }
        if (this instanceof OnSuggestedSectionDataRendered) {
            return OnSuggestedSectionDataRendered.A00;
        }
        if (this instanceof OnInboxFrameDrawn) {
            return OnInboxFrameDrawn.A00;
        }
        if (this instanceof IncomingCallViewCreatedStart) {
            return IncomingCallViewCreatedStart.A00;
        }
        if (this instanceof IncomingCallRenderStart) {
            return IncomingCallRenderStart.A00;
        }
        if (this instanceof RTCCallStartUpComplete) {
            return RTCCallStartUpComplete.A01;
        }
        if (this instanceof StartupMarkerComplete) {
            return StartupMarkerComplete.A00;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        sb2.append('\n');
        sb2.append(this.A01);
        sb2.append(this.A02);
        sb.append(sb2.toString());
        Map map = this.A05;
        if (!map.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("\n\t");
            sb3.append(map);
            sb3.append('}');
            sb.append(sb3.toString());
        }
        Map map2 = this.A03;
        if (!map2.isEmpty()) {
            sb.append(AnonymousClass001.A0Z(map2, "\n\t", AnonymousClass001.A0k()));
        }
        Map map3 = this.A04;
        if (!map3.isEmpty()) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("\n\t");
            sb4.append(map3);
            sb.append(sb4.toString());
        }
        return sb.toString();
    }

    public PRELoggingEvent(AbstractC63192tU abstractC63192tU) {
        this(abstractC63192tU.A00, abstractC63192tU.A01, abstractC63192tU.A03, abstractC63192tU.A04, abstractC63192tU.A02, AwakeTimeSinceBootClock.INSTANCE.now());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PRELoggingEvent(String str, String str2) {
        C24750yX.A0G(str, 1);
        long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
        C08540Fu c08540FuA0E = C05A.A0E();
        this(str, str2, c08540FuA0E, c08540FuA0E, c08540FuA0E, jNow);
    }

    public PRELoggingEvent(String str, String str2, Map map, Map map2, Map map3, long j) {
        this.A00 = j;
        this.A01 = str;
        this.A02 = str2;
        this.A04 = map;
        this.A05 = map2;
        this.A03 = map3;
    }
}
