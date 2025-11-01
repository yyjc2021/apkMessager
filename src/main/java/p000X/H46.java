package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H46 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbid;
    public Long newUnreadChatsCount;
    public Long timestamp;
    public static final C58942lE A00 = ECF.A0z("actorFbid", (byte) 10, 1);
    public static final C58942lE A02 = ECK.A0v("timestamp", (byte) 10);
    public static final C58942lE A01 = ECK.A0w("newUnreadChatsCount", (byte) 10);

    public static void A00(H46 h46) {
        if (h46.actorFbid == null) {
            throw FEj.A02(h46, "Required field 'actorFbid' was not present! Struct: ");
        }
        if (h46.timestamp == null) {
            throw FEj.A02(h46, "Required field 'timestamp' was not present! Struct: ");
        }
        if (h46.newUnreadChatsCount == null) {
            throw FEj.A02(h46, "Required field 'newUnreadChatsCount' was not present! Struct: ");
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
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbid);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.newUnreadChatsCount != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.newUnreadChatsCount);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H46) {
                    H46 h46 = (H46) obj;
                    Long l = this.actorFbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h46.actorFbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.timestamp;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = h46.timestamp;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            Long l5 = this.newUnreadChatsCount;
                            boolean zA1S3 = AnonymousClass001.A1S(l5);
                            Long l6 = h46.newUnreadChatsCount;
                            if (!GTE.A0B(l5, l6, zA1S3, AnonymousClass001.A1S(l6))) {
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
        return ECK.A06(this.actorFbid, this.timestamp, this.newUnreadChatsCount);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
