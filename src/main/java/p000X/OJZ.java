package p000X;

/* loaded from: classes9.dex */
public abstract class OJZ implements InterfaceC50858OfU {
    public int A00;
    public int A01;

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof InterfaceC50858OfU)) {
            return -1;
        }
        OJZ ojz = (OJZ) ((InterfaceC50858OfU) obj);
        int i = this.A01 - ojz.A01;
        return i == 0 ? this.A00 - ojz.A00 : i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC50858OfU)) {
            return false;
        }
        OJZ ojz = (OJZ) ((InterfaceC50858OfU) obj);
        return this.A01 == ojz.A01 && this.A00 == ojz.A00;
    }

    public int hashCode() {
        return (this.A01 % 100) + (this.A00 % 100);
    }

    public String toString() {
        return AbstractC10760Rg.A0B(this.A01, this.A00, ":");
    }
}
