package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JZH {
    public String A03 = null;
    public String A02 = null;
    public String A00 = null;
    public String A01 = null;

    public JZH() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZH) {
                JZH jzh = (JZH) obj;
                if (!C24750yX.areEqual(this.A03, jzh.A03) || !C24750yX.areEqual(this.A02, jzh.A02) || !C24750yX.areEqual(this.A00, jzh.A00) || !C24750yX.areEqual(this.A01, jzh.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C18P.A05(this.A03) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A17("AddressData(streetAddress=", this.A03, ", region=", this.A02, ", country=", this.A00, ", postalCode=", this.A01);
    }
}
