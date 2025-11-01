package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class SavedStateHandleAttacher implements LifecycleEventObserver {
    public final SavedStateHandlesProvider provider;

    public SavedStateHandleAttacher(SavedStateHandlesProvider savedStateHandlesProvider) {
        this.provider = savedStateHandlesProvider;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C24750yX.A0G(lifecycleOwner, 0);
        C24750yX.A0G(event, 1);
        if (event != Lifecycle.Event.ON_CREATE) {
            throw C18P.A0d(event, "Next event must be ON_CREATE, it was ", AnonymousClass001.A0k());
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
        this.provider.performRestore();
    }
}
