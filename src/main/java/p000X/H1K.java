package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H1K implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("threadKey", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("userRoleMutations", DalvikInternals.IOPRIO_CLASS_SHIFT, 2);
    public Long threadKey;
    public Map userRoleMutations;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.userRoleMutations == null) {
            throw FEj.A02(this, "Required field 'userRoleMutations' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.threadKey);
        }
        if (this.userRoleMutations != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0G(abstractC30253EFc, (byte) 10, (byte) 12, this.userRoleMutations.size());
            Iterator itA12 = AnonymousClass001.A12(this.userRoleMutations);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C18Q.A0T(abstractC30253EFc, (Number) entryA13.getKey());
                ((H2D) entryA13.getValue()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1K) {
                    H1K h1k = (H1K) obj;
                    Long l = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h1k.threadKey;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Map map = this.userRoleMutations;
                        boolean zA1S2 = AnonymousClass001.A1S(map);
                        Map map2 = h1k.userRoleMutations;
                        if (!GTE.A0F(map, map2, zA1S2, AnonymousClass001.A1S(map2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadKey, this.userRoleMutations);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
