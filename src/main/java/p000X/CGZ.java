package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class CGZ extends CQ5 {
    public List A00;
    public boolean A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CGZ) {
                CGZ cgz = (CGZ) obj;
                if (!C24750yX.areEqual(this.A00, cgz.A00) || this.A01 != cgz.A01 || this.A02 != cgz.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(C18N.A06(this.A00), this.A01), this.A02);
    }
}
