package p000X;

/* renamed from: X.Lpp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46088Lpp extends C0JW {
    public int A00;
    public int A01;
    public long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46088Lpp) {
                C46088Lpp c46088Lpp = (C46088Lpp) obj;
                if (!C24750yX.areEqual(this.A06, c46088Lpp.A06) || this.A01 != c46088Lpp.A01 || this.A00 != c46088Lpp.A00 || this.A02 != c46088Lpp.A02 || !C24750yX.areEqual(this.A03, c46088Lpp.A03) || !C24750yX.areEqual(this.A04, c46088Lpp.A04) || !C24750yX.areEqual(this.A05, c46088Lpp.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A05, (AnonymousClass001.A04(this.A03, AbstractC22364AkP.A00(this.A02, (((AbstractC93734aB.A03(this.A06) + this.A01) * 31) + this.A00) * 31)) + C18P.A05(this.A04)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DcpSubscriptionOffer(period=");
        sbA0k.append(this.A06);
        sbA0k.append(", periodValue=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC93724aA.A00(529));
        sbA0k.append(this.A00);
        sbA0k.append(", price=");
        sbA0k.append(this.A02);
        sbA0k.append(", formattedPrice=");
        sbA0k.append(this.A03);
        sbA0k.append(", offerId=");
        sbA0k.append(this.A04);
        sbA0k.append(", offerToken=");
        return AbstractC22360AkL.A0t(this.A05, sbA0k);
    }
}
