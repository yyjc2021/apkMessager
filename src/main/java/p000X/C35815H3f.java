package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H3f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35815H3f implements InterfaceC36431HSl, Serializable, Cloneable {
    public String accessibilityLabel;
    public Long avatarStickerId;
    public String imageUrl;
    public Long imageUrlExpirationTimestamp;
    public String imageUrlMimeType;
    public Long instructionKeyId;
    public String instructionKeyName;
    public Long stickerId;
    public Long templateId;
    public String templateName;
    public C35827H3r threadKey;
    public String thumbnailImageUrl;
    public Long thumbnailImageUrlExpirationTimestamp;
    public String thumbnailImageUrlMimeType;
    public static final C58942lE A0A = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A05 = ECF.A0z("instructionKeyId", (byte) 10, 2);
    public static final C58942lE A06 = ECF.A0z("instructionKeyName", (byte) 11, 3);
    public static final C58942lE A08 = ECH.A0X("templateId", (byte) 10);
    public static final C58942lE A09 = ECH.A0Y("templateName", (byte) 11);
    public static final C58942lE A07 = ECH.A0Z("stickerId", (byte) 10);
    public static final C58942lE A01 = ECH.A0a("avatarStickerId", (byte) 10);
    public static final C58942lE A03 = ECK.A0x("imageUrl", (byte) 11);
    public static final C58942lE A04 = ECH.A0b("imageUrlMimeType", (byte) 11);
    public static final C58942lE A02 = new C58942lE("imageUrlExpirationTimestamp", (byte) 10, 10);
    public static final C58942lE A0C = new C58942lE("thumbnailImageUrl", (byte) 11, 11);
    public static final C58942lE A0D = ECF.A0z("thumbnailImageUrlMimeType", (byte) 11, 12);
    public static final C58942lE A0B = ECH.A0c("thumbnailImageUrlExpirationTimestamp", (byte) 10);
    public static final C58942lE A00 = ECK.A0y("accessibilityLabel", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A01(this, "Required field 'threadKey' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0A);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.instructionKeyId != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.instructionKeyId);
        }
        if (this.instructionKeyName != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.instructionKeyName);
        }
        if (this.templateId != null) {
            abstractC30253EFc.A0y(A08);
            C18Q.A0T(abstractC30253EFc, this.templateId);
        }
        if (this.templateName != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.templateName);
        }
        if (this.stickerId != null) {
            abstractC30253EFc.A0y(A07);
            C18Q.A0T(abstractC30253EFc, this.stickerId);
        }
        if (this.avatarStickerId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.avatarStickerId);
        }
        if (this.imageUrl != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.imageUrl);
        }
        if (this.imageUrlMimeType != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.imageUrlMimeType);
        }
        if (this.imageUrlExpirationTimestamp != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.imageUrlExpirationTimestamp);
        }
        if (this.thumbnailImageUrl != null) {
            abstractC30253EFc.A0y(A0C);
            abstractC30253EFc.A12(this.thumbnailImageUrl);
        }
        if (this.thumbnailImageUrlMimeType != null) {
            abstractC30253EFc.A0y(A0D);
            abstractC30253EFc.A12(this.thumbnailImageUrlMimeType);
        }
        if (this.thumbnailImageUrlExpirationTimestamp != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.thumbnailImageUrlExpirationTimestamp);
        }
        if (this.accessibilityLabel != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.accessibilityLabel);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35815H3f) {
                    C35815H3f c35815H3f = (C35815H3f) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35815H3f.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.instructionKeyId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35815H3f.instructionKeyId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str = this.instructionKeyName;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = c35815H3f.instructionKeyName;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                Long l3 = this.templateId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = c35815H3f.templateId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    String str3 = this.templateName;
                                    boolean zA1S5 = AnonymousClass001.A1S(str3);
                                    String str4 = c35815H3f.templateName;
                                    if (GTE.A0D(str3, str4, zA1S5, AnonymousClass001.A1S(str4))) {
                                        Long l5 = this.stickerId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = c35815H3f.stickerId;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            Long l7 = this.avatarStickerId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l7);
                                            Long l8 = c35815H3f.avatarStickerId;
                                            if (GTE.A0B(l7, l8, zA1S7, AnonymousClass001.A1S(l8))) {
                                                String str5 = this.imageUrl;
                                                boolean zA1S8 = AnonymousClass001.A1S(str5);
                                                String str6 = c35815H3f.imageUrl;
                                                if (GTE.A0D(str5, str6, zA1S8, AnonymousClass001.A1S(str6))) {
                                                    String str7 = this.imageUrlMimeType;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str7);
                                                    String str8 = c35815H3f.imageUrlMimeType;
                                                    if (GTE.A0D(str7, str8, zA1S9, AnonymousClass001.A1S(str8))) {
                                                        Long l9 = this.imageUrlExpirationTimestamp;
                                                        boolean zA1S10 = AnonymousClass001.A1S(l9);
                                                        Long l10 = c35815H3f.imageUrlExpirationTimestamp;
                                                        if (GTE.A0B(l9, l10, zA1S10, AnonymousClass001.A1S(l10))) {
                                                            String str9 = this.thumbnailImageUrl;
                                                            boolean zA1S11 = AnonymousClass001.A1S(str9);
                                                            String str10 = c35815H3f.thumbnailImageUrl;
                                                            if (GTE.A0D(str9, str10, zA1S11, AnonymousClass001.A1S(str10))) {
                                                                String str11 = this.thumbnailImageUrlMimeType;
                                                                boolean zA1S12 = AnonymousClass001.A1S(str11);
                                                                String str12 = c35815H3f.thumbnailImageUrlMimeType;
                                                                if (GTE.A0D(str11, str12, zA1S12, AnonymousClass001.A1S(str12))) {
                                                                    Long l11 = this.thumbnailImageUrlExpirationTimestamp;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(l11);
                                                                    Long l12 = c35815H3f.thumbnailImageUrlExpirationTimestamp;
                                                                    if (GTE.A0B(l11, l12, zA1S13, AnonymousClass001.A1S(l12))) {
                                                                        String str13 = this.accessibilityLabel;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(str13);
                                                                        String str14 = c35815H3f.accessibilityLabel;
                                                                        if (!GTE.A0D(str13, str14, zA1S14, AnonymousClass001.A1S(str14))) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.instructionKeyId, this.instructionKeyName, this.templateId, this.templateName, this.stickerId, this.avatarStickerId, this.imageUrl, this.imageUrlMimeType, this.imageUrlExpirationTimestamp, this.thumbnailImageUrl, this.thumbnailImageUrlMimeType, this.thumbnailImageUrlExpirationTimestamp, this.accessibilityLabel});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
