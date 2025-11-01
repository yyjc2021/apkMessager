package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class DefaultLifecycleObserverAdapter implements LifecycleEventObserver {
    public final DefaultLifecycleObserver defaultLifecycleObserver;
    public final LifecycleEventObserver lifecycleEventObserver;

    public DefaultLifecycleObserverAdapter(DefaultLifecycleObserver defaultLifecycleObserver, LifecycleEventObserver lifecycleEventObserver) {
        C24750yX.A0G(defaultLifecycleObserver, 1);
        this.defaultLifecycleObserver = defaultLifecycleObserver;
        this.lifecycleEventObserver = lifecycleEventObserver;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C24750yX.A0G(lifecycleOwner, 0);
        C24750yX.A0G(event, 1);
        switch (event.ordinal()) {
            case 0:
                this.defaultLifecycleObserver.onCreate(lifecycleOwner);
                break;
            case 1:
                this.defaultLifecycleObserver.onStart(lifecycleOwner);
                break;
            case 2:
                this.defaultLifecycleObserver.onResume(lifecycleOwner);
                break;
            case 3:
                this.defaultLifecycleObserver.onPause(lifecycleOwner);
                break;
            case 4:
                this.defaultLifecycleObserver.onStop(lifecycleOwner);
                break;
            case 5:
                this.defaultLifecycleObserver.onDestroy(lifecycleOwner);
                break;
            case 6:
                throw AnonymousClass001.A0L("ON_ANY must not been send by anybody");
            default:
                throw C18N.A16();
        }
        LifecycleEventObserver lifecycleEventObserver = this.lifecycleEventObserver;
        if (lifecycleEventObserver != null) {
            lifecycleEventObserver.onStateChanged(lifecycleOwner, event);
        }
    }
}
