package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H1H implements InterfaceC36431HSl, Serializable, Cloneable {
    public List bizInboxTags;
    public C35827H3r threadKey;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("bizInboxTags", (byte) 15, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.bizInboxTags == null) {
            throw FEj.A02(this, "Required field 'bizInboxTags' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.bizInboxTags != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.bizInboxTags);
            Iterator it = this.bizInboxTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1H) {
                    H1H h1h = (H1H) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h1h.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        List list = this.bizInboxTags;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = h1h.bizInboxTags;
                        if (!GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadKey, this.bizInboxTags);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
