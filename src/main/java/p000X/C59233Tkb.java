package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Tkb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59233Tkb implements InterfaceC36431HSl, Serializable, Cloneable {
    public SYH availability;
    public Long buyerFbId;
    public String currency;
    public String groupName;
    public Long groupThreadFbId;
    public Long irisSeqId;
    public List irisTags;
    public String locationName;
    public String name;
    public List photoFbIds;
    public Long platformContextFbId;
    public Long platformItemFbId;
    public Long priceAmount;
    public Integer priceAmountOffset;
    public String referenceURL;
    public Long sellerFbId;
    public Boolean shouldShowPayOption;
    public Boolean shouldShowToBuyer;
    public Boolean shouldShowToSeller;
    public Long timestampMs;
    public static final C58942lE A0B = ECF.A0z("platformItemFbId", (byte) 10, 1);
    public static final C58942lE A0F = ECF.A0z("sellerFbId", (byte) 10, 2);
    public static final C58942lE A01 = ECK.A0w("buyerFbId", (byte) 10);
    public static final C58942lE A0I = ECH.A0X("shouldShowToSeller", (byte) 2);
    public static final C58942lE A0H = ECH.A0Y("shouldShowToBuyer", (byte) 2);
    public static final C58942lE A0J = ECH.A0Z("timestampMs", (byte) 10);
    public static final C58942lE A08 = ECF.A0z("name", (byte) 11, 7);
    public static final C58942lE A02 = ECF.A0z("currency", (byte) 11, 8);
    public static final C58942lE A0C = ECH.A0b("priceAmount", (byte) 10);
    public static final C58942lE A0D = ECF.A0z("priceAmountOffset", (byte) 8, 10);
    public static final C58942lE A00 = ECF.A0z("availability", (byte) 8, 11);
    public static final C58942lE A0E = ECF.A0z("referenceURL", (byte) 11, 12);
    public static final C58942lE A09 = ECF.A0z("photoFbIds", (byte) 15, 13);
    public static final C58942lE A0A = ECF.A0z("platformContextFbId", (byte) 10, 14);
    public static final C58942lE A0G = ECF.A0z("shouldShowPayOption", (byte) 2, 15);
    public static final C58942lE A04 = ECF.A0z("groupThreadFbId", (byte) 10, 16);
    public static final C58942lE A03 = ECF.A0z("groupName", (byte) 11, 17);
    public static final C58942lE A07 = ECF.A0z("locationName", (byte) 11, 18);
    public static final C58942lE A05 = ECK.A0q();
    public static final C58942lE A06 = ECF.A0z("irisTags", (byte) 15, 1015);

    public static void A00(C59233Tkb c59233Tkb) {
        if (c59233Tkb.platformItemFbId == null) {
            throw FEj.A02(c59233Tkb, "Required field 'platformItemFbId' was not present! Struct: ");
        }
        if (c59233Tkb.sellerFbId == null) {
            throw FEj.A02(c59233Tkb, "Required field 'sellerFbId' was not present! Struct: ");
        }
        if (c59233Tkb.buyerFbId == null) {
            throw FEj.A02(c59233Tkb, "Required field 'buyerFbId' was not present! Struct: ");
        }
        if (c59233Tkb.shouldShowToSeller == null) {
            throw FEj.A02(c59233Tkb, "Required field 'shouldShowToSeller' was not present! Struct: ");
        }
        if (c59233Tkb.shouldShowToBuyer == null) {
            throw FEj.A02(c59233Tkb, "Required field 'shouldShowToBuyer' was not present! Struct: ");
        }
        if (c59233Tkb.timestampMs == null) {
            throw FEj.A02(c59233Tkb, "Required field 'timestampMs' was not present! Struct: ");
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
        if (this.platformItemFbId != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.platformItemFbId);
        }
        if (this.sellerFbId != null) {
            abstractC30253EFc.A0y(A0F);
            C18Q.A0T(abstractC30253EFc, this.sellerFbId);
        }
        if (this.buyerFbId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.buyerFbId);
        }
        if (this.shouldShowToSeller != null) {
            abstractC30253EFc.A0y(A0I);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldShowToSeller);
        }
        if (this.shouldShowToBuyer != null) {
            abstractC30253EFc.A0y(A0H);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldShowToBuyer);
        }
        if (this.timestampMs != null) {
            abstractC30253EFc.A0y(A0J);
            C18Q.A0T(abstractC30253EFc, this.timestampMs);
        }
        if (this.name != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.name);
        }
        if (this.currency != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.currency);
        }
        if (this.priceAmount != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.priceAmount);
        }
        if (this.priceAmountOffset != null) {
            abstractC30253EFc.A0y(A0D);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.priceAmountOffset);
        }
        if (this.availability != null) {
            abstractC30253EFc.A0y(A00);
            SYH syh = this.availability;
            abstractC30253EFc.A0w(syh == null ? 0 : syh.value);
        }
        if (this.referenceURL != null) {
            abstractC30253EFc.A0y(A0E);
            abstractC30253EFc.A12(this.referenceURL);
        }
        if (this.photoFbIds != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.photoFbIds);
            Iterator it = this.photoFbIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.platformContextFbId != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.platformContextFbId);
        }
        if (this.shouldShowPayOption != null) {
            abstractC30253EFc.A0y(A0G);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldShowPayOption);
        }
        if (this.groupThreadFbId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.groupThreadFbId);
        }
        if (this.groupName != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.groupName);
        }
        if (this.locationName != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.locationName);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.irisTags);
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59233Tkb) {
                    C59233Tkb c59233Tkb = (C59233Tkb) obj;
                    Long l = this.platformItemFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59233Tkb.platformItemFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.sellerFbId;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c59233Tkb.sellerFbId;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            Long l5 = this.buyerFbId;
                            boolean zA1S3 = AnonymousClass001.A1S(l5);
                            Long l6 = c59233Tkb.buyerFbId;
                            if (GTE.A0B(l5, l6, zA1S3, AnonymousClass001.A1S(l6))) {
                                Boolean bool = this.shouldShowToSeller;
                                boolean zA1S4 = AnonymousClass001.A1S(bool);
                                Boolean bool2 = c59233Tkb.shouldShowToSeller;
                                if (GTE.A07(bool, bool2, zA1S4, AnonymousClass001.A1S(bool2))) {
                                    Boolean bool3 = this.shouldShowToBuyer;
                                    boolean zA1S5 = AnonymousClass001.A1S(bool3);
                                    Boolean bool4 = c59233Tkb.shouldShowToBuyer;
                                    if (GTE.A07(bool3, bool4, zA1S5, AnonymousClass001.A1S(bool4))) {
                                        Long l7 = this.timestampMs;
                                        boolean zA1S6 = AnonymousClass001.A1S(l7);
                                        Long l8 = c59233Tkb.timestampMs;
                                        if (GTE.A0B(l7, l8, zA1S6, AnonymousClass001.A1S(l8))) {
                                            String str = this.name;
                                            boolean zA1S7 = AnonymousClass001.A1S(str);
                                            String str2 = c59233Tkb.name;
                                            if (GTE.A0D(str, str2, zA1S7, AnonymousClass001.A1S(str2))) {
                                                String str3 = this.currency;
                                                boolean zA1S8 = AnonymousClass001.A1S(str3);
                                                String str4 = c59233Tkb.currency;
                                                if (GTE.A0D(str3, str4, zA1S8, AnonymousClass001.A1S(str4))) {
                                                    Long l9 = this.priceAmount;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l9);
                                                    Long l10 = c59233Tkb.priceAmount;
                                                    if (GTE.A0B(l9, l10, zA1S9, AnonymousClass001.A1S(l10))) {
                                                        Integer num = this.priceAmountOffset;
                                                        boolean zA1S10 = AnonymousClass001.A1S(num);
                                                        Integer num2 = c59233Tkb.priceAmountOffset;
                                                        if (GTE.A0A(num, num2, zA1S10, AnonymousClass001.A1S(num2))) {
                                                            SYH syh = this.availability;
                                                            boolean zA1S11 = AnonymousClass001.A1S(syh);
                                                            SYH syh2 = c59233Tkb.availability;
                                                            if (GTE.A06(syh, syh2, zA1S11, AnonymousClass001.A1S(syh2))) {
                                                                String str5 = this.referenceURL;
                                                                boolean zA1S12 = AnonymousClass001.A1S(str5);
                                                                String str6 = c59233Tkb.referenceURL;
                                                                if (GTE.A0D(str5, str6, zA1S12, AnonymousClass001.A1S(str6))) {
                                                                    List list = this.photoFbIds;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list);
                                                                    List list2 = c59233Tkb.photoFbIds;
                                                                    if (GTE.A0E(list, list2, zA1S13, AnonymousClass001.A1S(list2))) {
                                                                        Long l11 = this.platformContextFbId;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(l11);
                                                                        Long l12 = c59233Tkb.platformContextFbId;
                                                                        if (GTE.A0B(l11, l12, zA1S14, AnonymousClass001.A1S(l12))) {
                                                                            Boolean bool5 = this.shouldShowPayOption;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(bool5);
                                                                            Boolean bool6 = c59233Tkb.shouldShowPayOption;
                                                                            if (GTE.A07(bool5, bool6, zA1S15, AnonymousClass001.A1S(bool6))) {
                                                                                Long l13 = this.groupThreadFbId;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(l13);
                                                                                Long l14 = c59233Tkb.groupThreadFbId;
                                                                                if (GTE.A0B(l13, l14, zA1S16, AnonymousClass001.A1S(l14))) {
                                                                                    String str7 = this.groupName;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(str7);
                                                                                    String str8 = c59233Tkb.groupName;
                                                                                    if (GTE.A0D(str7, str8, zA1S17, AnonymousClass001.A1S(str8))) {
                                                                                        String str9 = this.locationName;
                                                                                        boolean zA1S18 = AnonymousClass001.A1S(str9);
                                                                                        String str10 = c59233Tkb.locationName;
                                                                                        if (GTE.A0D(str9, str10, zA1S18, AnonymousClass001.A1S(str10))) {
                                                                                            Long l15 = this.irisSeqId;
                                                                                            boolean zA1S19 = AnonymousClass001.A1S(l15);
                                                                                            Long l16 = c59233Tkb.irisSeqId;
                                                                                            if (GTE.A0B(l15, l16, zA1S19, AnonymousClass001.A1S(l16))) {
                                                                                                List list3 = this.irisTags;
                                                                                                boolean zA1S20 = AnonymousClass001.A1S(list3);
                                                                                                List list4 = c59233Tkb.irisTags;
                                                                                                if (!GTE.A0E(list3, list4, zA1S20, AnonymousClass001.A1S(list4))) {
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
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.platformItemFbId, this.sellerFbId, this.buyerFbId, this.shouldShowToSeller, this.shouldShowToBuyer, this.timestampMs, this.name, this.currency, this.priceAmount, this.priceAmountOffset, this.availability, this.referenceURL, this.photoFbIds, this.platformContextFbId, this.shouldShowPayOption, this.groupThreadFbId, this.groupName, this.locationName, this.irisSeqId, this.irisTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
