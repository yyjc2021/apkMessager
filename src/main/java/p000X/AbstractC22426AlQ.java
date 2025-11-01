package p000X;

import java.util.List;

/* renamed from: X.AlQ */
/* loaded from: classes6.dex */
public abstract class AbstractC22426AlQ {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final EnumC78663l7 A04;
    public final String A05;
    public final List A06;
    public final boolean A07;
    public final boolean A08;

    public AbstractC22426AlQ(AbstractC22425AlP abstractC22425AlP) {
        String str = abstractC22425AlP.A05;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        this.A05 = str;
        this.A07 = abstractC22425AlP.A07;
        this.A06 = abstractC22425AlP.A06;
        this.A02 = abstractC22425AlP.A02;
        this.A04 = abstractC22425AlP.A04;
        this.A01 = abstractC22425AlP.A01;
        this.A00 = abstractC22425AlP.A00;
        this.A03 = abstractC22425AlP.A03;
        this.A08 = abstractC22425AlP.A08;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractC22426AlQ)) {
            return false;
        }
        AbstractC22426AlQ abstractC22426AlQ = (AbstractC22426AlQ) obj;
        return this.A07 == abstractC22426AlQ.A07 && C24750yX.areEqual(this.A05, abstractC22426AlQ.A05) && C24750yX.areEqual(this.A06, abstractC22426AlQ.A06) && this.A02 == abstractC22426AlQ.A02 && this.A04 == abstractC22426AlQ.A04 && this.A01 == abstractC22426AlQ.A01 && this.A00 == abstractC22426AlQ.A00 && this.A03 == abstractC22426AlQ.A03 && this.A08 == abstractC22426AlQ.A08;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01(AnonymousClass001.A04(this.A05, super.hashCode() * 31), this.A07);
        List list = this.A06;
        int iHashCode = (((iA01 + (list != null ? list.hashCode() : 0)) * 31) + this.A02) * 31;
        EnumC78663l7 enumC78663l7 = this.A04;
        return AbstractC93734aB.A00((((((((iHashCode + (enumC78663l7 != null ? enumC78663l7.hashCode() : 0)) * 31) + this.A01) * 31) + this.A00) * 31) + this.A03) * 31, this.A08);
    }
}
