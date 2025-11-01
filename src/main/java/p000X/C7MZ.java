package p000X;

/* renamed from: X.7MZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7MZ extends AbstractC40254J6r {
    public String A00;
    public String A01;

    @Override // p000X.AbstractC40254J6r
    public String A00() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7MZ) {
                C7MZ c7mz = (C7MZ) obj;
                if (!C24750yX.areEqual(this.A00, c7mz.A00) || !C24750yX.areEqual(this.A01, c7mz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        return AbstractC10760Rg.A0y("DeepLinkEntity(deepLink=", this.A00, ", key=", this.A01, ')');
    }
}
