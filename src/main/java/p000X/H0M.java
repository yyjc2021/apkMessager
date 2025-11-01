package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H0M implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("recipientFbIds", (byte) 15, 1);
    public List recipientFbIds;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.recipientFbIds == null) {
            throw FEj.A01(this, "Required field 'recipientFbIds' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.recipientFbIds != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.recipientFbIds);
            Iterator it = this.recipientFbIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0M) {
                    List list = this.recipientFbIds;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = ((H0M) obj).recipientFbIds;
                    if (!GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.recipientFbIds);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
