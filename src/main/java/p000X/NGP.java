package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NGP {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @NeverInline
    public NGP(boolean z, boolean z2, boolean z3, boolean z4) {
        this.A03 = z;
        this.A00 = z2;
        this.A02 = z3;
        this.A01 = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NGP) {
                NGP ngp = (NGP) obj;
                if (this.A03 != ngp.A03 || this.A00 != ngp.A00 || this.A02 != ngp.A02 || this.A01 != ngp.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A03), this.A00), this.A02), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MfaPlatformCredentialManagerConfig(enforceOneToOneAccountMapping=");
        sbA0k.append(this.A03);
        sbA0k.append(", enableCrossAppCredentialSharing=");
        sbA0k.append(this.A00);
        sbA0k.append(", enableImmediateMediation=");
        sbA0k.append(this.A02);
        sbA0k.append(", enableExcludeCredential=");
        return AbstractC36440HSv.A0i(sbA0k, this.A01);
    }

    public NGP() {
        this.A03 = false;
        this.A00 = false;
        this.A02 = false;
        this.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
