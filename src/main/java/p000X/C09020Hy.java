package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.AbstractFlow", m489f = "Flow.kt", i = {0}, m490l = {226}, m491m = "collect", n = {"safeCollector"}, s = {"L$0"})
/* renamed from: X.0Hy */
/* loaded from: classes.dex */
public final class C09020Hy extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0MH this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C09020Hy(InterfaceC09350Kg interfaceC09350Kg, C0MH c0mh) {
        super(interfaceC09350Kg);
        this.this$0 = c0mh;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
