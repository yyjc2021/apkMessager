package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2", m489f = "Merge.kt", i = {0, 0}, m490l = {62}, m491m = "emit", n = {"this", "inner"}, s = {"L$0", "L$1"})
/* renamed from: X.0Ua */
/* loaded from: classes.dex */
public final class C11360Ua extends C0M7 {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0UZ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11360Ua(InterfaceC09350Kg interfaceC09350Kg, C0UZ c0uz) {
        super(interfaceC09350Kg);
        this.this$0 = c0uz;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(this, null);
    }
}
