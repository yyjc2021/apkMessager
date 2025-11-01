package p000X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.0BC */
/* loaded from: classes.dex */
public final class C0BC implements InterfaceC17500kW {
    public final /* synthetic */ Function3 A00;
    public final /* synthetic */ InterfaceC17500kW A01;
    public final /* synthetic */ InterfaceC17500kW A02;

    public C0BC(Function3 function3, InterfaceC17500kW interfaceC17500kW, InterfaceC17500kW interfaceC17500kW2) {
        this.A02 = interfaceC17500kW;
        this.A01 = interfaceC17500kW2;
        this.A00 = function3;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA00 = C0BF.A00(interfaceC09350Kg, C0BD.A00, new C0BE(null, this.A00), interfaceC17470kT, new InterfaceC17500kW[]{this.A02, this.A01});
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }
}
