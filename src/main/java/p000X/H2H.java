package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2H implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("coordinates", (byte) 12, 1);
    public static final C58942lE A01 = ECK.A0u("isCurrentLocation");
    public static final C58942lE A02 = ECF.A0z("placeId", (byte) 10, 3);
    public H2F coordinates;
    public Boolean isCurrentLocation;
    public Long placeId;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.coordinates != null) {
            abstractC30253EFc.A0y(A00);
            this.coordinates.DM3(abstractC30253EFc);
        }
        if (this.isCurrentLocation != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isCurrentLocation);
        }
        if (this.placeId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.placeId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2H) {
                    H2H h2h = (H2H) obj;
                    H2F h2f = this.coordinates;
                    boolean zA1S = AnonymousClass001.A1S(h2f);
                    H2F h2f2 = h2h.coordinates;
                    if (GTE.A05(h2f, h2f2, zA1S, AnonymousClass001.A1S(h2f2))) {
                        Boolean bool = this.isCurrentLocation;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = h2h.isCurrentLocation;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            Long l = this.placeId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h2h.placeId;
                            if (!GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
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
        return ECK.A06(this.coordinates, this.isCurrentLocation, this.placeId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
