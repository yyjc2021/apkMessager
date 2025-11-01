package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H0P implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("action", (byte) 8, 1);
    public EnumC32540FOq action;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.action == null) {
            throw FEj.A01(this, "Required field 'action' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.action != null) {
            abstractC30253EFc.A0y(A00);
            EnumC32540FOq enumC32540FOq = this.action;
            abstractC30253EFc.A0w(enumC32540FOq == null ? 0 : enumC32540FOq.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0P) {
                    EnumC32540FOq enumC32540FOq = this.action;
                    boolean zA1S = AnonymousClass001.A1S(enumC32540FOq);
                    EnumC32540FOq enumC32540FOq2 = ((H0P) obj).action;
                    if (!GTE.A06(enumC32540FOq, enumC32540FOq2, zA1S, AnonymousClass001.A1S(enumC32540FOq2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.action);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
