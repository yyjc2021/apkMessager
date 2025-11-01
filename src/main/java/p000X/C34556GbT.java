package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;

/* renamed from: X.GbT, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34556GbT implements LifecycleObserver {
    public final /* synthetic */ H89 A00;

    public C34556GbT(H89 h89) {
        this.A00 = h89;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        H89 h89 = this.A00;
        h89.A01 = null;
        AbstractC22356AkH.A1W(h89.A00);
        h89.A00 = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        H89 h89 = this.A00;
        h89.A01 = null;
        AbstractC22356AkH.A1W(h89.A00);
        h89.A00 = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        H89 h89 = this.A00;
        h89.A01 = null;
        AbstractC22356AkH.A1W(h89.A00);
        h89.A00 = null;
    }
}
