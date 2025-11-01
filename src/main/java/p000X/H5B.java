package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class H5B implements InterfaceC36431HSl, Serializable, Cloneable {
    public String classifier;
    public String conversionType;
    public Double currencyAmount;
    public String currencyCode;
    public String icebreakerKey;
    public String icebreakerMessage;
    public Boolean isEligible;
    public String pageReply;
    public C35827H3r threadkey;
    public Long timestamp;
    public String triggerId;
    public String upsellDescription;
    public String upsellPrimaryButtonText;
    public String upsellPrimaryButtonUri;
    public String upsellSecondaryButtonText;
    public String upsellTitle;
    public static final C58942lE A08 = ECF.A0z("threadkey", (byte) 12, 1);
    public static final C58942lE A06 = ECK.A0u("isEligible");
    public static final C58942lE A01 = ECF.A0z("conversionType", (byte) 11, 3);
    public static final C58942lE A03 = ECF.A0z("currencyCode", (byte) 11, 4);
    public static final C58942lE A02 = ECH.A0Y("currencyAmount", (byte) 4);
    public static final C58942lE A09 = ECF.A0z("timestamp", (byte) 10, 6);
    public static final C58942lE A00 = ECH.A0a("classifier", (byte) 11);
    public static final C58942lE A07 = ECK.A0x("pageReply", (byte) 11);
    public static final C58942lE A04 = ECH.A0b("icebreakerKey", (byte) 11);
    public static final C58942lE A05 = ECF.A0z("icebreakerMessage", (byte) 11, 10);
    public static final C58942lE A0A = new C58942lE("triggerId", (byte) 11, 11);
    public static final C58942lE A0F = ECF.A0z("upsellTitle", (byte) 11, 12);
    public static final C58942lE A0B = ECH.A0c("upsellDescription", (byte) 11);
    public static final C58942lE A0C = ECK.A0y("upsellPrimaryButtonText", (byte) 11);
    public static final C58942lE A0E = ECF.A0z("upsellSecondaryButtonText", (byte) 11, 15);
    public static final C58942lE A0D = ECK.A0z("upsellPrimaryButtonUri", (byte) 11);

    public static void A00(H5B h5b) {
        if (h5b.threadkey == null) {
            throw FEj.A02(h5b, "Required field 'threadkey' was not present! Struct: ");
        }
        if (h5b.isEligible == null) {
            throw FEj.A02(h5b, "Required field 'isEligible' was not present! Struct: ");
        }
        if (h5b.conversionType == null) {
            throw FEj.A02(h5b, "Required field 'conversionType' was not present! Struct: ");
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
        if (this.threadkey != null) {
            abstractC30253EFc.A0y(A08);
            this.threadkey.DM3(abstractC30253EFc);
        }
        if (this.isEligible != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isEligible);
        }
        if (this.conversionType != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.conversionType);
        }
        if (this.currencyCode != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.currencyCode);
        }
        if (this.currencyAmount != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A0u(this.currencyAmount.doubleValue());
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A09);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.classifier != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.classifier);
        }
        if (this.pageReply != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.pageReply);
        }
        if (this.icebreakerKey != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.icebreakerKey);
        }
        if (this.icebreakerMessage != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.icebreakerMessage);
        }
        if (this.triggerId != null) {
            abstractC30253EFc.A0y(A0A);
            abstractC30253EFc.A12(this.triggerId);
        }
        if (this.upsellTitle != null) {
            abstractC30253EFc.A0y(A0F);
            abstractC30253EFc.A12(this.upsellTitle);
        }
        if (this.upsellDescription != null) {
            abstractC30253EFc.A0y(A0B);
            abstractC30253EFc.A12(this.upsellDescription);
        }
        if (this.upsellPrimaryButtonText != null) {
            abstractC30253EFc.A0y(A0C);
            abstractC30253EFc.A12(this.upsellPrimaryButtonText);
        }
        if (this.upsellSecondaryButtonText != null) {
            abstractC30253EFc.A0y(A0E);
            abstractC30253EFc.A12(this.upsellSecondaryButtonText);
        }
        if (this.upsellPrimaryButtonUri != null) {
            abstractC30253EFc.A0y(A0D);
            abstractC30253EFc.A12(this.upsellPrimaryButtonUri);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5B) {
                    H5B h5b = (H5B) obj;
                    C35827H3r c35827H3r = this.threadkey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h5b.threadkey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Boolean bool = this.isEligible;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = h5b.isEligible;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            String str = this.conversionType;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h5b.conversionType;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                String str3 = this.currencyCode;
                                boolean zA1S4 = AnonymousClass001.A1S(str3);
                                String str4 = h5b.currencyCode;
                                if (GTE.A0D(str3, str4, zA1S4, AnonymousClass001.A1S(str4))) {
                                    Double d = this.currencyAmount;
                                    boolean zA1S5 = AnonymousClass001.A1S(d);
                                    Double d2 = h5b.currencyAmount;
                                    if (GTE.A08(d, d2, zA1S5, AnonymousClass001.A1S(d2))) {
                                        Long l = this.timestamp;
                                        boolean zA1S6 = AnonymousClass001.A1S(l);
                                        Long l2 = h5b.timestamp;
                                        if (GTE.A0B(l, l2, zA1S6, AnonymousClass001.A1S(l2))) {
                                            String str5 = this.classifier;
                                            boolean zA1S7 = AnonymousClass001.A1S(str5);
                                            String str6 = h5b.classifier;
                                            if (GTE.A0D(str5, str6, zA1S7, AnonymousClass001.A1S(str6))) {
                                                String str7 = this.pageReply;
                                                boolean zA1S8 = AnonymousClass001.A1S(str7);
                                                String str8 = h5b.pageReply;
                                                if (GTE.A0D(str7, str8, zA1S8, AnonymousClass001.A1S(str8))) {
                                                    String str9 = this.icebreakerKey;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str9);
                                                    String str10 = h5b.icebreakerKey;
                                                    if (GTE.A0D(str9, str10, zA1S9, AnonymousClass001.A1S(str10))) {
                                                        String str11 = this.icebreakerMessage;
                                                        boolean zA1S10 = AnonymousClass001.A1S(str11);
                                                        String str12 = h5b.icebreakerMessage;
                                                        if (GTE.A0D(str11, str12, zA1S10, AnonymousClass001.A1S(str12))) {
                                                            String str13 = this.triggerId;
                                                            boolean zA1S11 = AnonymousClass001.A1S(str13);
                                                            String str14 = h5b.triggerId;
                                                            if (GTE.A0D(str13, str14, zA1S11, AnonymousClass001.A1S(str14))) {
                                                                String str15 = this.upsellTitle;
                                                                boolean zA1S12 = AnonymousClass001.A1S(str15);
                                                                String str16 = h5b.upsellTitle;
                                                                if (GTE.A0D(str15, str16, zA1S12, AnonymousClass001.A1S(str16))) {
                                                                    String str17 = this.upsellDescription;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(str17);
                                                                    String str18 = h5b.upsellDescription;
                                                                    if (GTE.A0D(str17, str18, zA1S13, AnonymousClass001.A1S(str18))) {
                                                                        String str19 = this.upsellPrimaryButtonText;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(str19);
                                                                        String str20 = h5b.upsellPrimaryButtonText;
                                                                        if (GTE.A0D(str19, str20, zA1S14, AnonymousClass001.A1S(str20))) {
                                                                            String str21 = this.upsellSecondaryButtonText;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(str21);
                                                                            String str22 = h5b.upsellSecondaryButtonText;
                                                                            if (GTE.A0D(str21, str22, zA1S15, AnonymousClass001.A1S(str22))) {
                                                                                String str23 = this.upsellPrimaryButtonUri;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(str23);
                                                                                String str24 = h5b.upsellPrimaryButtonUri;
                                                                                if (!GTE.A0D(str23, str24, zA1S16, AnonymousClass001.A1S(str24))) {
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
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.threadkey, this.isEligible, this.conversionType, this.currencyCode, this.currencyAmount, this.timestamp, this.classifier, this.pageReply, this.icebreakerKey, this.icebreakerMessage, this.triggerId, this.upsellTitle, this.upsellDescription, this.upsellPrimaryButtonText, this.upsellSecondaryButtonText, this.upsellPrimaryButtonUri});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
