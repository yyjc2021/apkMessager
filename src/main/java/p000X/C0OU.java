package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.SubscribedFlowCollector", m489f = "Share.kt", i = {0, 0}, m490l = {418, 422}, m491m = "onSubscription", n = {"this", "safeCollector"}, s = {"L$0", "L$1"})
/* renamed from: X.0OU */
/* loaded from: classes.dex */
public final class C0OU extends C0M7 {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0BS this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OU(InterfaceC09350Kg interfaceC09350Kg, C0BS c0bs) {
        super(interfaceC09350Kg);
        this.this$0 = c0bs;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A00(this);
    }
}
