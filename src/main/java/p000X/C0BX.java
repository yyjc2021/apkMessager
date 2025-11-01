package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", m489f = "Merge.kt", i = {}, m490l = {30}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0BX */
/* loaded from: classes.dex */
public final class C0BX extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC17470kT $collector;
    public final /* synthetic */ Object $value;
    public int label;
    public final /* synthetic */ C07310Af this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BX(Object obj, InterfaceC09350Kg interfaceC09350Kg, InterfaceC17470kT interfaceC17470kT, C07310Af c07310Af) {
        super(2, interfaceC09350Kg);
        this.this$0 = c07310Af;
        this.$collector = interfaceC17470kT;
        this.$value = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C07310Af c07310Af = this.this$0;
        return new C0BX(this.$value, interfaceC09350Kg, this.$collector, c07310Af);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0BX) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            Function3 function3 = this.this$0.A00;
            InterfaceC17470kT interfaceC17470kT = this.$collector;
            Object obj2 = this.$value;
            this.label = 1;
            if (function3.invoke(interfaceC17470kT, obj2, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
        }
        return C0Es.A00;
    }
}
