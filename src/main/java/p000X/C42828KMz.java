package p000X;

/* renamed from: X.KMz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42828KMz implements InterfaceC44173KsH {
    public C40341JAk A00;
    public EnumC39904Iwn A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42828KMz) {
                C42828KMz c42828KMz = (C42828KMz) obj;
                if (this.A01 != c42828KMz.A01 || !C24750yX.areEqual(this.A00, c42828KMz.A00) || !C24750yX.areEqual(this.A02, c42828KMz.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass002.A03(this.A00, C18N.A06(this.A01)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SuggestionItemClicked(type=");
        sbA0k.append(this.A01);
        sbA0k.append(", item=");
        AbstractC36440HSv.A1F(sbA0k, this.A00);
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
