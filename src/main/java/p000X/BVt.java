package p000X;

/* loaded from: classes6.dex */
public final class BVt extends C0JW implements InterfaceC30048E6l {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public InterfaceC60216UDy A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVt) {
                BVt bVt = (BVt) obj;
                if (!C24750yX.areEqual(this.A01, bVt.A01) || !C24750yX.areEqual(this.A03, bVt.A03) || !C24750yX.areEqual(this.A02, bVt.A02) || this.A00 != bVt.A00 || !C24750yX.areEqual(this.A04, bVt.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04 = (AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A01)) + C18P.A05(this.A02)) * 31;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "INCOMING_REQUEST";
                break;
            case 2:
                str = "ACCEPTED";
                break;
            case 3:
                str = "DELETED";
                break;
            default:
                str = "ERROR";
                break;
        }
        return C18N.A07(this.A04, AbstractC93754aD.A05(str, iIntValue, iA04));
    }
}
