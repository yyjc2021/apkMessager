package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;

/* renamed from: X.GbS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34555GbS implements LifecycleObserver {
    public final /* synthetic */ C59391TnY A00;

    public C34555GbS(C59391TnY c59391TnY) {
        this.A00 = c59391TnY;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.A00.A01 = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.A00.A01 = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        this.A00.A01 = null;
    }
}
