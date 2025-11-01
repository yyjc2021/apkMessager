package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2W implements InterfaceC36431HSl, Serializable, Cloneable {
    public H5I bounds;
    public Long contentId;
    public String contentTitle;
    public String contentUrl;
    public static final C58942lE A00 = ECF.A0z("bounds", (byte) 12, 1);
    public static final C58942lE A01 = ECF.A0z("contentId", (byte) 10, 2);
    public static final C58942lE A03 = ECK.A12("contentUrl", HIL.A00(41), (byte) 11);
    public static final C58942lE A02 = new C58942lE("contentTitle", HIL.A00(42), (byte) 11, 4);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.bounds == null) {
            throw FEj.A02(this, "Required field 'bounds' was not present! Struct: ");
        }
        if (this.contentId == null) {
            throw FEj.A02(this, "Required field 'contentId' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.bounds != null) {
            abstractC30253EFc.A0y(A00);
            this.bounds.DM3(abstractC30253EFc);
        }
        if (this.contentId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.contentId);
        }
        if (this.contentUrl != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.contentUrl);
        }
        if (this.contentTitle != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.contentTitle);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2W) {
                    H2W h2w = (H2W) obj;
                    H5I h5i = this.bounds;
                    boolean zA1S = AnonymousClass001.A1S(h5i);
                    H5I h5i2 = h2w.bounds;
                    if (GTE.A05(h5i, h5i2, zA1S, AnonymousClass001.A1S(h5i2))) {
                        Long l = this.contentId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h2w.contentId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str = this.contentUrl;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h2w.contentUrl;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                String str3 = this.contentTitle;
                                boolean zA1S4 = AnonymousClass001.A1S(str3);
                                String str4 = h2w.contentTitle;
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
        return ECK.A07(this.bounds, this.contentId, this.contentUrl, this.contentTitle);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
