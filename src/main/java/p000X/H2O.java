package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2O implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actionTimestamp;
    public Long messageFbid;
    public Long threadFbid;
    public Long watermarkTimestamp;
    public static final C58942lE A02 = ECF.A0z("threadFbid", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0v("messageFbid", (byte) 10);
    public static final C58942lE A03 = ECK.A0w("watermarkTimestamp", (byte) 10);
    public static final C58942lE A00 = ECH.A0X("actionTimestamp", (byte) 10);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadFbid == null) {
            throw FEj.A01(this, "Required field 'threadFbid' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadFbid != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.threadFbid);
        }
        if (this.messageFbid != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.messageFbid);
        }
        if (this.watermarkTimestamp != null) {
            abstractC30253EFc.A0y(A03);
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
                if (obj instanceof H2O) {
                    H2O h2o = (H2O) obj;
                    Long l = this.threadFbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h2o.threadFbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.messageFbid;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = h2o.messageFbid;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            Long l5 = this.watermarkTimestamp;
                            boolean zA1S3 = AnonymousClass001.A1S(l5);
                            Long l6 = h2o.watermarkTimestamp;
                            if (GTE.A0B(l5, l6, zA1S3, AnonymousClass001.A1S(l6))) {
                                Long l7 = this.actionTimestamp;
                                boolean zA1S4 = AnonymousClass001.A1S(l7);
                                Long l8 = h2o.actionTimestamp;
                                if (!GTE.A0B(l7, l8, zA1S4, AnonymousClass001.A1S(l8))) {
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
        return ECK.A07(this.threadFbid, this.messageFbid, this.watermarkTimestamp, this.actionTimestamp);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
