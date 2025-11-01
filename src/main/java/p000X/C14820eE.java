package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", m489f = "Limit.kt", i = {}, m490l = {58, 60}, m491m = "emit", n = {}, s = {})
/* renamed from: X.0eE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14820eE extends C0M7 {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AnonymousClass180 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14820eE(AnonymousClass180 anonymousClass180, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = anonymousClass180;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
