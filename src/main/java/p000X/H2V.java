package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2V implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long assetId;
    public String assetType;
    public String assetUri;
    public H5I initialStateBounds;
    public static final C58942lE A00 = ECF.A0z("assetId", (byte) 10, 1);
    public static final C58942lE A03 = ECF.A0z("initialStateBounds", (byte) 12, 2);
    public static final C58942lE A02 = ECF.A0z("assetUri", (byte) 11, 3);
    public static final C58942lE A01 = ECH.A0X("assetType", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.assetId == null) {
            throw FEj.A02(this, "Required field 'assetId' was not present! Struct: ");
        }
        if (this.initialStateBounds == null) {
            throw FEj.A02(this, "Required field 'initialStateBounds' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.assetId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.assetId);
        }
        if (this.initialStateBounds != null) {
            abstractC30253EFc.A0y(A03);
            this.initialStateBounds.DM3(abstractC30253EFc);
        }
        if (this.assetUri != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.assetUri);
        }
        if (this.assetType != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.assetType);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2V) {
                    H2V h2v = (H2V) obj;
                    Long l = this.assetId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h2v.assetId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        H5I h5i = this.initialStateBounds;
                        boolean zA1S2 = AnonymousClass001.A1S(h5i);
                        H5I h5i2 = h2v.initialStateBounds;
                        if (GTE.A05(h5i, h5i2, zA1S2, AnonymousClass001.A1S(h5i2))) {
                            String str = this.assetUri;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h2v.assetUri;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                String str3 = this.assetType;
                                boolean zA1S4 = AnonymousClass001.A1S(str3);
                                String str4 = h2v.assetType;
                                if (!GTE.A0D(str3, str4, zA1S4, AnonymousClass001.A1S(str4))) {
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
        return ECK.A07(this.assetId, this.initialStateBounds, this.assetUri, this.assetType);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
