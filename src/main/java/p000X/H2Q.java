package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2Q implements InterfaceC36431HSl, Serializable, Cloneable {
    public FEk eventMetadata;
    public H1M eventPayload;
    public Long mediaId;
    public C35827H3r threadKey;
    public static final C58942lE A03 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A02 = ECF.A0z("mediaId", (byte) 10, 2);
    public static final C58942lE A00 = ECK.A0w("eventMetadata", (byte) 12);
    public static final C58942lE A01 = ECH.A0X("eventPayload", (byte) 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.mediaId == null) {
            throw FEj.A02(this, "Required field 'mediaId' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A03);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.mediaId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.mediaId);
        }
        if (this.eventMetadata != null) {
            abstractC30253EFc.A0y(A00);
            this.eventMetadata.DM3(abstractC30253EFc);
        }
        if (this.eventPayload != null) {
            abstractC30253EFc.A0y(A01);
            this.eventPayload.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2Q) {
                    H2Q h2q = (H2Q) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h2q.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.mediaId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h2q.mediaId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            FEk fEk = this.eventMetadata;
                            boolean zA1S3 = AnonymousClass001.A1S(fEk);
                            FEk fEk2 = h2q.eventMetadata;
                            if (GTE.A05(fEk, fEk2, zA1S3, AnonymousClass001.A1S(fEk2))) {
                                H1M h1m = this.eventPayload;
                                boolean zA1S4 = AnonymousClass001.A1S(h1m);
                                H1M h1m2 = h2q.eventPayload;
                                if (!GTE.A05(h1m, h1m2, zA1S4, AnonymousClass001.A1S(h1m2))) {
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
        return ECK.A07(this.threadKey, this.mediaId, this.eventMetadata, this.eventPayload);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
