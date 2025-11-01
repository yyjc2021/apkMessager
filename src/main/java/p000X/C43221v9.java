package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.channels.BufferedChannel", m489f = "BufferedChannel.kt", i = {0, 0, 0, 0}, m490l = {3117}, m491m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk", n = {"this", "segment", "index", "r"}, s = {"L$0", "L$1", "I$0", "J$0"})
/* renamed from: X.1v9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43221v9 extends C0M7 {
    public int I$0;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C43121ut this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43221v9(InterfaceC09350Kg interfaceC09350Kg, C43121ut c43121ut) {
        super(interfaceC09350Kg);
        this.this$0 = c43121ut;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objA03 = C43121ut.A03(this, this.this$0, null, 0, 0L);
        return objA03 == C0AY.A02 ? objA03 : new C43241vC(objA03);
    }
}
