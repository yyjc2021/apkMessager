package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KND implements InterfaceC44175KsJ {
    public boolean A00 = true;
    public boolean A01 = true;

    public KND() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KND) {
                KND knd = (KND) obj;
                if (this.A00 != knd.A00 || this.A01 != knd.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A06(this.A00), this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A1B("FaceVerification(leftVerified=", ", rightVerified=", this.A00, this.A01);
    }
}
