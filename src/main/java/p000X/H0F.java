package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H0F implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("entities", (byte) 12, 1);
    public C35742H0k entities;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.entities != null) {
            abstractC30253EFc.A0y(A00);
            this.entities.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0F) {
                    C35742H0k c35742H0k = this.entities;
                    boolean zA1S = AnonymousClass001.A1S(c35742H0k);
                    C35742H0k c35742H0k2 = ((H0F) obj).entities;
                    if (!GTE.A05(c35742H0k, c35742H0k2, zA1S, AnonymousClass001.A1S(c35742H0k2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.entities);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
