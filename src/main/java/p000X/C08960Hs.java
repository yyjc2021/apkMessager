package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.CallbackFlowBuilder", m489f = "Builders.kt", i = {0}, m490l = {330}, m491m = "collectTo", n = {"scope"}, s = {"L$0"})
/* renamed from: X.0Hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08960Hs extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0G7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08960Hs(InterfaceC09350Kg interfaceC09350Kg, C0G7 c0g7) {
        super(interfaceC09350Kg);
        this.this$0 = c0g7;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A05(null, this);
    }
}
