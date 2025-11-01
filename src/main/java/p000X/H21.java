package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H21 implements InterfaceC36431HSl, Serializable, Cloneable {
    public H2A bakedView;
    public C35816H3g extensibleMetadata;
    public C35854H4s messageMetadata;
    public static final C58942lE A02 = ECF.A0z("messageMetadata", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0v("bakedView", (byte) 12);
    public static final C58942lE A01 = ECK.A0w("extensibleMetadata", (byte) 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.messageMetadata == null) {
            throw FEj.A01(this, "Required field 'messageMetadata' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.messageMetadata != null) {
            abstractC30253EFc.A0y(A02);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.bakedView != null) {
            abstractC30253EFc.A0y(A00);
            this.bakedView.DM3(abstractC30253EFc);
        }
        if (this.extensibleMetadata != null) {
            abstractC30253EFc.A0y(A01);
            this.extensibleMetadata.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H21) {
                    H21 h21 = (H21) obj;
                    C35854H4s c35854H4s = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(c35854H4s);
                    C35854H4s c35854H4s2 = h21.messageMetadata;
                    if (GTE.A05(c35854H4s, c35854H4s2, zA1S, AnonymousClass001.A1S(c35854H4s2))) {
                        H2A h2a = this.bakedView;
                        boolean zA1S2 = AnonymousClass001.A1S(h2a);
                        H2A h2a2 = h21.bakedView;
                        if (GTE.A05(h2a, h2a2, zA1S2, AnonymousClass001.A1S(h2a2))) {
                            C35816H3g c35816H3g = this.extensibleMetadata;
                            boolean zA1S3 = AnonymousClass001.A1S(c35816H3g);
                            C35816H3g c35816H3g2 = h21.extensibleMetadata;
                            if (!GTE.A05(c35816H3g, c35816H3g2, zA1S3, AnonymousClass001.A1S(c35816H3g2))) {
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
        return ECK.A06(this.messageMetadata, this.bakedView, this.extensibleMetadata);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
