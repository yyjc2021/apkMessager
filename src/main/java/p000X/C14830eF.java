package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", m489f = "Limit.kt", i = {0}, m490l = {112}, m491m = "collect", n = {"ownershipMarker"}, s = {"L$0"})
/* renamed from: X.0eF */
/* loaded from: classes.dex */
public final class C14830eF extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C18A this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14830eF(C18A c18a, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = c18a;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
