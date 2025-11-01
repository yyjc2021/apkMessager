package p000X;

/* loaded from: classes8.dex */
public final class KMH implements InterfaceC44170KsE {
    public int A00;
    public EnumC40013Iyc A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KMH) {
                KMH kmh = (KMH) obj;
                if (this.A01 != kmh.A01 || this.A00 != kmh.A00 || !C24750yX.areEqual(this.A03, kmh.A03) || !C24750yX.areEqual(this.A04, kmh.A04) || !C24750yX.areEqual(this.A02, kmh.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((C18N.A06(this.A01) + this.A00) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TopicalGeneratedVisible(imagineType=");
        AbstractC36440HSv.A1F(sbA0k, this.A01);
        sbA0k.append(this.A00);
        sbA0k.append(", promptSubmissionEventId=");
        AbstractC36440HSv.A1M(sbA0k, this.A03);
        AbstractC36440HSv.A1K(sbA0k, this.A04);
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
