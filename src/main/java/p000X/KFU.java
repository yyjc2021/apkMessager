package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.photos.base.debug.DebugImageTracker;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KFU implements InterfaceC44323Kui {

    /* renamed from: $t */
    public final int f2409$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public KFU(FbUserSession fbUserSession, C111725Lp c111725Lp, DebugImageTracker debugImageTracker, String str, int i, int i2, long j) {
        this.f2409$t = i2;
        this.A04 = debugImageTracker;
        this.A00 = i;
        this.A05 = str;
        this.A03 = fbUserSession;
        this.A02 = c111725Lp;
        this.A01 = j;
    }

    @Override // p000X.InterfaceC44323Kui
    public final void DHO(J6W j6w) {
        int i = this.f2409$t;
        DebugImageTracker debugImageTracker = (DebugImageTracker) this.A04;
        QuickPerformanceLogger quickPerformanceLoggerA00 = DebugImageTracker.A00(debugImageTracker);
        int i2 = this.A00;
        MarkerEditor markerEditorWithMarker = quickPerformanceLoggerA00.withMarker(42673451, i2);
        C24750yX.A0C(markerEditorWithMarker);
        AbstractC41108JcH.A01(j6w, markerEditorWithMarker, this.A05);
        AbstractC41108JcH.A00((C111725Lp) this.A02, markerEditorWithMarker);
        markerEditorWithMarker.markerEditingCompleted();
        DebugImageTracker.A00(debugImageTracker).markerEnd(42673451, i2, i != 0 ? (short) 3 : (short) 4, this.A01, TimeUnit.MILLISECONDS);
    }
}
