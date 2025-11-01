package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IKH extends C1H4 {
    public AbstractC37452Hqt A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C42829KNa c42829KNa;
        C24750yX.A0G(c479229a, 0);
        InterfaceC44177KsL interfaceC44177KsL = (InterfaceC44177KsL) AbstractC51082Nu.A00(c479229a, this.A00.A05());
        C2JG c2jgA00 = C2JB.A00(c479229a, C43622KiS.A00);
        Boolean bool = (Boolean) c2jgA00.A00();
        boolean zBooleanValue = bool.booleanValue();
        C2JI.A00(c479229a, new C22431AlV(28, interfaceC44177KsL, this, zBooleanValue), new Object[]{bool, interfaceC44177KsL});
        boolean z = interfaceC44177KsL instanceof C42829KNa;
        List list = (!z || (c42829KNa = (C42829KNa) interfaceC44177KsL) == null) ? null : c42829KNa.A00;
        C2JI.A00(c479229a, new C22431AlV(29, list, this, zBooleanValue), new Object[]{list, bool});
        if (!z) {
            return AbstractC22352AkD.A0P();
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22360AkL.A0V(null, C43989Kok.A01(c2jgA00, 43)), C0RG.A01, C43989Kok.A01(c2jgA00, 44));
        List list2 = ((C42829KNa) interfaceC44177KsL).A00;
        C43989Kok c43989KokA01 = C43989Kok.A01(this, 42);
        C38446ILr c38446ILr = new C38446ILr();
        c38446ILr.A01 = list2;
        c38446ILr.A02 = c43989KokA01;
        c38446ILr.A00 = c29xA0Y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38446ILr;
    }
}
