package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", m489f = "Combine.kt", i = {}, m490l = {29, 30}, m491m = "emit", n = {}, s = {})
/* renamed from: X.0BT */
/* loaded from: classes.dex */
public final class C0BT extends C0M7 {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0BO this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BT(InterfaceC09350Kg interfaceC09350Kg, C0BO c0bo) {
        super(interfaceC09350Kg);
        this.this$0 = c0bo;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
