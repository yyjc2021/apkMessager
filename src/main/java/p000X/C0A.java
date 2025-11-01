package p000X;

/* loaded from: classes6.dex */
public final class C0A extends CPB {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C0A) && this.A00 == ((C0A) obj).A00);
    }

    public int hashCode() {
        String strA00;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                strA00 = "FETCH";
                break;
            case 2:
                strA00 = AbstractC165597oP.A00(383);
                break;
            case 3:
                strA00 = AbstractC56223RyW.A00(26);
                break;
            default:
                strA00 = "NONE";
                break;
        }
        return AbstractC22353AkE.A04(strA00, iIntValue);
    }
}
