package p000X;

/* loaded from: classes6.dex */
public final class BQY extends C0JW {
    public long A00;
    public Integer A01;
    public Long A02;
    public Long A03;
    public Long A04;
    public Long A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQY) {
                BQY bqy = (BQY) obj;
                if (this.A00 != bqy.A00 || !C24750yX.areEqual(this.A0A, bqy.A0A) || !C24750yX.areEqual(this.A09, bqy.A09) || !C24750yX.areEqual(this.A07, bqy.A07) || !C24750yX.areEqual(this.A08, bqy.A08) || !C24750yX.areEqual(this.A05, bqy.A05) || !C24750yX.areEqual(this.A02, bqy.A02) || !C24750yX.areEqual(this.A03, bqy.A03) || !C24750yX.areEqual(this.A06, bqy.A06) || this.A01 != bqy.A01 || !C24750yX.areEqual(this.A04, bqy.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04;
        int iA03 = (((((((((((((((AbstractC22358AkJ.A03(this.A00) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A06)) * 31;
        Integer num = this.A01;
        if (num == null) {
            iA04 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "WEEKLY";
                    break;
                case 2:
                    str = "ONE_TIME";
                    break;
                default:
                    str = "DAILY";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iIntValue);
        }
        return ((iA03 + iA04) * 31) + AbstractC93734aB.A02(this.A04);
    }
}
