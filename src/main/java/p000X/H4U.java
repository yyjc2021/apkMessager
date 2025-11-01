package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4U implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actionTimestamp;
    public Long actorFbid;
    public Long messageFbid;
    public Long threadFbid;
    public Long watermarkTimestamp;
    public static final C58942lE A01 = ECF.A0z("actorFbid", (byte) 10, 1);
    public static final C58942lE A03 = ECK.A0v("threadFbid", (byte) 10);
    public static final C58942lE A02 = ECK.A0w("messageFbid", (byte) 10);
    public static final C58942lE A04 = ECH.A0X("watermarkTimestamp", (byte) 10);
    public static final C58942lE A00 = ECH.A0Y("actionTimestamp", (byte) 10);

    public static void A00(H4U h4u) {
        if (h4u.actorFbid == null) {
            throw FEj.A02(h4u, "Required field 'actorFbid' was not present! Struct: ");
        }
        if (h4u.threadFbid == null) {
            throw FEj.A02(h4u, "Required field 'threadFbid' was not present! Struct: ");
        }
        if (h4u.watermarkTimestamp == null) {
            throw FEj.A02(h4u, "Required field 'watermarkTimestamp' was not present! Struct: ");
        }
        if (h4u.actionTimestamp == null) {
            throw FEj.A02(h4u, "Required field 'actionTimestamp' was not present! Struct: ");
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
        if (this.actorFbid != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.actorFbid);
        }
        if (this.threadFbid != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.threadFbid);
        }
        if (this.messageFbid != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.messageFbid);
        }
        if (this.watermarkTimestamp != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.watermarkTimestamp);
        }
        if (this.actionTimestamp != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actionTimestamp);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4U) {
                    H4U h4u = (H4U) obj;
                    Long l = this.actorFbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h4u.actorFbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.threadFbid;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = h4u.threadFbid;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            Long l5 = this.messageFbid;
                            boolean zA1S3 = AnonymousClass001.A1S(l5);
                            Long l6 = h4u.messageFbid;
                            if (GTE.A0B(l5, l6, zA1S3, AnonymousClass001.A1S(l6))) {
                                Long l7 = this.watermarkTimestamp;
                                boolean zA1S4 = AnonymousClass001.A1S(l7);
                                Long l8 = h4u.watermarkTimestamp;
                                if (GTE.A0B(l7, l8, zA1S4, AnonymousClass001.A1S(l8))) {
                                    Long l9 = this.actionTimestamp;
                                    boolean zA1S5 = AnonymousClass001.A1S(l9);
                                    Long l10 = h4u.actionTimestamp;
                                    if (!GTE.A0B(l9, l10, zA1S5, AnonymousClass001.A1S(l10))) {
                                    }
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
        return ECK.A08(this.actorFbid, this.threadFbid, this.messageFbid, this.watermarkTimestamp, this.actionTimestamp);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
