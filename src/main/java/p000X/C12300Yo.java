package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1", m489f = "Transform.kt", i = {0, 0, 0}, m490l = {110, 111}, m491m = "collect", n = {"this", "$this$runningFold_u24lambda_u249", "accumulator"}, s = {"L$0", "L$1", "L$2"})
/* renamed from: X.0Yo */
/* loaded from: classes.dex */
public final class C12300Yo extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0Yb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12300Yo(InterfaceC09350Kg interfaceC09350Kg, C0Yb c0Yb) {
        super(interfaceC09350Kg);
        this.this$0 = c0Yb;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
