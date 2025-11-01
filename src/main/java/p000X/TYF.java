package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TYF implements U7F {
    public InterfaceC60157UBm A00;
    public Integer A01;

    @Override // p000X.U7F
    public InterfaceC60137UAc DKH(InterfaceC60042U5c interfaceC60042U5c) {
        InterfaceC60158UBn interfaceC60158UBnDKI = this.A00.DKI(interfaceC60042U5c);
        Integer num = this.A01;
        TYV tyv = new TYV();
        tyv.A01 = interfaceC60158UBnDKI;
        tyv.A02 = num;
        tyv.A00 = (interfaceC60158UBnDKI.AjP() + interfaceC60158UBnDKI.Akl()) * 1000000;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tyv;
    }

    public boolean equals(Object obj) {
        return (obj instanceof TYF) && C24750yX.areEqual(((TYF) obj).A00, this.A00);
    }

    public int hashCode() {
        return ((C18N.A06(this.A00) - 1532807697) * 31) + ((int) (0 >>> 32));
    }
}
