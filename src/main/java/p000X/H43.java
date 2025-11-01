package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H43 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbId;
    public String rsvpStatus;
    public C35827H3r threadKey;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("actorFbId", (byte) 10, 2);
    public static final C58942lE A01 = ECK.A12("rsvpStatus", HIL.A00(8), (byte) 11);

    public static void A00(H43 h43) {
        if (h43.threadKey == null) {
            throw FEj.A00(h43);
        }
        if (h43.actorFbId == null) {
            throw FEj.A02(h43, "Required field 'actorFbId' was not present! Struct: ");
        }
        if (h43.rsvpStatus == null) {
            throw FEj.A02(h43, "Required field 'rsvpStatus' was not present! Struct: ");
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
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.rsvpStatus != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.rsvpStatus);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H43) {
                    H43 h43 = (H43) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h43.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.actorFbId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h43.actorFbId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str = this.rsvpStatus;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h43.rsvpStatus;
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
        return ECK.A06(this.threadKey, this.actorFbId, this.rsvpStatus);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
