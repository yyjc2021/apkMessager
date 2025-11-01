package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4E implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean isThreadCurrentlyHandledByAiAgent;
    public Long pageId;
    public C35827H3r threadKey;
    public Long userId;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A03 = ECF.A0z("userId", (byte) 10, 2);
    public static final C58942lE A01 = ECK.A0w("pageId", (byte) 10);
    public static final C58942lE A00 = ECH.A0X("isThreadCurrentlyHandledByAiAgent", (byte) 2);

    public static void A00(H4E h4e) {
        if (h4e.threadKey == null) {
            throw FEj.A00(h4e);
        }
        if (h4e.userId == null) {
            throw FEj.A02(h4e, "Required field 'userId' was not present! Struct: ");
        }
        if (h4e.pageId == null) {
            throw FEj.A02(h4e, "Required field 'pageId' was not present! Struct: ");
        }
        if (h4e.isThreadCurrentlyHandledByAiAgent == null) {
            throw FEj.A02(h4e, "Required field 'isThreadCurrentlyHandledByAiAgent' was not present! Struct: ");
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
        if (this.userId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.userId);
        }
        if (this.pageId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.pageId);
        }
        if (this.isThreadCurrentlyHandledByAiAgent != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isThreadCurrentlyHandledByAiAgent);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4E) {
                    H4E h4e = (H4E) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h4e.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.userId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h4e.userId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Long l3 = this.pageId;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = h4e.pageId;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                Boolean bool = this.isThreadCurrentlyHandledByAiAgent;
                                boolean zA1S4 = AnonymousClass001.A1S(bool);
                                Boolean bool2 = h4e.isThreadCurrentlyHandledByAiAgent;
                                if (!GTE.A07(bool, bool2, zA1S4, AnonymousClass001.A1S(bool2))) {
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
        return ECK.A07(this.threadKey, this.userId, this.pageId, this.isThreadCurrentlyHandledByAiAgent);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
