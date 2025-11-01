package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.7vQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169137vQ implements LifecycleEventObserver {
    public C273418w A00;
    public InterfaceC875945w A01;
    public AtomicBoolean A02;
    public AtomicReference A03;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C24750yX.A0G(event, 1);
        int iOrdinal = event.ordinal();
        if (iOrdinal == 3) {
            this.A02.set(true);
        } else if (iOrdinal == 2) {
            this.A02.set(false);
        }
    }
}
