package p000X;

/* renamed from: X.Lpn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46086Lpn extends C0JW {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46086Lpn) {
                C46086Lpn c46086Lpn = (C46086Lpn) obj;
                if (!C24750yX.areEqual(this.A02, c46086Lpn.A02) || !C24750yX.areEqual(this.A01, c46086Lpn.A01) || !C24750yX.areEqual(this.A04, c46086Lpn.A04) || !C24750yX.areEqual(this.A03, c46086Lpn.A03) || !C24750yX.areEqual(this.A00, c46086Lpn.A00) || this.A05 != c46086Lpn.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((((AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02)) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A00)) * 31, this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("APIParameters(paymentId=");
        sbA0k.append(this.A02);
        sbA0k.append(", extra=");
        sbA0k.append(this.A01);
        sbA0k.append(", ptt=");
        sbA0k.append(this.A04);
        sbA0k.append(", paymentType=");
        sbA0k.append(this.A03);
        sbA0k.append(", adsPaymentAccountId=");
        sbA0k.append(this.A00);
        sbA0k.append(", shouldCopyCard=");
        return AbstractC36440HSv.A0i(sbA0k, this.A05);
    }
}
