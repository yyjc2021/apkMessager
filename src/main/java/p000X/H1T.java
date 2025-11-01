package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H1T implements InterfaceC36431HSl, Serializable, Cloneable {
    public String graphQLResult;
    public List threadKeys;
    public static final C58942lE A01 = ECF.A0z("threadKeys", (byte) 15, 1);
    public static final C58942lE A00 = ECF.A0z("graphQLResult", (byte) 11, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKeys == null) {
            throw FEj.A02(this, "Required field 'threadKeys' was not present! Struct: ");
        }
        if (this.graphQLResult == null) {
            throw FEj.A02(this, "Required field 'graphQLResult' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKeys != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.threadKeys);
            Iterator it = this.threadKeys.iterator();
            while (it.hasNext()) {
                ((C35827H3r) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.graphQLResult != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.graphQLResult);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1T) {
                    H1T h1t = (H1T) obj;
                    List list = this.threadKeys;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = h1t.threadKeys;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        String str = this.graphQLResult;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h1t.graphQLResult;
                        if (!GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadKeys, this.graphQLResult);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
