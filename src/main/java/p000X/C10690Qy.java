package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", m489f = "Delay.kt", i = {}, m490l = {204}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0Qy */
/* loaded from: classes.dex */
public final class C10690Qy extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC17500kW $this_debounceInternal;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10690Qy(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW) {
        super(2, interfaceC09350Kg);
        this.$this_debounceInternal = interfaceC17500kW;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C10690Qy c10690Qy = new C10690Qy(interfaceC09350Kg, this.$this_debounceInternal);
        c10690Qy.L$0 = obj;
        return c10690Qy;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C10690Qy) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            C4KY c4ky = (C4KY) this.L$0;
            InterfaceC17500kW interfaceC17500kW = this.$this_debounceInternal;
            C0R1 c0r1 = new C0R1(c4ky);
            this.label = 1;
            if (interfaceC17500kW.collect(c0r1, this) == c0ay) {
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
