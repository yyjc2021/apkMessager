package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4V implements InterfaceC36431HSl, Serializable, Cloneable {
    public String blurredImageUri;
    public Long imageId;
    public String messageId;
    public Boolean shouldShow;
    public C35827H3r threadKey;
    public static final C58942lE A04 = ECK.A0l();
    public static final C58942lE A02 = ECF.A0z("messageId", (byte) 11, 2);
    public static final C58942lE A01 = ECF.A0z("imageId", (byte) 10, 3);
    public static final C58942lE A03 = ECH.A0X("shouldShow", (byte) 2);
    public static final C58942lE A00 = ECH.A0Y("blurredImageUri", (byte) 11);

    public static void A00(H4V h4v) {
        if (h4v.threadKey == null) {
            throw FEj.A00(h4v);
        }
        if (h4v.messageId == null) {
            throw FEj.A02(h4v, "Required field 'messageId' was not present! Struct: ");
        }
        if (h4v.imageId == null) {
            throw FEj.A02(h4v, "Required field 'imageId' was not present! Struct: ");
        }
        if (h4v.shouldShow == null) {
            throw FEj.A02(h4v, "Required field 'shouldShow' was not present! Struct: ");
        }
        if (h4v.blurredImageUri == null) {
            throw FEj.A02(h4v, "Required field 'blurredImageUri' was not present! Struct: ");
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
            abstractC30253EFc.A0y(A04);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.imageId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.imageId);
        }
        if (this.shouldShow != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldShow);
        }
        if (this.blurredImageUri != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.blurredImageUri);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4V) {
                    H4V h4v = (H4V) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h4v.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h4v.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.imageId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h4v.imageId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Boolean bool = this.shouldShow;
                                boolean zA1S4 = AnonymousClass001.A1S(bool);
                                Boolean bool2 = h4v.shouldShow;
                                if (GTE.A07(bool, bool2, zA1S4, AnonymousClass001.A1S(bool2))) {
                                    String str3 = this.blurredImageUri;
                                    boolean zA1S5 = AnonymousClass001.A1S(str3);
                                    String str4 = h4v.blurredImageUri;
                                    if (!GTE.A0D(str3, str4, zA1S5, AnonymousClass001.A1S(str4))) {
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
        return ECK.A08(this.threadKey, this.messageId, this.imageId, this.shouldShow, this.blurredImageUri);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
