package p000X;

import com.facebook.common.callercontext.ContextChain;
import com.facebook.photos.base.debug.DebugImageTracker;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes8.dex */
public final class KFS implements InterfaceC44323Kui {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ ContextChain A02;
    public final /* synthetic */ DebugImageTracker A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KFS(ContextChain contextChain, DebugImageTracker debugImageTracker, String str, String str2, int i, long j) {
        this.A03 = debugImageTracker;
        this.A00 = i;
        this.A04 = str;
        this.A05 = str2;
        this.A02 = contextChain;
        this.A01 = j;
    }

    @Override // p000X.InterfaceC44323Kui
    public final void DHO(J6W j6w) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = DebugImageTracker.A00(this.A03);
        int i = this.A00;
        MarkerEditor markerEditorWithMarker = quickPerformanceLoggerA00.withMarker(42673451, i);
        markerEditorWithMarker.annotate("instanceId", i);
        String str = this.A04;
        markerEditorWithMarker.annotate("uiCallingClass", str);
        markerEditorWithMarker.annotate("uiEndpoint", this.A05);
        ContextChain contextChain = this.A02;
        if (contextChain != null) {
            markerEditorWithMarker.annotate("uiContextChain", contextChain.toString().split(String.valueOf('/')));
        }
        if (j6w != null) {
            long j = j6w.A00;
            if (j != -1) {
                markerEditorWithMarker.point("firstFetchTime", j);
            }
            markerEditorWithMarker.annotate("firstFetchEndpoint", j6w.A08);
            markerEditorWithMarker.annotate("firstFetchCallingClass", j6w.A06);
            markerEditorWithMarker.annotate("firstFetchContextChain", j6w.A07);
            long j2 = j6w.A03 + 1;
            j6w.A03 = j2;
            markerEditorWithMarker.annotate("timesRequested", j2);
            long j3 = j6w.A01;
            if (j3 != -1) {
                markerEditorWithMarker.annotate("timeSinceLastRequest", this.A01 - j3);
            }
            j6w.A01 = this.A01;
            if (str == null) {
                str = "";
            }
            C24750yX.A0G(str, 0);
            if (contextChain != null) {
                C24750yX.A0G(contextChain.toString(), 0);
            }
        }
        markerEditorWithMarker.markerEditingCompleted();
    }
}
