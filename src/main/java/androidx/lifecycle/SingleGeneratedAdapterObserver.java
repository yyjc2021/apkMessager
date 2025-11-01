package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class SingleGeneratedAdapterObserver implements LifecycleEventObserver {
    public final GeneratedAdapter generatedAdapter;

    @NeverInline
    public SingleGeneratedAdapterObserver(GeneratedAdapter generatedAdapter) {
        C24750yX.A0G(generatedAdapter, 1);
        this.generatedAdapter = generatedAdapter;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        boolean zA0Q = C24750yX.A0Q(0, lifecycleOwner, event);
        this.generatedAdapter.callMethods(lifecycleOwner, event, false, null);
        this.generatedAdapter.callMethods(lifecycleOwner, event, zA0Q, null);
    }
}
