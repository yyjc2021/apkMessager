package p000X;

/* loaded from: classes8.dex */
public final class KMI implements InterfaceC44170KsE {
    public int A00;
    public EnumC39996IyL A01;
    public EnumC39849Ivu A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KMI) {
                KMI kmi = (KMI) obj;
                if (this.A04 != kmi.A04 || this.A00 != kmi.A00 || this.A05 != kmi.A05 || this.A01 != kmi.A01 || this.A02 != kmi.A02 || !C24750yX.areEqual(this.A03, kmi.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, AbstractC56782gY.A01((AbstractC93734aB.A06(this.A04) + this.A00) * 31, this.A05))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SuggestionVisible(isMemu=");
        sbA0k.append(this.A04);
        sbA0k.append(", itemIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", isPregen=");
        sbA0k.append(this.A05);
        sbA0k.append(", promptSource=");
        sbA0k.append(this.A01);
        sbA0k.append(", intent=");
        sbA0k.append(this.A02);
        sbA0k.append(", promptId=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }
}
