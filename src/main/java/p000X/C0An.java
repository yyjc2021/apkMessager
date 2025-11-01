package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", m489f = "ChannelFlow.kt", i = {}, m490l = {119}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0An, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0An extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC17470kT $collector;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AbstractC09230Jo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0An(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17470kT interfaceC17470kT, AbstractC09230Jo abstractC09230Jo) {
        super(2, interfaceC09350Kg);
        this.$collector = interfaceC17470kT;
        this.this$0 = abstractC09230Jo;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0An c0An = new C0An(interfaceC09350Kg, this.$collector, this.this$0);
        c0An.L$0 = obj;
        return c0An;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0An) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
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
            InterfaceC17470kT interfaceC17470kT = this.$collector;
            C4CZ c4czA07 = this.this$0.A07(c4d0);
            this.label = 1;
            if (A00(this, c4czA07, interfaceC17470kT) == c0ay) {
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

    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, C4CZ c4cz, InterfaceC17470kT interfaceC17470kT) {
        return AbstractC07450Ay.A00(interfaceC09350Kg, c4cz, interfaceC17470kT);
    }
}
