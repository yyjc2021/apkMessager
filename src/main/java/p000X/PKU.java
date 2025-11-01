package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class PKU extends PKY {
    @Override // p000X.AbstractC111145Jc
    public PeW A00() {
        return this instanceof PKN ? ((PKN) this) instanceof PKM ? PeW.EXISTING_PROPERTY : PeW.PROPERTY : PeW.WRAPPER_ARRAY;
    }

    @Override // p000X.AbstractC111145Jc
    public /* bridge */ /* synthetic */ AbstractC111145Jc A04(InterfaceC56093Rvi interfaceC56093Rvi) {
        if (!(this instanceof PKN)) {
            return this.A00 == interfaceC56093Rvi ? this : new PKU(interfaceC56093Rvi, this.A01);
        }
        PKN pkn = (PKN) this;
        boolean z = pkn instanceof PKM;
        InterfaceC56093Rvi interfaceC56093Rvi2 = ((PKY) pkn).A00;
        if (z) {
            if (interfaceC56093Rvi2 == interfaceC56093Rvi) {
                return pkn;
            }
            InterfaceC55923RsT interfaceC55923RsT = pkn.A01;
            String str = pkn.A00;
            PKM pkm = new PKM(interfaceC56093Rvi, interfaceC55923RsT);
            ((PKN) pkm).A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return pkm;
        }
        if (interfaceC56093Rvi2 == interfaceC56093Rvi) {
            return pkn;
        }
        InterfaceC55923RsT interfaceC55923RsT2 = pkn.A01;
        String str2 = pkn.A00;
        PKN pkn2 = new PKN(interfaceC56093Rvi, interfaceC55923RsT2);
        pkn2.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pkn2;
    }
}
