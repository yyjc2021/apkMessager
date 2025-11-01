package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", m489f = "Emitters.kt", i = {0, 0, 0}, m490l = {112, 116}, m491m = "collect", n = {"this", "$this$onStart_u24lambda_u241", "safeCollector"}, s = {"L$0", "L$1", "L$2"})
/* renamed from: X.0PR */
/* loaded from: classes.dex */
public final class C0PR extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AnonymousClass189 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PR(AnonymousClass189 anonymousClass189, InterfaceC09350Kg interfaceC09350Kg) {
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
