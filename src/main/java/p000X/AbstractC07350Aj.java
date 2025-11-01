package p000X;

/* renamed from: X.0Aj */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC07350Aj {
    public static final C07290Ad A02(Object obj, C4D0 c4d0, InterfaceC17500kW interfaceC17500kW, C0KO c0ko) {
        C07360Ak c07360AkA03 = A03(interfaceC17500kW, 1);
        C0VW c0vwA00 = AbstractC07270Ab.A00(obj);
        return new C07290Ad(A00(obj, c07360AkA03.A02, c4d0, c07360AkA03.A03, c0vwA00, c0ko), c0vwA00);
    }

    public static final InterfaceC880948m A00(Object obj, InterfaceC09530Lf interfaceC09530Lf, C4D0 c4d0, InterfaceC17500kW interfaceC17500kW, InterfaceC12030Wt interfaceC12030Wt, C0KO c0ko) {
        return AbstractC42671u6.A01(C24750yX.areEqual(c0ko, C07320Ag.A00) ? C0RG.A00 : C0RG.A0N, interfaceC09530Lf, new C0Al(obj, null, interfaceC17500kW, interfaceC12030Wt, c0ko), c4d0);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C07360Ak A03(InterfaceC17500kW interfaceC17500kW, int i) {
        AbstractC09230Jo abstractC09230Jo;
        InterfaceC17500kW interfaceC17500kWA08;
        C43101ur c43101ur = InterfaceC43091uq.A00;
        int iA00 = C43101ur.A00();
        int i2 = i;
        if (i < iA00) {
            i2 = iA00;
        }
        int i3 = i2 - i;
        if (!(interfaceC17500kW instanceof AbstractC09230Jo) || (interfaceC17500kWA08 = (abstractC09230Jo = (AbstractC09230Jo) interfaceC17500kW).A08()) == null) {
            return new C07360Ak(C0RG.A00, C0AR.A00, interfaceC17500kW, i3);
        }
        int i4 = abstractC09230Jo.A00;
        if (i4 != -3 && i4 != -2 && i4 != 0) {
            i3 = i4;
        } else if (abstractC09230Jo.A01 != C0RG.A00) {
            i3 = 1;
            if (i != 0) {
            }
        } else if (i4 == 0) {
            i3 = 0;
        }
        return new C07360Ak(abstractC09230Jo.A01, abstractC09230Jo.A02, interfaceC17500kWA08, i3);
    }

    public static final C07380Ap A01(C4D0 c4d0, InterfaceC17500kW interfaceC17500kW, C0KO c0ko, int i) {
        C07360Ak c07360AkA03 = A03(interfaceC17500kW, i);
        C07370Ao c07370AoA00 = C0Am.A00(c07360AkA03.A01, i, c07360AkA03.A00);
        return new C07380Ap(A00(C0Am.A00, c07360AkA03.A02, c4d0, c07360AkA03.A03, c07370AoA00, c0ko), c07370AoA00);
    }
}
