package p000X;

/* renamed from: X.0B4 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class C0B4 {
    public static final InterfaceC17500kW A00(Integer num, InterfaceC17500kW interfaceC17500kW, int i) {
        if (i < 0) {
            num = C0RG.A01;
            i = 0;
        }
        return interfaceC17500kW instanceof InterfaceC17490kV ? ((InterfaceC17490kV) interfaceC17500kW).AVh(num, C0AR.A00, i) : new C0O7(num, C0AR.A00, interfaceC17500kW, i);
    }

    public static final void A02(InterfaceC09530Lf interfaceC09530Lf) {
        if (interfaceC09530Lf.get(InterfaceC880948m.A00) != null) {
            throw AnonymousClass002.A05(interfaceC09530Lf, "Flow context cannot contain job in it. Had ", AnonymousClass001.A0k());
        }
    }

    public static final InterfaceC17500kW A01(InterfaceC09530Lf interfaceC09530Lf, InterfaceC17500kW interfaceC17500kW) {
        A02(interfaceC09530Lf);
        return C24750yX.areEqual(interfaceC09530Lf, C0AR.A00) ? interfaceC17500kW : interfaceC17500kW instanceof InterfaceC17490kV ? ((InterfaceC17490kV) interfaceC17500kW).AVh(C0RG.A00, interfaceC09530Lf, -3) : new C0O7(C0RG.A00, interfaceC09530Lf, interfaceC17500kW, -3);
    }
}
