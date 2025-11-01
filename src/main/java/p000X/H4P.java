package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4P implements InterfaceC36431HSl, Serializable, Cloneable {
    public String integrityContextIdentifier;
    public H5I linkStickerBounds;
    public String linkStickerStyle;
    public String linkStickerUrl;
    public static final C58942lE A03 = ECF.A0z("linkStickerUrl", (byte) 11, 1);
    public static final C58942lE A02 = ECK.A0v("linkStickerStyle", (byte) 11);
    public static final C58942lE A01 = ECF.A0z("linkStickerBounds", (byte) 12, 3);
    public static final C58942lE A00 = ECH.A0X("integrityContextIdentifier", (byte) 11);

    public static void A00(H4P h4p) {
        if (h4p.linkStickerUrl == null) {
            throw FEj.A02(h4p, "Required field 'linkStickerUrl' was not present! Struct: ");
        }
        if (h4p.linkStickerStyle == null) {
            throw FEj.A02(h4p, "Required field 'linkStickerStyle' was not present! Struct: ");
        }
        if (h4p.linkStickerBounds == null) {
            throw FEj.A02(h4p, "Required field 'linkStickerBounds' was not present! Struct: ");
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
        if (this.linkStickerUrl != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.linkStickerUrl);
        }
        if (this.linkStickerStyle != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.linkStickerStyle);
        }
        if (this.linkStickerBounds != null) {
            abstractC30253EFc.A0y(A01);
            this.linkStickerBounds.DM3(abstractC30253EFc);
        }
        if (this.integrityContextIdentifier != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.integrityContextIdentifier);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4P) {
                    H4P h4p = (H4P) obj;
                    String str = this.linkStickerUrl;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h4p.linkStickerUrl;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.linkStickerStyle;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h4p.linkStickerStyle;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            H5I h5i = this.linkStickerBounds;
                            boolean zA1S3 = AnonymousClass001.A1S(h5i);
                            H5I h5i2 = h4p.linkStickerBounds;
                            if (GTE.A05(h5i, h5i2, zA1S3, AnonymousClass001.A1S(h5i2))) {
                                String str5 = this.integrityContextIdentifier;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = h4p.integrityContextIdentifier;
                                if (!GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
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
        return ECK.A07(this.linkStickerUrl, this.linkStickerStyle, this.linkStickerBounds, this.integrityContextIdentifier);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
