package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", m489f = "Errors.kt", i = {0}, m490l = {154}, m491m = "emit", n = {"this"}, s = {"L$0"})
/* renamed from: X.0OH */
/* loaded from: classes.dex */
public final class C0OH extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0OG this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OH(InterfaceC09350Kg interfaceC09350Kg, C0OG c0og) {
        super(interfaceC09350Kg);
        this.this$0 = c0og;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
