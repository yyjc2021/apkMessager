package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m489f = "Reduce.kt", i = {0}, m490l = {151}, m491m = "last", n = {"result"}, s = {"L$0"})
/* renamed from: X.0bD */
/* loaded from: classes.dex */
public final class C13050bD extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC12960b4.A04(this, null);
    }

    public C13050bD(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
    }
}
