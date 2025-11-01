package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", m489f = "Merge.kt", i = {}, m490l = {23}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0BJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0BJ extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC17470kT $collector;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C07310Af this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BJ(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17470kT interfaceC17470kT, C07310Af c07310Af) {
        super(2, interfaceC09350Kg);
        this.this$0 = c07310Af;
        this.$collector = interfaceC17470kT;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0BJ c0bj = new C0BJ(interfaceC09350Kg, this.$collector, this.this$0);
        c0bj.L$0 = obj;
        return c0bj;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0BJ) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            C4D0 c4d0 = (C4D0) this.L$0;
            C03G c03g = new C03G();
            C07310Af c07310Af = this.this$0;
            InterfaceC17500kW interfaceC17500kW = ((AbstractC09140Jd) c07310Af).A00;
            C0BK c0bk = new C0BK(c03g, c4d0, this.$collector, c07310Af);
            this.label = 1;
            if (interfaceC17500kW.collect(c0bk, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
