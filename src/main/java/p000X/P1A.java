package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P1A extends C0JW {
    public String A05 = null;
    public String A02 = null;
    public String A04 = null;
    public String A03 = null;
    public String A06 = null;
    public String A07 = null;
    public String A08 = null;
    public long A00 = 0;
    public String A01 = null;

    public P1A() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P1A) {
                P1A p1a = (P1A) obj;
                if (!C24750yX.areEqual(this.A05, p1a.A05) || !C24750yX.areEqual(this.A02, p1a.A02) || !C24750yX.areEqual(this.A04, p1a.A04) || !C24750yX.areEqual(this.A03, p1a.A03) || !C24750yX.areEqual(this.A06, p1a.A06) || !C24750yX.areEqual(this.A07, p1a.A07) || !C24750yX.areEqual(this.A08, p1a.A08) || this.A00 != p1a.A00 || !C24750yX.areEqual(this.A01, p1a.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC22364AkP.A00(this.A00, ((((((((((((C18P.A05(this.A05) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A08)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Trigger : ");
        sbA0k.append(this.A07);
        sbA0k.append(", State : ");
        sbA0k.append(this.A05);
        sbA0k.append(", Bot Action : ");
        sbA0k.append(this.A02);
        sbA0k.append(", Sentiment : ");
        sbA0k.append(this.A04);
        sbA0k.append(", Intensity : ");
        sbA0k.append(this.A03);
        sbA0k.append(", Transition : ");
        sbA0k.append(this.A06);
        sbA0k.append(", AppendMode : ");
        sbA0k.append(this.A01);
        sbA0k.append(", Video Id : ");
        sbA0k.append(this.A08);
        sbA0k.append(", Video Duration : ");
        return AbstractC50863Ofy.A0u(sbA0k, this.A00);
    }
}
