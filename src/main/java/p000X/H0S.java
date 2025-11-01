package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H0S implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("directives", (byte) 15, 1);
    public List directives;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.directives != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.directives);
            Iterator it = this.directives.iterator();
            while (it.hasNext()) {
                ((C35749H0r) it.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0S) {
                    List list = this.directives;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = ((H0S) obj).directives;
                    if (!GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.directives);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
