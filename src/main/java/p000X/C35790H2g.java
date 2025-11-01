package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H2g, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35790H2g implements InterfaceC36431HSl, Serializable, Cloneable {
    public List assets;
    public H5I bounds;
    public Long imageAssetId;
    public Long reactionStickerId;
    public String reactionStickerUri;
    public static final C58942lE A03 = ECF.A0z("reactionStickerId", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("bounds", (byte) 12, 2);
    public static final C58942lE A04 = ECF.A0z("reactionStickerUri", (byte) 11, 3);
    public static final C58942lE A00 = ECF.A0z("assets", (byte) 15, 4);
    public static final C58942lE A02 = ECH.A0Y("imageAssetId", (byte) 10);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.reactionStickerId == null) {
            throw FEj.A02(this, "Required field 'reactionStickerId' was not present! Struct: ");
        }
        if (this.bounds == null) {
            throw FEj.A02(this, "Required field 'bounds' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.reactionStickerId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.reactionStickerId);
        }
        if (this.bounds != null) {
            abstractC30253EFc.A0y(A01);
            this.bounds.DM3(abstractC30253EFc);
        }
        if (this.reactionStickerUri != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.reactionStickerUri);
        }
        if (this.assets != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.assets);
            Iterator it = this.assets.iterator();
            while (it.hasNext()) {
                ((H2V) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.imageAssetId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.imageAssetId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35790H2g) {
                    C35790H2g c35790H2g = (C35790H2g) obj;
                    Long l = this.reactionStickerId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35790H2g.reactionStickerId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        H5I h5i = this.bounds;
                        boolean zA1S2 = AnonymousClass001.A1S(h5i);
                        H5I h5i2 = c35790H2g.bounds;
                        if (GTE.A05(h5i, h5i2, zA1S2, AnonymousClass001.A1S(h5i2))) {
                            String str = this.reactionStickerUri;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = c35790H2g.reactionStickerUri;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                List list = this.assets;
                                boolean zA1S4 = AnonymousClass001.A1S(list);
                                List list2 = c35790H2g.assets;
                                if (GTE.A0E(list, list2, zA1S4, AnonymousClass001.A1S(list2))) {
                                    Long l3 = this.imageAssetId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = c35790H2g.imageAssetId;
                                    if (!GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                    }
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
        return ECK.A08(this.reactionStickerId, this.bounds, this.reactionStickerUri, this.assets, this.imageAssetId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
