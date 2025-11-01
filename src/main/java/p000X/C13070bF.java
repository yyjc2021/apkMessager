package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m489f = "Reduce.kt", i = {0, 0}, m490l = {179}, m491m = "firstOrNull", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
/* renamed from: X.0bF */
/* loaded from: classes.dex */
public final class C13070bF extends C0M7 {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC12960b4.A01(this, null, null);
    }

    public C13070bF(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
    }
}
