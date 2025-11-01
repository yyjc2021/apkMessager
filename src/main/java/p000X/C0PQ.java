package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", m489f = "Emitters.kt", i = {0, 0, 1, 2}, m490l = {110, 117, 124}, m491m = "collect", n = {"this", "$this$onCompletion_u24lambda_u242", "e", "sc"}, s = {"L$0", "L$1", "L$0", "L$0"})
/* renamed from: X.0PQ */
/* loaded from: classes.dex */
public final class C0PQ extends C0M7 {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AnonymousClass189 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PQ(AnonymousClass189 anonymousClass189, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = anonymousClass189;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
