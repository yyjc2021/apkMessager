package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H45 implements InterfaceC36431HSl, Serializable, Cloneable {
    public List newMagicWords;
    public List removedMagicWords;
    public C35827H3r threadKey;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("newMagicWords", (byte) 15, 2);
    public static final C58942lE A01 = ECK.A0w("removedMagicWords", (byte) 15);

    public static void A00(H45 h45) {
        if (h45.threadKey == null) {
            throw FEj.A00(h45);
        }
        if (h45.newMagicWords == null) {
            throw FEj.A02(h45, "Required field 'newMagicWords' was not present! Struct: ");
        }
        if (h45.removedMagicWords == null) {
            throw FEj.A02(h45, "Required field 'removedMagicWords' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A02);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.newMagicWords != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.newMagicWords);
            Iterator it = this.newMagicWords.iterator();
            while (it.hasNext()) {
                ((H2T) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.removedMagicWords != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.removedMagicWords);
            Iterator it2 = this.removedMagicWords.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H45) {
                    H45 h45 = (H45) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h45.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        List list = this.newMagicWords;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = h45.newMagicWords;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            List list3 = this.removedMagicWords;
                            boolean zA1S3 = AnonymousClass001.A1S(list3);
                            List list4 = h45.removedMagicWords;
                            if (!GTE.A0E(list3, list4, zA1S3, AnonymousClass001.A1S(list4))) {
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
        return ECK.A06(this.threadKey, this.newMagicWords, this.removedMagicWords);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
