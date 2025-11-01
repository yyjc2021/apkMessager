package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", m489f = "Merge.kt", i = {0, 0}, m490l = {26}, m491m = "emit", n = {"this", "value"}, s = {"L$0", "L$1"})
/* renamed from: X.0BW */
/* loaded from: classes.dex */
public final class C0BW extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0BK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BW(InterfaceC09350Kg interfaceC09350Kg, C0BK c0bk) {
        super(interfaceC09350Kg);
        this.this$0 = c0bk;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
