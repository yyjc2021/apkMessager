package p000X;

/* renamed from: X.7pU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7pU extends C0JW implements InterfaceC21909AcT {
    public C186418px A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7pU) {
                C7pU c7pU = (C7pU) obj;
                if (!C24750yX.areEqual(this.A01, c7pU.A01) || this.A02 != c7pU.A02 || !C24750yX.areEqual(this.A00, c7pU.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC56782gY.A01(AbstractC93734aB.A03(this.A01), this.A02));
    }
}
