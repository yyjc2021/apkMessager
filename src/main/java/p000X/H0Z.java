package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H0Z implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("deltas", (byte) 15, 1);
    public List deltas;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.deltas == null) {
            throw FEj.A01(this, "Required field 'deltas' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.deltas != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.deltas);
            Iterator it = this.deltas.iterator();
            while (it.hasNext()) {
                H08.A06(abstractC30253EFc, it);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0Z) {
                    List list = this.deltas;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = ((H0Z) obj).deltas;
                    if (!GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.deltas);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
