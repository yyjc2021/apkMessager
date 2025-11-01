package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.TkT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59225TkT implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long amount;
    public Long amountFBDiscount;
    public Integer amountOffset;
    public String commerceOrderId;
    public String currency;
    public Long groupThreadFbId;
    public Boolean hasMemoMultimedia;
    public SYK initialStatus;
    public Long irisSeqId;
    public List irisTags;
    public String memoText;
    public Long offlineThreadingId;
    public Long platformItemId;
    public SYL receiverStatus;
    public Long recipientFbId;
    public Long requestFbId;
    public Long senderFbId;
    public SYN senderStatus;
    public Long themeId;
    public Long timestampMs;
    public Long transferFbId;
    public SY9 transferType;
    public static final C58942lE A0K = ECF.A0z("transferFbId", (byte) 10, 1);
    public static final C58942lE A0G = ECF.A0z("senderFbId", (byte) 10, 2);
    public static final C58942lE A0E = ECK.A0w("recipientFbId", (byte) 10);
    public static final C58942lE A0J = ECH.A0X("timestampMs", (byte) 10);
    public static final C58942lE A07 = ECF.A0z("initialStatus", (byte) 8, 5);
    public static final C58942lE A04 = ECF.A0z("currency", (byte) 11, 6);
    public static final C58942lE A01 = ECH.A0a("amount", (byte) 10);
    public static final C58942lE A02 = new C58942lE("amountOffset", (byte) 8, 8);
    public static final C58942lE A0B = ECH.A0b("offlineThreadingId", (byte) 10);
    public static final C58942lE A0F = new C58942lE("requestFbId", (byte) 10, 10);
    public static final C58942lE A0H = ECF.A0z("senderStatus", (byte) 8, 11);
    public static final C58942lE A0D = ECF.A0z("receiverStatus", (byte) 8, 12);
    public static final C58942lE A00 = ECF.A0z("amountFBDiscount", (byte) 10, 13);
    public static final C58942lE A03 = ECF.A0z("commerceOrderId", (byte) 11, 14);
    public static final C58942lE A0C = ECF.A0z("platformItemId", (byte) 10, 15);
    public static final C58942lE A0A = ECF.A0z("memoText", (byte) 11, 16);
    public static final C58942lE A06 = ECF.A0z("hasMemoMultimedia", (byte) 2, 17);
    public static final C58942lE A0L = ECF.A0z("transferType", (byte) 8, 18);
    public static final C58942lE A0I = ECF.A0z("themeId", (byte) 10, 19);
    public static final C58942lE A05 = ECF.A0z("groupThreadFbId", (byte) 10, 20);
    public static final C58942lE A08 = ECK.A0q();
    public static final C58942lE A09 = ECF.A0z("irisTags", (byte) 15, 1015);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.transferFbId != null) {
            abstractC30253EFc.A0y(A0K);
            C18Q.A0T(abstractC30253EFc, this.transferFbId);
        }
        if (this.senderFbId != null) {
            abstractC30253EFc.A0y(A0G);
            C18Q.A0T(abstractC30253EFc, this.senderFbId);
        }
        if (this.recipientFbId != null) {
            abstractC30253EFc.A0y(A0E);
            C18Q.A0T(abstractC30253EFc, this.recipientFbId);
        }
        if (this.timestampMs != null) {
            abstractC30253EFc.A0y(A0J);
            C18Q.A0T(abstractC30253EFc, this.timestampMs);
        }
        if (this.initialStatus != null) {
            abstractC30253EFc.A0y(A07);
            SYK syk = this.initialStatus;
            abstractC30253EFc.A0w(syk == null ? 0 : syk.value);
        }
        if (this.currency != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.currency);
        }
        if (this.amount != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.amount);
        }
        if (this.amountOffset != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.amountOffset);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.offlineThreadingId);
        }
        if (this.requestFbId != null) {
            abstractC30253EFc.A0y(A0F);
            C18Q.A0T(abstractC30253EFc, this.requestFbId);
        }
        if (this.senderStatus != null) {
            abstractC30253EFc.A0y(A0H);
            SYN syn = this.senderStatus;
            abstractC30253EFc.A0w(syn == null ? 0 : syn.value);
        }
        if (this.receiverStatus != null) {
            abstractC30253EFc.A0y(A0D);
            SYL syl = this.receiverStatus;
            abstractC30253EFc.A0w(syl == null ? 0 : syl.value);
        }
        if (this.amountFBDiscount != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.amountFBDiscount);
        }
        if (this.commerceOrderId != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.commerceOrderId);
        }
        if (this.platformItemId != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.platformItemId);
        }
        if (this.memoText != null) {
            abstractC30253EFc.A0y(A0A);
            abstractC30253EFc.A12(this.memoText);
        }
        if (this.hasMemoMultimedia != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.hasMemoMultimedia);
        }
        if (this.transferType != null) {
            abstractC30253EFc.A0y(A0L);
            SY9 sy9 = this.transferType;
            abstractC30253EFc.A0w(sy9 != null ? sy9.value : 0);
        }
        if (this.themeId != null) {
            abstractC30253EFc.A0y(A0I);
            C18Q.A0T(abstractC30253EFc, this.themeId);
        }
        if (this.groupThreadFbId != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.groupThreadFbId);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A08);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.irisTags);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59225TkT) {
                    C59225TkT c59225TkT = (C59225TkT) obj;
                    Long l = this.transferFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59225TkT.transferFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.senderFbId;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c59225TkT.senderFbId;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            Long l5 = this.recipientFbId;
                            boolean zA1S3 = AnonymousClass001.A1S(l5);
                            Long l6 = c59225TkT.recipientFbId;
                            if (GTE.A0B(l5, l6, zA1S3, AnonymousClass001.A1S(l6))) {
                                Long l7 = this.timestampMs;
                                boolean zA1S4 = AnonymousClass001.A1S(l7);
                                Long l8 = c59225TkT.timestampMs;
                                if (GTE.A0B(l7, l8, zA1S4, AnonymousClass001.A1S(l8))) {
                                    SYK syk = this.initialStatus;
                                    boolean zA1S5 = AnonymousClass001.A1S(syk);
                                    SYK syk2 = c59225TkT.initialStatus;
                                    if (GTE.A06(syk, syk2, zA1S5, AnonymousClass001.A1S(syk2))) {
                                        String str = this.currency;
                                        boolean zA1S6 = AnonymousClass001.A1S(str);
                                        String str2 = c59225TkT.currency;
                                        if (GTE.A0D(str, str2, zA1S6, AnonymousClass001.A1S(str2))) {
                                            Long l9 = this.amount;
                                            boolean zA1S7 = AnonymousClass001.A1S(l9);
                                            Long l10 = c59225TkT.amount;
                                            if (GTE.A0B(l9, l10, zA1S7, AnonymousClass001.A1S(l10))) {
                                                Integer num = this.amountOffset;
                                                boolean zA1S8 = AnonymousClass001.A1S(num);
                                                Integer num2 = c59225TkT.amountOffset;
                                                if (GTE.A0A(num, num2, zA1S8, AnonymousClass001.A1S(num2))) {
                                                    Long l11 = this.offlineThreadingId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l11);
                                                    Long l12 = c59225TkT.offlineThreadingId;
                                                    if (GTE.A0B(l11, l12, zA1S9, AnonymousClass001.A1S(l12))) {
                                                        Long l13 = this.requestFbId;
                                                        boolean zA1S10 = AnonymousClass001.A1S(l13);
                                                        Long l14 = c59225TkT.requestFbId;
                                                        if (GTE.A0B(l13, l14, zA1S10, AnonymousClass001.A1S(l14))) {
                                                            SYN syn = this.senderStatus;
                                                            boolean zA1S11 = AnonymousClass001.A1S(syn);
                                                            SYN syn2 = c59225TkT.senderStatus;
                                                            if (GTE.A06(syn, syn2, zA1S11, AnonymousClass001.A1S(syn2))) {
                                                                SYL syl = this.receiverStatus;
                                                                boolean zA1S12 = AnonymousClass001.A1S(syl);
                                                                SYL syl2 = c59225TkT.receiverStatus;
                                                                if (GTE.A06(syl, syl2, zA1S12, AnonymousClass001.A1S(syl2))) {
                                                                    Long l15 = this.amountFBDiscount;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(l15);
                                                                    Long l16 = c59225TkT.amountFBDiscount;
                                                                    if (GTE.A0B(l15, l16, zA1S13, AnonymousClass001.A1S(l16))) {
                                                                        String str3 = this.commerceOrderId;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(str3);
                                                                        String str4 = c59225TkT.commerceOrderId;
                                                                        if (GTE.A0D(str3, str4, zA1S14, AnonymousClass001.A1S(str4))) {
                                                                            Long l17 = this.platformItemId;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(l17);
                                                                            Long l18 = c59225TkT.platformItemId;
                                                                            if (GTE.A0B(l17, l18, zA1S15, AnonymousClass001.A1S(l18))) {
                                                                                String str5 = this.memoText;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(str5);
                                                                                String str6 = c59225TkT.memoText;
                                                                                if (GTE.A0D(str5, str6, zA1S16, AnonymousClass001.A1S(str6))) {
                                                                                    Boolean bool = this.hasMemoMultimedia;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(bool);
                                                                                    Boolean bool2 = c59225TkT.hasMemoMultimedia;
                                                                                    if (GTE.A07(bool, bool2, zA1S17, AnonymousClass001.A1S(bool2))) {
                                                                                        SY9 sy9 = this.transferType;
                                                                                        boolean zA1S18 = AnonymousClass001.A1S(sy9);
                                                                                        SY9 sy92 = c59225TkT.transferType;
                                                                                        if (GTE.A06(sy9, sy92, zA1S18, AnonymousClass001.A1S(sy92))) {
                                                                                            Long l19 = this.themeId;
                                                                                            boolean zA1S19 = AnonymousClass001.A1S(l19);
                                                                                            Long l20 = c59225TkT.themeId;
                                                                                            if (GTE.A0B(l19, l20, zA1S19, AnonymousClass001.A1S(l20))) {
                                                                                                Long l21 = this.groupThreadFbId;
                                                                                                boolean zA1S20 = AnonymousClass001.A1S(l21);
                                                                                                Long l22 = c59225TkT.groupThreadFbId;
                                                                                                if (GTE.A0B(l21, l22, zA1S20, AnonymousClass001.A1S(l22))) {
                                                                                                    Long l23 = this.irisSeqId;
                                                                                                    boolean zA1S21 = AnonymousClass001.A1S(l23);
                                                                                                    Long l24 = c59225TkT.irisSeqId;
                                                                                                    if (GTE.A0B(l23, l24, zA1S21, AnonymousClass001.A1S(l24))) {
                                                                                                        List list = this.irisTags;
                                                                                                        boolean zA1S22 = AnonymousClass001.A1S(list);
                                                                                                        List list2 = c59225TkT.irisTags;
                                                                                                        if (!GTE.A0E(list, list2, zA1S22, AnonymousClass001.A1S(list2))) {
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
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.transferFbId, this.senderFbId, this.recipientFbId, this.timestampMs, this.initialStatus, this.currency, this.amount, this.amountOffset, this.offlineThreadingId, this.requestFbId, this.senderStatus, this.receiverStatus, this.amountFBDiscount, this.commerceOrderId, this.platformItemId, this.memoText, this.hasMemoMultimedia, this.transferType, this.themeId, this.groupThreadFbId, this.irisSeqId, this.irisTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
