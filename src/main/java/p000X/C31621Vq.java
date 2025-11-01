package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.1Vq */
/* loaded from: classes2.dex */
public final class C31621Vq extends AbstractC63092tJ {
    public boolean A00;
    public final C273418w A01 = C273318u.A00(67817);

    @Override // p000X.AbstractC63092tJ
    public boolean A0c(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        this.A01.A00.get();
        return false;
    }

    public final void A0d(C140056gy c140056gy, long j, boolean z, boolean z2) {
        if (A0b()) {
            QuickPerformanceLogger quickPerformanceLoggerA04 = AbstractC63092tJ.A04(this);
            Integer num = this.A02;
            if (num == null) {
                throw AnonymousClass001.A0O();
            }
            MarkerEditor markerEditorWithMarker = quickPerformanceLoggerA04.withMarker(num.intValue());
            markerEditorWithMarker.annotate("context_host_surface", c140056gy != null ? c140056gy.A07 : null);
            markerEditorWithMarker.markerEditingCompleted();
            if (!z || z2) {
                A0T("thread_view", j);
            } else {
                A0U("thread_view", j);
            }
            A0N("on_thread_view_drawn_end");
        }
    }
}
