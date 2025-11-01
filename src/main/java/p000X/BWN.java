package p000X;

/* loaded from: classes6.dex */
public final class BWN extends C0JW implements InterfaceC118405he {
    public EnumC25980CMa A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BWN) {
                BWN bwn = (BWN) obj;
                if (this.A00 != bwn.A00 || !C24750yX.areEqual(this.A02, bwn.A02) || !C24750yX.areEqual(this.A01, bwn.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass001.A04(this.A02, C18N.A06(this.A00)));
    }
}
