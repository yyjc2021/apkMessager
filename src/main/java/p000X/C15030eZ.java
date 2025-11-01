package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__LimitKt", m489f = "Limit.kt", i = {0}, m490l = {70}, m491m = "emitAbort$FlowKt__LimitKt", n = {"ownershipMarker"}, s = {"L$0"})
/* renamed from: X.0eZ */
/* loaded from: classes.dex */
public final class C15030eZ extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        AbstractC14770e9.A00(null, null, this, null);
        throw C0RU.createAndThrow();
    }

    public C15030eZ(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
    }
}
