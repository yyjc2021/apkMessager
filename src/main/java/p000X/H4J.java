package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H4J implements InterfaceC36431HSl, Serializable, Cloneable {
    public List actions;
    public C35855H4t actor;
    public String messageId;
    public Long threadFbid;
    public static final C58942lE A03 = ECF.A0z("threadFbid", (byte) 10, 1);
    public static final C58942lE A02 = ECK.A0k();
    public static final C58942lE A01 = ECF.A0z("actor", (byte) 12, 3);
    public static final C58942lE A00 = ECF.A0z("actions", (byte) 15, 4);

    public static void A00(H4J h4j) {
        if (h4j.threadFbid == null) {
            throw FEj.A02(h4j, "Required field 'threadFbid' was not present! Struct: ");
        }
        if (h4j.messageId == null) {
            throw FEj.A02(h4j, "Required field 'messageId' was not present! Struct: ");
        }
        if (h4j.actor == null) {
            throw FEj.A02(h4j, "Required field 'actor' was not present! Struct: ");
        }
        if (h4j.actions == null) {
            throw FEj.A02(h4j, "Required field 'actions' was not present! Struct: ");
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
        if (this.threadFbid != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.threadFbid);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.actor != null) {
            abstractC30253EFc.A0y(A01);
            this.actor.DM3(abstractC30253EFc);
        }
        if (this.actions != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.actions);
            Iterator it = this.actions.iterator();
            while (it.hasNext()) {
                ((H29) it.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4J) {
                    H4J h4j = (H4J) obj;
                    Long l = this.threadFbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h4j.threadFbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h4j.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            C35855H4t c35855H4t = this.actor;
                            boolean zA1S3 = AnonymousClass001.A1S(c35855H4t);
                            C35855H4t c35855H4t2 = h4j.actor;
                            if (GTE.A05(c35855H4t, c35855H4t2, zA1S3, AnonymousClass001.A1S(c35855H4t2))) {
                                List list = this.actions;
                                boolean zA1S4 = AnonymousClass001.A1S(list);
                                List list2 = h4j.actions;
                                if (!GTE.A0E(list, list2, zA1S4, AnonymousClass001.A1S(list2))) {
                                }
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
        return ECK.A07(this.threadFbid, this.messageId, this.actor, this.actions);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
