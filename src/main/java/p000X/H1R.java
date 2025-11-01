package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H1R implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long armadilloThreadId;
    public Long openMessageThreadId;
    public static final C58942lE A01 = ECF.A0z("openMessageThreadId", (byte) 10, 1);
    public static final C58942lE A00 = ECK.A0v("armadilloThreadId", (byte) 10);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.openMessageThreadId == null) {
            throw FEj.A02(this, "Required field 'openMessageThreadId' was not present! Struct: ");
        }
        if (this.armadilloThreadId == null) {
            throw FEj.A02(this, "Required field 'armadilloThreadId' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.openMessageThreadId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.openMessageThreadId);
        }
        if (this.armadilloThreadId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.armadilloThreadId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1R) {
                    H1R h1r = (H1R) obj;
                    Long l = this.openMessageThreadId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h1r.openMessageThreadId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.armadilloThreadId;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = h1r.armadilloThreadId;
                        if (!GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.openMessageThreadId, this.armadilloThreadId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
