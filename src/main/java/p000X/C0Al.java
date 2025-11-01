package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", m489f = "Share.kt", i = {}, m490l = {210, 214, 215, 221}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0Al, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Al extends C0NU implements Function2 {
    public final /* synthetic */ Object $initialValue;
    public final /* synthetic */ InterfaceC12030Wt $shared;
    public final /* synthetic */ C0KO $started;
    public final /* synthetic */ InterfaceC17500kW $upstream;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Al(Object obj, InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW, InterfaceC12030Wt interfaceC12030Wt, C0KO c0ko) {
        super(2, interfaceC09350Kg);
        this.$started = c0ko;
        this.$upstream = interfaceC17500kW;
        this.$shared = interfaceC12030Wt;
        this.$initialValue = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0KO c0ko = this.$started;
        return new C0Al(this.$initialValue, interfaceC09350Kg, this.$upstream, this.$shared, c0ko);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0Al) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA00;
        InterfaceC17500kW interfaceC17500kW;
        InterfaceC12030Wt interfaceC12030Wt;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C0AX.A01(obj);
                } else if (i != 3 && i != 4) {
                    throw AnonymousClass001.A0N();
                }
            }
            C0AX.A01(obj);
            return C0Es.A00;
        }
        C0AX.A01(obj);
        C0KO c0ko = this.$started;
        if (c0ko == C07320Ag.A00) {
            interfaceC17500kW = this.$upstream;
            interfaceC12030Wt = this.$shared;
            this.label = 1;
            objA00 = interfaceC17500kW.collect(interfaceC12030Wt, this);
            if (objA00 == c0ay) {
                return c0ay;
            }
            return C0Es.A00;
        }
        C0KO c0ko2 = C07320Ag.A01;
        InterfaceC12030Wt interfaceC12030Wt2 = this.$shared;
        if (c0ko != c0ko2) {
            InterfaceC17500kW interfaceC17500kWA01 = AbstractC07440Ax.A01(c0ko.AGv(interfaceC12030Wt2.BGg()));
            C0B0 c0b0 = new C0B0(this.$initialValue, null, this.$upstream, this.$shared);
            this.label = 4;
            objA00 = C0B1.A00(this, c0b0, interfaceC17500kWA01);
            if (objA00 == c0ay) {
            }
            return C0Es.A00;
        }
        C0At c0AtBGg = interfaceC12030Wt2.BGg();
        C12920b0 c12920b0 = new C12920b0(null);
        this.label = 2;
        if (AbstractC12960b4.A00(this, c12920b0, c0AtBGg) == c0ay) {
            return c0ay;
        }
        interfaceC17500kW = this.$upstream;
        interfaceC12030Wt = this.$shared;
        this.label = 3;
        objA00 = interfaceC17500kW.collect(interfaceC12030Wt, this);
        if (objA00 == c0ay) {
        }
        return C0Es.A00;
    }
}
