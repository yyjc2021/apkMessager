package p000X;

/* loaded from: classes9.dex */
public final class LVM extends MMU {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LVM) {
                LVM lvm = (LVM) obj;
                if (!C24750yX.areEqual(this.A00, lvm.A00) || !C24750yX.areEqual(this.A01, lvm.A01) || !C24750yX.areEqual(this.A02, lvm.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
    }
}
