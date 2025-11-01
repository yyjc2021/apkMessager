package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", m489f = "Share.kt", i = {}, m490l = {223}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0B0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0B0 extends C0NU implements Function2 {
    public final /* synthetic */ Object $initialValue;
    public final /* synthetic */ InterfaceC12030Wt $shared;
    public final /* synthetic */ InterfaceC17500kW $upstream;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B0(Object obj, InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW, InterfaceC12030Wt interfaceC12030Wt) {
        super(2, interfaceC09350Kg);
        this.$upstream = interfaceC17500kW;
        this.$shared = interfaceC12030Wt;
        this.$initialValue = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0B0 c0b0 = new C0B0(this.$initialValue, interfaceC09350Kg, this.$upstream, this.$shared);
        c0b0.L$0 = obj;
        return c0b0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0B0) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            int iOrdinal = ((EnumC07490Bc) this.L$0).ordinal();
            if (iOrdinal == 0) {
                InterfaceC17500kW interfaceC17500kW = this.$upstream;
                InterfaceC12030Wt interfaceC12030Wt = this.$shared;
                this.label = 1;
                if (interfaceC17500kW.collect(interfaceC12030Wt, this) == c0ay) {
                    return c0ay;
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new C0zg();
                }
                Object obj2 = this.$initialValue;
                C0AO c0ao = C0Am.A00;
                InterfaceC12030Wt interfaceC12030Wt2 = this.$shared;
                if (obj2 == c0ao) {
                    interfaceC12030Wt2.Cs4();
                } else {
                    interfaceC12030Wt2.DG3(obj2);
                }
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
