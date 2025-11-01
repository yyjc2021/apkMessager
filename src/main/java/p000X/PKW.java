package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PKW extends PKY {
    public String A00;

    @Override // p000X.AbstractC111145Jc
    public PeW A00() {
        return PeW.EXTERNAL_PROPERTY;
    }

    @Override // p000X.AbstractC111145Jc
    public /* bridge */ /* synthetic */ AbstractC111145Jc A04(InterfaceC56093Rvi interfaceC56093Rvi) {
        if (super.A00 == interfaceC56093Rvi) {
            return this;
        }
        InterfaceC55923RsT interfaceC55923RsT = this.A01;
        String str = this.A00;
        PKW pkw = new PKW(interfaceC56093Rvi, interfaceC55923RsT);
        pkw.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pkw;
    }
}
