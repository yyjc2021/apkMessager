package p000X;

/* loaded from: classes6.dex */
public final class BQ3 extends C0JW {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQ3) {
                BQ3 bq3 = (BQ3) obj;
                if (!C24750yX.areEqual(this.A01, bq3.A01) || !C24750yX.areEqual(this.A03, bq3.A03) || !C24750yX.areEqual(this.A02, bq3.A02) || this.A00 != bq3.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04 = 0;
        int iA05 = ((((C18P.A05(this.A01) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A02)) * 31;
        Integer num = this.A00;
        if (num != null) {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "UNSEEN";
                    break;
                case 2:
                    str = "NONE";
                    break;
                default:
                    str = "SEEN";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iIntValue);
        }
        return iA05 + iA04;
    }
}
