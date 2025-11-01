package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", m489f = "Delay.kt", i = {}, m490l = {204}, m491m = "emit", n = {}, s = {})
/* renamed from: X.0R5 */
/* loaded from: classes.dex */
public final class C0R5 extends C0M7 {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0R1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0R5(InterfaceC09350Kg interfaceC09350Kg, C0R1 c0r1) {
        super(interfaceC09350Kg);
        this.this$0 = c0r1;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
