package p000X;

/* loaded from: classes6.dex */
public final class D50 {
    public static final C27773D3j A04 = new C27773D3j();
    public final int A00;
    public final int A01;
    public final Integer A02;
    public final Integer A03;

    public D50(Integer num, Integer num2, int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        this.A03 = num2;
        this.A02 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(obj.getClass(), getClass())) {
                D50 d50 = (D50) obj;
                if (d50.A01 != this.A01 || d50.A02 != this.A02 || d50.A00 != this.A00 || d50.A03 != this.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int i = ((this.A00 * 31) + this.A01) * 31;
        int iIntValue = this.A03.intValue();
        int iA05 = AbstractC93754aD.A05(iIntValue != 0 ? "BACKGROUND" : "DEFAULT", iIntValue, i);
        int iIntValue2 = this.A02.intValue();
        switch (iIntValue2) {
            case 1:
                str = "DARK";
                break;
            case 2:
                str = "DEFAULT";
                break;
            case 3:
                str = "WASH";
                break;
            default:
                str = "LIGHT";
                break;
        }
        return iA05 + AbstractC22353AkE.A04(str, iIntValue2);
    }
}
