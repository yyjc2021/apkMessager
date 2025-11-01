package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.SubscribedSharedFlow", m489f = "Share.kt", i = {}, m490l = {408}, m491m = "collect", n = {}, s = {})
/* renamed from: X.0OT */
/* loaded from: classes.dex */
public final class C0OT extends C0M7 {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0OS this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OT(InterfaceC09350Kg interfaceC09350Kg, C0OS c0os) {
        super(interfaceC09350Kg);
        this.this$0 = c0os;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
