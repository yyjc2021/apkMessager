package p000X;

/* renamed from: X.5Kg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111385Kg {
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public C111385Kg(boolean z, boolean z2, boolean z3, boolean z4) {
        this.A00 = z;
        this.A03 = z2;
        this.A01 = z3;
        this.A02 = z4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C111385Kg) {
                C111385Kg c111385Kg = (C111385Kg) obj;
                if (this.A00 != c111385Kg.A00 || this.A03 != c111385Kg.A03 || this.A01 != c111385Kg.A01 || this.A02 != c111385Kg.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A00), this.A03), this.A01), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NetworkState(isConnected=");
        sbA0k.append(this.A00);
        sbA0k.append(", isValidated=");
        sbA0k.append(this.A03);
        sbA0k.append(", isMetered=");
        sbA0k.append(this.A01);
        sbA0k.append(", isNotRoaming=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
