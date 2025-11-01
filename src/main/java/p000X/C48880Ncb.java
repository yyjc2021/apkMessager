package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import java.lang.ref.WeakReference;

/* renamed from: X.Ncb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48880Ncb implements LifecycleObserver {
    public WeakReference A00;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void resetCallback() {
        WeakReference weakReference = this.A00;
        if (weakReference.get() != null) {
            ((S8P) weakReference.get()).A04 = null;
        }
    }
}
