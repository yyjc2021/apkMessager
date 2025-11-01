package p000X;

/* renamed from: X.Erc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31737Erc extends C0JW {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31737Erc) {
                C31737Erc c31737Erc = (C31737Erc) obj;
                if (this.A0C != c31737Erc.A0C || this.A0B != c31737Erc.A0B || this.A05 != c31737Erc.A05 || !C24750yX.areEqual(this.A09, c31737Erc.A09) || this.A04 != c31737Erc.A04 || this.A06 != c31737Erc.A06 || !C24750yX.areEqual(this.A08, c31737Erc.A08) || !C24750yX.areEqual(this.A0A, c31737Erc.A0A) || this.A03 != c31737Erc.A03 || this.A02 != c31737Erc.A02 || !C24750yX.areEqual(this.A07, c31737Erc.A07) || this.A01 != c31737Erc.A01 || this.A00 != c31737Erc.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A01(this.A01, AnonymousClass001.A04(this.A07, AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A03, AnonymousClass001.A04(this.A0A, AnonymousClass001.A04(this.A08, AnonymousClass002.A01(this.A06, AnonymousClass002.A01(this.A04, AnonymousClass001.A04(this.A09, AnonymousClass002.A01(this.A05, AbstractC56782gY.A01(AbstractC93734aB.A06(this.A0C), this.A0B))))))))))) + this.A00;
    }
}
