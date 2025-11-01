package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.8iV */
/* loaded from: classes5.dex */
public final class C182548iV {
    public ThreadKey A00;
    public final C273418w A01 = C273518x.A00(16494);

    public static final boolean A00(C182548iV c182548iV) {
        return ((QuickPerformanceLogger) c182548iV.A01.A00.get()).isMarkerOn(431691035);
    }

    public final void A01() {
        if (A00(this)) {
            C273418w.A0C(this.A01).markerDrop(431691035);
        }
    }
}
