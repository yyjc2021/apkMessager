package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H44 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbid;
    public String groupsSyncStatus;
    public C35827H3r threadKey;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("actorFbid", (byte) 10, 2);
    public static final C58942lE A01 = ECF.A0z("groupsSyncStatus", (byte) 11, 3);

    public static void A00(H44 h44) {
        if (h44.threadKey == null) {
            throw FEj.A00(h44);
        }
        if (h44.actorFbid == null) {
            throw FEj.A02(h44, "Required field 'actorFbid' was not present! Struct: ");
        }
        if (h44.groupsSyncStatus == null) {
            throw FEj.A02(h44, "Required field 'groupsSyncStatus' was not present! Struct: ");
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
        if (this.actorFbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbid);
        }
        if (this.groupsSyncStatus != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.groupsSyncStatus);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H44) {
                    H44 h44 = (H44) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h44.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.actorFbid;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h44.actorFbid;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str = this.groupsSyncStatus;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h44.groupsSyncStatus;
                            if (!GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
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
        return ECK.A06(this.threadKey, this.actorFbid, this.groupsSyncStatus);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
