package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", m489f = "Errors.kt", i = {0}, m490l = {152}, m491m = "catchImpl", n = {"fromDownstream"}, s = {"L$0"})
/* renamed from: X.0OF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0OF extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C0OE.A00(this, null, null);
    }

    public C0OF(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
    }
}
