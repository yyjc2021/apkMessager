package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4I implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbId;
    public String messageId;
    public C35827H3r threadKey;
    public Long timestamp;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A01 = ECK.A0k();
    public static final C58942lE A00 = ECF.A0z("actorFbId", (byte) 10, 3);
    public static final C58942lE A03 = ECH.A0X("timestamp", (byte) 10);

    public static void A00(H4I h4i) {
        if (h4i.threadKey == null) {
            throw FEj.A00(h4i);
        }
        if (h4i.messageId == null) {
            throw FEj.A02(h4i, "Required field 'messageId' was not present! Struct: ");
        }
        if (h4i.actorFbId == null) {
            throw FEj.A02(h4i, "Required field 'actorFbId' was not present! Struct: ");
        }
        if (h4i.timestamp == null) {
            throw FEj.A02(h4i, "Required field 'timestamp' was not present! Struct: ");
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
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4I) {
                    H4I h4i = (H4I) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h4i.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h4i.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.actorFbId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h4i.actorFbId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.timestamp;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = h4i.timestamp;
                                if (!GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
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
        return ECK.A07(this.threadKey, this.messageId, this.actorFbId, this.timestamp);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
