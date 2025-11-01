package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.20P, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C20P extends Lifecycle implements LifecycleOwner {
    public LifecycleOwner A00;
    public final Set A03 = new HashSet();
    public Lifecycle.State A01 = Lifecycle.State.RESUMED;
    public final Lifecycle A02 = this;

    public C20P(LifecycleOwner lifecycleOwner) {
        this.A00 = lifecycleOwner;
    }

    public final synchronized void A00(LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        if (C24750yX.areEqual(lifecycleOwner, this)) {
            throw AnonymousClass001.A0L("Cannot set a LifecycleOwnerWrapper as its own delegate");
        }
        LifecycleOwner lifecycleOwner2 = this.A00;
        if (lifecycleOwner != lifecycleOwner2) {
            if (lifecycleOwner2 != null) {
                Iterator it = this.A03.iterator();
                while (it.hasNext()) {
                    lifecycleOwner2.getLifecycle().removeObserver((LifecycleObserver) it.next());
                }
            }
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                Iterator it2 = this.A03.iterator();
                while (it2.hasNext()) {
                    lifecycle.addObserver((LifecycleObserver) it2.next());
                }
            }
            LifecycleOwner lifecycleOwner3 = this.A00;
            if (lifecycleOwner3 != null && lifecycleOwner == null) {
                this.A01 = lifecycleOwner3.getLifecycle().getCurrentState();
            }
            this.A00 = lifecycleOwner;
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    public synchronized void addObserver(LifecycleObserver lifecycleObserver) {
        Lifecycle lifecycle;
        C24750yX.A0G(lifecycleObserver, 0);
        this.A03.add(lifecycleObserver);
        LifecycleOwner lifecycleOwner = this.A00;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(lifecycleObserver);
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    public synchronized Lifecycle.State getCurrentState() {
        Lifecycle.State currentState;
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.A00;
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null || (currentState = lifecycle.getCurrentState()) == null) {
            currentState = this.A01;
        }
        return currentState;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.A02;
    }

    @Override // androidx.lifecycle.Lifecycle
    public synchronized void removeObserver(LifecycleObserver lifecycleObserver) {
        Lifecycle lifecycle;
        C24750yX.A0G(lifecycleObserver, 0);
        LifecycleOwner lifecycleOwner = this.A00;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(lifecycleObserver);
        }
        this.A03.remove(lifecycleObserver);
    }
}
