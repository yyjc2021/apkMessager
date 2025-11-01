package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.channels.BufferedChannel", m489f = "BufferedChannel.kt", i = {}, m490l = {759}, m491m = "receiveCatching-JP2dKIU$suspendImpl", n = {}, s = {})
/* renamed from: X.1v8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43211v8 extends C0M7 {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C43121ut this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43211v8(InterfaceC09350Kg interfaceC09350Kg, C43121ut c43121ut) {
        super(interfaceC09350Kg);
        this.this$0 = c43121ut;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objA02 = C43121ut.A02(this, this.this$0);
        return objA02 == C0AY.A02 ? objA02 : new C43241vC(objA02);
    }
}
