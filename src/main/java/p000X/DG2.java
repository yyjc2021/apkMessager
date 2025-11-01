package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DG2 implements InterfaceC161697hX {
    public final /* synthetic */ Function1 A00;

    public DG2(Function1 function1) {
        this.A00 = function1;
    }

    @Override // p000X.InterfaceC161697hX
    public final void BpE(float f) {
        this.A00.invoke(Float.valueOf(f));
    }
}
