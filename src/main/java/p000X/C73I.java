package p000X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;

/* renamed from: X.73I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73I implements LifecycleObserver {
    public Context A00;
    public InterfaceC164817mo A01;
    public C4N1 A02;
    public final LoggingConfiguration A03;
    public final C73F A04;

    public C73I(LoggingConfiguration loggingConfiguration, C73F c73f) {
        this.A03 = loggingConfiguration;
        this.A04 = c73f;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        InterfaceC164817mo interfaceC164817mo = this.A01;
        if (interfaceC164817mo == null || this.A00 == null) {
            return;
        }
        interfaceC164817mo.CoH();
        InterfaceC164817mo interfaceC164817mo2 = this.A01;
        if (interfaceC164817mo2 != null) {
            interfaceC164817mo2.destroy();
        }
        this.A01 = null;
        this.A00 = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
    }
}
