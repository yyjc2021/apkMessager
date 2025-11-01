package androidx.lifecycle;

import p000X.AbstractC42441ti;
import p000X.AbstractC42501to;
import p000X.C24750yX;

/* loaded from: classes.dex */
public abstract class LifecycleKt {
    public static final LifecycleCoroutineScope getCoroutineScope(Lifecycle lifecycle) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        C24750yX.A0G(lifecycle, 0);
        do {
            LifecycleCoroutineScope lifecycleCoroutineScope = (LifecycleCoroutineScope) lifecycle.internalScopeRef.base.get();
            if (lifecycleCoroutineScope != null) {
                return lifecycleCoroutineScope;
            }
            lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(lifecycle, AbstractC42441ti.A00().plus(AbstractC42501to.A00().A01()));
        } while (!AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(lifecycle.internalScopeRef.base, null, lifecycleCoroutineScopeImpl));
        lifecycleCoroutineScopeImpl.register();
        return lifecycleCoroutineScopeImpl;
    }
}
