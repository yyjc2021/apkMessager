package p000X;

/* loaded from: classes8.dex */
public final class KMG implements InterfaceC44170KsE {
    public int A00;
    public EnumC39849Ivu A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KMG) {
                KMG kmg = (KMG) obj;
                if (this.A03 != kmg.A03 || this.A00 != kmg.A00 || this.A04 != kmg.A04 || this.A01 != kmg.A01 || !C24750yX.areEqual(this.A02, kmg.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass002.A03(this.A01, AbstractC56782gY.A01((AbstractC93734aB.A06(this.A03) + this.A00) * 31, this.A04)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SpotlightItemVisible(isMemu=");
        sbA0k.append(this.A03);
        sbA0k.append(", itemIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", isPregen=");
        sbA0k.append(this.A04);
        sbA0k.append(", intent=");
        sbA0k.append(this.A01);
        sbA0k.append(", promptId=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
