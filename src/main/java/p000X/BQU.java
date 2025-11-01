package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BQU extends C0JW {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public Integer A04;
    public Integer A05;
    public String A06;
    public List A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQU) {
                BQU bqu = (BQU) obj;
                if (!C24750yX.areEqual(this.A06, bqu.A06) || this.A02 != bqu.A02 || this.A01 != bqu.A01 || this.A03 != bqu.A03 || this.A00 != bqu.A00 || this.A05 != bqu.A05 || this.A04 != bqu.A04 || !C24750yX.areEqual(this.A07, bqu.A07) || this.A08 != bqu.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (AnonymousClass002.A01(this.A03, AnonymousClass002.A01(this.A01, AnonymousClass002.A01(this.A02, AbstractC93734aB.A03(this.A06)))) + this.A00) * 31;
        Integer num = this.A05;
        int iA03 = (iA01 + C18Q.A03(num, AbstractC33339Fnu.A00(num))) * 31;
        int iIntValue = this.A04.intValue();
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A07, AbstractC93754aD.A05(1 != iIntValue ? "BACK" : "CLOSE", iIntValue, iA03)), this.A08);
    }
}
