package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC42501to;
import p000X.AbstractC42681u7;
import p000X.AbstractC42901uW;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C24750yX;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;

/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends LifecycleCoroutineScope implements LifecycleEventObserver {
    public final InterfaceC09530Lf coroutineContext;
    public final Lifecycle lifecycle;

    @DebugMetadata(m488c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", m489f = "Lifecycle.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1 */
    public final class C00611 extends C0NU implements Function2 {
        public /* synthetic */ Object L$0;
        public int label;

        public C00611(InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            C00611 c00611 = LifecycleCoroutineScopeImpl.this.new C00611(interfaceC09350Kg);
            c00611.L$0 = obj;
            return c00611;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((C00611) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            C4D0 c4d0 = (C4D0) this.L$0;
            if (LifecycleCoroutineScopeImpl.this.getLifecycle$lifecycle_common().getCurrentState().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
                LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = LifecycleCoroutineScopeImpl.this;
                lifecycleCoroutineScopeImpl.getLifecycle$lifecycle_common().addObserver(lifecycleCoroutineScopeImpl);
            } else {
                AbstractC42901uW.A03(null, c4d0.getCoroutineContext());
            }
            return C0Es.A00;
        }
    }

    public LifecycleCoroutineScopeImpl(Lifecycle lifecycle, InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(interfaceC09530Lf, 2);
        this.lifecycle = lifecycle;
        this.coroutineContext = interfaceC09530Lf;
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            AbstractC42901uW.A03(null, this.coroutineContext);
        }
    }

    @Override // p000X.C4D0
    public InterfaceC09530Lf getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.lifecycle.LifecycleCoroutineScope
    public Lifecycle getLifecycle$lifecycle_common() {
        return this.lifecycle;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (this.lifecycle.getCurrentState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            this.lifecycle.removeObserver(this);
            AbstractC42901uW.A03(null, this.coroutineContext);
        }
    }

    public final void register() {
        AbstractC42681u7.A02(null, AbstractC42501to.A00().A01(), new C00611(null), this, 2);
    }
}
