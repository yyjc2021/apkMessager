package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import p000X.C18O;

/* loaded from: classes10.dex */
public final class SavedStateHandleController implements AutoCloseable, LifecycleEventObserver {
    public SavedStateHandle handle;
    public boolean isAttached;
    public String key;

    @Override // java.lang.AutoCloseable
    public void close() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C18O.A1K(lifecycleOwner, 0, event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.isAttached = false;
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }
}
