package p000X;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public final class IQY extends C1H4 {
    public final int A00;
    public final int A01;
    public final TextUtils.TruncateAt A02;
    public final C29X A03;
    public final EnumC65342xb A04;
    public final InterfaceC44335Kuv A05;
    public final EnumC40033Iyx A06;
    public final EnumC40028Iys A07;
    public final J1I A08;
    public final CharSequence A09;
    public final CharSequence A0A;
    public final Integer A0B;
    public final String A0C;
    public final boolean A0D;

    public IQY(TextUtils.TruncateAt truncateAt, C29X c29x, EnumC65342xb enumC65342xb, InterfaceC44335Kuv interfaceC44335Kuv, EnumC40033Iyx enumC40033Iyx, EnumC40028Iys enumC40028Iys, J1I j1i, CharSequence charSequence, CharSequence charSequence2, Integer num, String str, int i, int i2, boolean z) {
        C18Q.A0W(charSequence, enumC40028Iys, enumC40033Iyx);
        C24750yX.A0G(enumC65342xb, 7);
        this.A0A = charSequence;
        this.A07 = enumC40028Iys;
        this.A06 = enumC40033Iyx;
        this.A00 = i;
        this.A01 = i2;
        this.A04 = enumC65342xb;
        this.A09 = charSequence2;
        this.A02 = truncateAt;
        this.A0B = num;
        this.A08 = j1i;
        this.A03 = c29x;
        this.A0D = z;
        this.A05 = interfaceC44335Kuv;
        this.A0C = str;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC40098J0m c39409IoZ;
        C24750yX.A0G(c479229a, 0);
        CharSequence charSequence = this.A0A;
        C42755KKc c42755KKc = new C42755KKc(this.A06, this.A07, this.A0C);
        int i = this.A00;
        int i2 = this.A01;
        EnumC65342xb enumC65342xb = this.A04;
        J1I j1i = this.A08;
        if (j1i instanceof C39688ItG) {
            C39688ItG c39688ItG = (C39688ItG) j1i;
            c39409IoZ = new C39409IoZ(c39688ItG.A01, c39688ItG.A00);
        } else {
            if (!(j1i instanceof C39687ItF)) {
                throw C18N.A16();
            }
            c39409IoZ = C39408IoY.A00;
        }
        TextUtils.TruncateAt truncateAt = this.A02;
        CharSequence charSequenceA08 = this.A09;
        if (charSequenceA08 == null) {
            charSequenceA08 = AbstractC480029j.A08(c479229a, 2132026776);
        }
        return new IQW(truncateAt, this.A03, enumC65342xb, this.A05, EnumC36706Hbu.TOP, c42755KKc, c39409IoZ, charSequence, charSequenceA08, this.A0B, i, i2, this.A0D);
    }
}
