package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.SharedFlowImpl", m489f = "SharedFlow.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, m490l = {387, 394, 397}, m491m = "collect$suspendImpl", n = {"$this", "collector", "slot", "$this", "collector", "slot", "collectorJob", "$this", "collector", "slot", "collectorJob"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* renamed from: X.0BZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0BZ extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C07370Ao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BZ(InterfaceC09350Kg interfaceC09350Kg, C07370Ao c07370Ao) {
        super(interfaceC09350Kg);
        this.this$0 = c07370Ao;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C07370Ao.A03(this, null, this.this$0);
    }
}
