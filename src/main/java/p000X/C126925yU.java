package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.selects.SelectImplementation", m489f = "Select.kt", i = {0}, m490l = {453, 456}, m491m = "doSelectSuspend", n = {"this"}, s = {"L$0"})
/* renamed from: X.5yU */
/* loaded from: classes4.dex */
public final class C126925yU extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1vB this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C126925yU(InterfaceC09350Kg interfaceC09350Kg, C1vB c1vB) {
        super(interfaceC09350Kg);
        this.this$0 = c1vB;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C1vB.A02(this, this.this$0);
    }
}
