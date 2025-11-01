package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;

/* renamed from: X.GbU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34557GbU implements LifecycleObserver {
    public static F3B A05(F33 f33) {
        return (F3B) f33.A0G.getValue();
    }

    public static F3B A06(F34 f34) {
        return (F3B) f34.A0E.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public abstract void onAttach();

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public abstract void onDetach();
}
