package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H1L implements InterfaceC36431HSl, Serializable, Cloneable {
    public List participantsSubscribeMetadadta;
    public C35827H3r threadKey;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("participantsSubscribeMetadadta", (byte) 15, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.participantsSubscribeMetadadta == null) {
            throw FEj.A02(this, "Required field 'participantsSubscribeMetadadta' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.participantsSubscribeMetadadta != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.participantsSubscribeMetadadta);
            Iterator it = this.participantsSubscribeMetadadta.iterator();
            while (it.hasNext()) {
                ((H4Q) it.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1L) {
                    H1L h1l = (H1L) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h1l.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        List list = this.participantsSubscribeMetadadta;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = h1l.participantsSubscribeMetadadta;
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
        return ECK.A05(this.threadKey, this.participantsSubscribeMetadadta);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
