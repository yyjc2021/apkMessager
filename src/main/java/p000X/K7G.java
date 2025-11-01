package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K7G implements InterfaceC44239KtL {
    public SY2 A00;
    public EnumC39854Ivz A01;
    public C40711JPe A02;

    @Override // p000X.InterfaceC44239KtL
    public C40602JKt Cst(C41681s6 c41681s6, boolean z, boolean z2) {
        EnumC39929IxC enumC39929IxC;
        I0X i0x = new I0X(c41681s6);
        i0x.A0q(this.A00);
        C40711JPe c40711JPe = this.A02;
        i0x.A07 = c40711JPe.A00;
        i0x.A06 = AbstractC165607oQ.A0b(c40711JPe.A01);
        EnumC39862Iw7 enumC39862Iw7 = this.A01.addOnIconSize;
        C24750yX.A0G(enumC39862Iw7, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        i0x.A0r(EnumC39898Iwh.A06);
        int iOrdinal = enumC39862Iw7.ordinal();
        if (iOrdinal == 0) {
            enumC39929IxC = EnumC39929IxC.A08;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            enumC39929IxC = EnumC39929IxC.A02;
        }
        ((I17) i0x).A02 = enumC39929IxC;
        return new C40602JKt(i0x);
    }
}
