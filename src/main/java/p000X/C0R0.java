package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", m489f = "Delay.kt", i = {0}, m490l = {236}, m491m = "invokeSuspend", n = {"$this$onFailure_u2dWpGqRn0$iv"}, s = {"L$0"})
/* renamed from: X.0R0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0R0 extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC17470kT $downstream;
    public final /* synthetic */ C03G $lastValue;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0R0(InterfaceC09350Kg interfaceC09350Kg, C03G c03g, InterfaceC17470kT interfaceC17470kT) {
        super(2, interfaceC09350Kg);
        this.$lastValue = c03g;
        this.$downstream = interfaceC17470kT;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0R0 c0r0 = new C0R0(interfaceC09350Kg, this.$lastValue, this.$downstream);
        c0r0.L$0 = obj;
        return c0r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return A00(((C43241vC) obj).A03(), (InterfaceC09350Kg) obj2);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        C03G c03g;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            Object objA03 = ((C43241vC) this.L$0).A03();
            c03g = this.$lastValue;
            boolean z = objA03 instanceof C43251vD;
            if (!z) {
                c03g.element = objA03;
            }
            InterfaceC17470kT interfaceC17470kT = this.$downstream;
            if (z) {
                Throwable thA01 = C43241vC.A01(objA03);
                if (thA01 != null) {
                    throw thA01;
                }
                Object obj2 = c03g.element;
                if (obj2 != null) {
                    if (obj2 == AbstractC07280Ac.A01) {
                        obj2 = null;
                    }
                    this.L$0 = objA03;
                    this.L$1 = c03g;
                    this.label = 1;
                    if (interfaceC17470kT.emit(obj2, this) == c0ay) {
                        return c0ay;
                    }
                }
            }
            return C0Es.A00;
        }
        if (i != 1) {
            throw AnonymousClass001.A0N();
        }
        c03g = (C03G) this.L$1;
        C0AX.A01(obj);
        c03g.element = AbstractC07280Ac.A00;
        return C0Es.A00;
    }

    private final Object A00(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return ((C0R0) create(C43241vC.A02(obj), interfaceC09350Kg)).invokeSuspend(C0Es.A00);
    }
}
