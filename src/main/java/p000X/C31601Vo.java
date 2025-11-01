package p000X;

import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.1Vo */
/* loaded from: classes2.dex */
public final class C31601Vo extends AbstractC63092tJ {
    public boolean A01;
    public final C273418w A06 = C273318u.A00(67523);
    public final C273418w A04 = C273518x.A00(67665);
    public final C273418w A03 = C273518x.A00(67769);
    public final C273418w A02 = C273518x.A00(67767);
    public final C273418w A05 = C273518x.A00(67031);
    public final C49m A07 = new C62462sG(this, 3);
    public String A00 = "";

    @Override // p000X.AbstractC63092tJ
    public void A0F(String str) {
        C24750yX.A0G(str, 0);
        if (AbstractC18130li.A0Q(this.A00)) {
            this.A00 = str;
        }
        A07();
    }

    public final void A0d(C140056gy c140056gy, long j, boolean z, boolean z2) {
        if (A0b()) {
            QuickPerformanceLogger quickPerformanceLoggerA04 = AbstractC63092tJ.A04(this);
            Integer num = super.A02;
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
