package p000X;

/* loaded from: classes8.dex */
public final class IPG extends C1H4 {
    public final C29X A00;
    public final EnumC65342xb A01;
    public final Integer A02;
    public final String A03;

    public IPG(C29X c29x, EnumC65342xb enumC65342xb, Integer num, String str) {
        C24750yX.A0G(num, 1);
        this.A02 = num;
        this.A01 = enumC65342xb;
        this.A03 = str;
        this.A00 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA08;
        C24750yX.A0G(c479229a, 0);
        int iIntValue = this.A02.intValue();
        if (iIntValue == 0) {
            strA08 = AbstractC480029j.A08(c479229a, 2132026805);
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            strA08 = this.A03;
            if (strA08 == null) {
                strA08 = "";
            }
        }
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A06;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
        return new IQY(null, this.A00, this.A01, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, strA08, null, null, null, 0, 0, false);
    }
}
