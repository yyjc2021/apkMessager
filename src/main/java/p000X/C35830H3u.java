package p000X;

import java.io.Serializable;

/* renamed from: X.H3u, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35830H3u implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long contactId;
    public Long subscribe_actor_id;
    public C35827H3r threadKey;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("contactId", (byte) 10, 2);
    public static final C58942lE A01 = ECK.A0w("subscribe_actor_id", (byte) 10);

    public static void A00(C35830H3u c35830H3u) {
        if (c35830H3u.threadKey == null) {
            throw FEj.A00(c35830H3u);
        }
        if (c35830H3u.contactId == null) {
            throw FEj.A02(c35830H3u, "Required field 'contactId' was not present! Struct: ");
        }
        if (c35830H3u.subscribe_actor_id == null) {
            throw FEj.A02(c35830H3u, "Required field 'subscribe_actor_id' was not present! Struct: ");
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
        if (this.contactId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.contactId);
        }
        if (this.subscribe_actor_id != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.subscribe_actor_id);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35830H3u) {
                    C35830H3u c35830H3u = (C35830H3u) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35830H3u.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.contactId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35830H3u.contactId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Long l3 = this.subscribe_actor_id;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c35830H3u.subscribe_actor_id;
                            if (!GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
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
        return ECK.A06(this.threadKey, this.contactId, this.subscribe_actor_id);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
