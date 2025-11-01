package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", m489f = "Delay.kt", i = {}, m490l = {226}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0R6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0R6 extends C0NU implements Function1 {
    public final /* synthetic */ InterfaceC17470kT $downstream;
    public final /* synthetic */ C03G $lastValue;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0R6(InterfaceC09350Kg interfaceC09350Kg, C03G c03g, InterfaceC17470kT interfaceC17470kT) {
        super(1, interfaceC09350Kg);
        this.$downstream = interfaceC17470kT;
        this.$lastValue = c03g;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        return new C0R6(interfaceC09350Kg, this.$lastValue, this.$downstream);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((C0R6) create((InterfaceC09350Kg) obj)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            InterfaceC17470kT interfaceC17470kT = this.$downstream;
            C0AO c0ao = AbstractC07280Ac.A01;
            Object obj2 = this.$lastValue.element;
            if (obj2 == c0ao) {
                obj2 = null;
            }
            this.label = 1;
            if (interfaceC17470kT.emit(obj2, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        this.$lastValue.element = null;
        return C0Es.A00;
    }
}
