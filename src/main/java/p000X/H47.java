package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H47 implements InterfaceC36431HSl, Serializable, Cloneable {
    public List newPinnedMessages;
    public List removedPinnedMessages;
    public C35827H3r threadKey;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("newPinnedMessages", (byte) 15, 2);
    public static final C58942lE A01 = ECK.A0w("removedPinnedMessages", (byte) 15);

    public static void A00(H47 h47) {
        if (h47.threadKey == null) {
            throw FEj.A00(h47);
        }
        if (h47.newPinnedMessages == null) {
            throw FEj.A02(h47, "Required field 'newPinnedMessages' was not present! Struct: ");
        }
        if (h47.removedPinnedMessages == null) {
            throw FEj.A02(h47, "Required field 'removedPinnedMessages' was not present! Struct: ");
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
        if (this.newPinnedMessages != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.newPinnedMessages, (byte) 12);
            Iterator it = this.newPinnedMessages.iterator();
            while (it.hasNext()) {
                ((C35765H1h) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.removedPinnedMessages != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.removedPinnedMessages, (byte) 12);
            Iterator it2 = this.removedPinnedMessages.iterator();
            while (it2.hasNext()) {
                ((C35732H0a) it2.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H47) {
                    H47 h47 = (H47) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h47.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        List list = this.newPinnedMessages;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = h47.newPinnedMessages;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            List list3 = this.removedPinnedMessages;
                            boolean zA1S3 = AnonymousClass001.A1S(list3);
                            List list4 = h47.removedPinnedMessages;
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
        return ECK.A06(this.threadKey, this.newPinnedMessages, this.removedPinnedMessages);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
