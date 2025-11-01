package p000X;

import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaSelected;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewFragmentViewCreated;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewerPlayError;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewerPlayStarted;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;

/* renamed from: X.KHt */
/* loaded from: classes8.dex */
public final class C42701KHt implements InterfaceC30531Og {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    @NeverInline
    public C42701KHt() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        int iA06;
        int i;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        long j;
        TimeUnit timeUnit;
        short s;
        OnMediaViewerPlayStarted onMediaViewerPlayStarted;
        C24750yX.A0I(interfaceC872644c, str);
        switch (str.hashCode()) {
            case -303709190:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewerPlayError")) {
                    OnMediaViewerPlayError onMediaViewerPlayError = (OnMediaViewerPlayError) interfaceC872644c;
                    C24750yX.A0G(onMediaViewerPlayError, 0);
                    iA06 = C18P.A06(onMediaViewerPlayError.A00);
                    i = 5516772;
                    C273418w.A0C(this.A00).markerPoint(5516772, iA06, ((PRELoggingEvent) onMediaViewerPlayError).A01);
                    C273418w.A0C(this.A00).markerAnnotate(5516772, iA06, "player", onMediaViewerPlayError.A03);
                    C273418w.A0C(this.A00).markerAnnotate(5516772, iA06, TraceFieldType.ErrorCode, onMediaViewerPlayError.A01);
                    C273418w.A0C(this.A00).markerAnnotate(5516772, iA06, "error_message", onMediaViewerPlayError.A02);
                    quickPerformanceLoggerA0C = C273418w.A0C(this.A00);
                    j = ((PRELoggingEvent) onMediaViewerPlayError).A00;
                    timeUnit = TimeUnit.MILLISECONDS;
                    s = 3;
                    quickPerformanceLoggerA0C.markerEnd(i, iA06, s, j, timeUnit);
                    return;
                }
                throw AbstractC10760Rg.A04("Internal error, event not handled by this handler: ", str);
            case -224952845:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewerPlayStarted")) {
                    OnMediaViewerPlayStarted onMediaViewerPlayStarted2 = (OnMediaViewerPlayStarted) interfaceC872644c;
                    C24750yX.A0G(onMediaViewerPlayStarted2, 0);
                    iA06 = C18P.A06(onMediaViewerPlayStarted2.A00);
                    i = 5516772;
                    C273418w.A0C(this.A00).markerPoint(5516772, iA06, ((PRELoggingEvent) onMediaViewerPlayStarted2).A01);
                    C273418w.A0C(this.A00).markerAnnotate(5516772, iA06, "player", onMediaViewerPlayStarted2.A01);
                    onMediaViewerPlayStarted = onMediaViewerPlayStarted2;
                    quickPerformanceLoggerA0C = C273418w.A0C(this.A00);
                    j = ((PRELoggingEvent) onMediaViewerPlayStarted).A00;
                    timeUnit = TimeUnit.MILLISECONDS;
                    s = 2;
                    quickPerformanceLoggerA0C.markerEnd(i, iA06, s, j, timeUnit);
                    return;
                }
                throw AbstractC10760Rg.A04("Internal error, event not handled by this handler: ", str);
            case -171202845:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaSelected")) {
                    OnMediaSelected onMediaSelected = (OnMediaSelected) interfaceC872644c;
                    C24750yX.A0G(onMediaSelected, 0);
                    int iA062 = C18P.A06(onMediaSelected.A02);
                    QuickPerformanceLogger quickPerformanceLoggerA0C2 = C273418w.A0C(this.A00);
                    long j2 = ((PRELoggingEvent) onMediaSelected).A00;
                    TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                    quickPerformanceLoggerA0C2.markerStart(5516772, iA062, j2, timeUnit2);
                    C273418w.A0C(this.A00).markerPoint(5516772, iA062, ((PRELoggingEvent) onMediaSelected).A01, j2, timeUnit2);
                    C273418w.A0C(this.A00).markerAnnotate(5516772, iA062, "origin", onMediaSelected.A03);
                    C273418w.A0C(this.A00).markerAnnotate(5516772, iA062, "thread_type", onMediaSelected.A00.toString());
                    C273418w.A0C(this.A00).markerAnnotate(5516772, iA062, "media_type", onMediaSelected.A01.toString());
                    return;
                }
                throw AbstractC10760Rg.A04("Internal error, event not handled by this handler: ", str);
            case 1667590118:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewFragmentViewCreated")) {
                    OnMediaViewFragmentViewCreated onMediaViewFragmentViewCreated = (OnMediaViewFragmentViewCreated) interfaceC872644c;
                    C24750yX.A0G(onMediaViewFragmentViewCreated, 0);
                    iA06 = C18P.A06(onMediaViewFragmentViewCreated.A01);
                    i = 5516772;
                    C273418w.A0C(this.A00).markerPoint(5516772, iA06, ((PRELoggingEvent) onMediaViewFragmentViewCreated).A01);
                    C5VO c5vo = onMediaViewFragmentViewCreated.A00;
                    if (c5vo != C5VO.A0I) {
                        onMediaViewerPlayStarted = onMediaViewFragmentViewCreated;
                        if (c5vo == C5VO.A07) {
                            return;
                        }
                        quickPerformanceLoggerA0C = C273418w.A0C(this.A00);
                        j = ((PRELoggingEvent) onMediaViewerPlayStarted).A00;
                        timeUnit = TimeUnit.MILLISECONDS;
                        s = 2;
                        quickPerformanceLoggerA0C.markerEnd(i, iA06, s, j, timeUnit);
                        return;
                    }
                    return;
                }
                throw AbstractC10760Rg.A04("Internal error, event not handled by this handler: ", str);
            default:
                throw AbstractC10760Rg.A04("Internal error, event not handled by this handler: ", str);
        }
    }
}
