package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", m489f = "Transform.kt", i = {0}, m490l = {105, 106}, m491m = "emit", n = {"this"}, s = {"L$0"})
/* renamed from: X.0YT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0YT extends C0M7 {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AnonymousClass180 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YT(AnonymousClass180 anonymousClass180, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = anonymousClass180;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
