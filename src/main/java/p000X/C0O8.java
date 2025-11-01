package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1", m489f = "Collect.kt", i = {}, m490l = {46}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0O8 */
/* loaded from: classes.dex */
public final class C0O8 extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC17500kW $this_launchIn;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0O8(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW) {
        super(2, interfaceC09350Kg);
        this.$this_launchIn = interfaceC17500kW;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C0O8(interfaceC09350Kg, this.$this_launchIn);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new C0O8((InterfaceC09350Kg) obj2, this.$this_launchIn).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            InterfaceC17500kW interfaceC17500kW = this.$this_launchIn;
            this.label = 1;
            if (C0B1.A01(this, interfaceC17500kW) == c0ay) {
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
