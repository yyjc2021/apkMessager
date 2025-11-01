package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.photos.base.debug.DebugImageTracker;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KFT implements InterfaceC44323Kui {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C111725Lp A03;
    public final /* synthetic */ DebugImageTracker A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public KFT(FbUserSession fbUserSession, C111725Lp c111725Lp, DebugImageTracker debugImageTracker, String str, String str2, int i, long j) {
        this.A04 = debugImageTracker;
        this.A00 = i;
        this.A06 = str;
        this.A02 = fbUserSession;
        this.A03 = c111725Lp;
        this.A05 = str2;
        this.A01 = j;
    }

    @Override // p000X.InterfaceC44323Kui
    public final void DHO(J6W j6w) {
        if (j6w != null) {
            j6w.A04++;
        }
        DebugImageTracker debugImageTracker = this.A04;
        QuickPerformanceLogger quickPerformanceLoggerA00 = DebugImageTracker.A00(debugImageTracker);
        int i = this.A00;
        MarkerEditor markerEditorWithMarker = quickPerformanceLoggerA00.withMarker(42673451, i);
        C24750yX.A0C(markerEditorWithMarker);
        AbstractC41108JcH.A01(j6w, markerEditorWithMarker, this.A06);
        if (j6w != null) {
            j6w.A02 = j6w.A04;
        }
        AbstractC41108JcH.A00(this.A03, markerEditorWithMarker);
        markerEditorWithMarker.annotate("origin", this.A05);
        markerEditorWithMarker.markerEditingCompleted();
        DebugImageTracker.A00(debugImageTracker).markerEnd(42673451, i, (short) 2, this.A01, TimeUnit.MILLISECONDS);
    }
}
