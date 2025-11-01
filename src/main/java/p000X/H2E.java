package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H2E implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECK.A0j();
    public static final C58942lE A01 = ECF.A0z("fontAsset", (byte) 12, 2);
    public static final C58942lE A02 = ECF.A0z("reactionAssets", (byte) 15, 3);
    public Long fbid;
    public H4R fontAsset;
    public List reactionAssets;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.fbid == null) {
            throw FEj.A01(this, "Required field 'fbid' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.fbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.fbid);
        }
        if (this.fontAsset != null) {
            abstractC30253EFc.A0y(A01);
            this.fontAsset.DM3(abstractC30253EFc);
        }
        if (this.reactionAssets != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.reactionAssets);
            Iterator it = this.reactionAssets.iterator();
            while (it.hasNext()) {
                ((C35836H4a) it.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2E) {
                    H2E h2e = (H2E) obj;
                    Long l = this.fbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h2e.fbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        H4R h4r = this.fontAsset;
                        boolean zA1S2 = AnonymousClass001.A1S(h4r);
                        H4R h4r2 = h2e.fontAsset;
                        if (GTE.A05(h4r, h4r2, zA1S2, AnonymousClass001.A1S(h4r2))) {
                            List list = this.reactionAssets;
                            boolean zA1S3 = AnonymousClass001.A1S(list);
                            List list2 = h2e.reactionAssets;
                            if (!GTE.A0E(list, list2, zA1S3, AnonymousClass001.A1S(list2))) {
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
        return ECK.A06(this.fbid, this.fontAsset, this.reactionAssets);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
