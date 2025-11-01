package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class IYF extends IYG {
    public final EnumC34131dQ A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final ImmutableList A07;

    public IYF(EnumC34131dQ enumC34131dQ, ImmutableList immutableList, Integer num, Integer num2, String str, String str2, String str3, String str4) {
        C24750yX.A0G(num, 3);
        AbstractC93754aD.A1M(immutableList, str3);
        C24750yX.A0G(num2, 8);
        this.A06 = str;
        this.A05 = str2;
        this.A01 = num;
        this.A00 = enumC34131dQ;
        this.A07 = immutableList;
        this.A03 = str3;
        this.A04 = str4;
        this.A02 = num2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IYF) {
                IYF iyf = (IYF) obj;
                if (!C24750yX.areEqual(this.A06, iyf.A06) || !C24750yX.areEqual(this.A05, iyf.A05) || this.A01 != iyf.A01 || this.A00 != iyf.A00 || !C24750yX.areEqual(this.A07, iyf.A07) || !C24750yX.areEqual(this.A03, iyf.A03) || !C24750yX.areEqual(this.A04, iyf.A04) || this.A02 != iyf.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A03, AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A00, (((AbstractC93734aB.A03(this.A06) + C18P.A05(this.A05)) * 31) + AbstractC157317Zn.A00(this.A01)) * 31))));
        Integer num = this.A02;
        return iA04 + C18Q.A03(num, AbstractC133786Qd.A01(num));
    }
}
