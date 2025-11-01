package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IKG extends C1H4 {
    public AbstractC37452Hqt A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        InterfaceC44177KsL interfaceC44177KsL = (InterfaceC44177KsL) AbstractC51082Nu.A00(c479229a, this.A00.A05());
        if (!(interfaceC44177KsL instanceof C42830KNb)) {
            return AbstractC22352AkD.A0P();
        }
        InterfaceC44179KsN interfaceC44179KsN = ((C42830KNb) interfaceC44177KsL).A00;
        Integer num = C24750yX.areEqual(interfaceC44179KsN, C42842KNn.A00) ? C0RG.A01 : C24750yX.areEqual(interfaceC44179KsN, C42843KNo.A00) ? C0RG.A0C : C0RG.A00;
        C43746KkU c43746KkUA00 = C43746KkU.A00(this, 17);
        C29Y c29y = C29X.A02;
        C18P.A1J(num, c29y);
        C38447ILs c38447ILs = new C38447ILs();
        c38447ILs.A01 = num;
        c38447ILs.A02 = c43746KkUA00;
        c38447ILs.A00 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38447ILs;
    }
}
