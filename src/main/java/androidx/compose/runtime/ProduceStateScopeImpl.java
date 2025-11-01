package androidx.compose.runtime;

import dalvik.annotation.optimization.NeverInline;
import p000X.C4D0;
import p000X.InterfaceC09530Lf;

/* loaded from: classes6.dex */
public final class ProduceStateScopeImpl implements MutableState, C4D0 {
    public final InterfaceC09530Lf A00;
    public final /* synthetic */ MutableState A01;

    @NeverInline
    public ProduceStateScopeImpl(MutableState mutableState, InterfaceC09530Lf interfaceC09530Lf) {
        this.A01 = mutableState;
        this.A00 = interfaceC09530Lf;
    }

    @Override // androidx.compose.runtime.MutableState
    public void D60(Object obj) {
        this.A01.D60(obj);
    }

    @Override // p000X.C4D0
    public InterfaceC09530Lf getCoroutineContext() {
        return this.A00;
    }

    @Override // androidx.compose.runtime.MutableState, p000X.U7V
    public Object getValue() {
        return this.A01.getValue();
    }
}
