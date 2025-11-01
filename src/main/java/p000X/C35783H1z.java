package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H1z, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35783H1z implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = new C58942lE("participantsAdded", HIL.A00(2), (byte) 15, 1);
    public static final C58942lE A01 = new C58942lE("participantsRemoved", HIL.A00(3), (byte) 15, 2);
    public static final C58942lE A02 = ECF.A0z("threadKey", (byte) 12, 3);
    public List participantsAdded;
    public List participantsRemoved;
    public C35827H3r threadKey;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.participantsAdded != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.participantsAdded);
            Iterator it = this.participantsAdded.iterator();
            while (it.hasNext()) {
                ((C35855H4t) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.participantsRemoved != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.participantsRemoved);
            Iterator it2 = this.participantsRemoved.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it2);
            }
        }
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A02);
            this.threadKey.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35783H1z) {
                    C35783H1z c35783H1z = (C35783H1z) obj;
                    List list = this.participantsAdded;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = c35783H1z.participantsAdded;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        List list3 = this.participantsRemoved;
                        boolean zA1S2 = AnonymousClass001.A1S(list3);
                        List list4 = c35783H1z.participantsRemoved;
                        if (GTE.A0E(list3, list4, zA1S2, AnonymousClass001.A1S(list4))) {
                            C35827H3r c35827H3r = this.threadKey;
                            boolean zA1S3 = AnonymousClass001.A1S(c35827H3r);
                            C35827H3r c35827H3r2 = c35783H1z.threadKey;
                            if (!GTE.A05(c35827H3r, c35827H3r2, zA1S3, AnonymousClass001.A1S(c35827H3r2))) {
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
        return ECK.A06(this.participantsAdded, this.participantsRemoved, this.threadKey);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
