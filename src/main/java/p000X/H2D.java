package p000X;

import java.io.Serializable;
import java.util.Set;

/* loaded from: classes7.dex */
public final class H2D implements InterfaceC36431HSl, Serializable, Cloneable {
    public Set addedRoles;
    public Boolean overwriteRoles;
    public Set removedRoles;
    public static final C58942lE A00 = ECF.A0z("addedRoles", (byte) 14, 1);
    public static final C58942lE A02 = ECF.A0z("removedRoles", (byte) 14, 2);
    public static final C58942lE A01 = ECK.A0w("overwriteRoles", (byte) 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.addedRoles != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A11(new C8NL(this.addedRoles.size(), (byte) 8));
            for (C5SY c5sy : this.addedRoles) {
                abstractC30253EFc.A0w(c5sy == null ? 0 : c5sy.value);
            }
        }
        if (this.removedRoles != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A11(new C8NL(this.removedRoles.size(), (byte) 8));
            for (C5SY c5sy2 : this.removedRoles) {
                abstractC30253EFc.A0w(c5sy2 == null ? 0 : c5sy2.value);
            }
        }
        if (this.overwriteRoles != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.overwriteRoles);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2D) {
                    H2D h2d = (H2D) obj;
                    Set set = this.addedRoles;
                    boolean zA1S = AnonymousClass001.A1S(set);
                    Set set2 = h2d.addedRoles;
                    if (GTE.A0H(set, set2, zA1S, AnonymousClass001.A1S(set2))) {
                        Set set3 = this.removedRoles;
                        boolean zA1S2 = AnonymousClass001.A1S(set3);
                        Set set4 = h2d.removedRoles;
                        if (GTE.A0H(set3, set4, zA1S2, AnonymousClass001.A1S(set4))) {
                            Boolean bool = this.overwriteRoles;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = h2d.overwriteRoles;
                            if (!GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A06(this.addedRoles, this.removedRoles, this.overwriteRoles);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
