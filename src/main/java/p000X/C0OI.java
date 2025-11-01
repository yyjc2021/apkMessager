package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", m489f = "Distinct.kt", i = {}, m490l = {73}, m491m = "emit", n = {}, s = {})
/* renamed from: X.0OI */
/* loaded from: classes.dex */
public final class C0OI extends C0M7 {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0BM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OI(InterfaceC09350Kg interfaceC09350Kg, C0BM c0bm) {
        super(interfaceC09350Kg);
        this.this$0 = c0bm;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
