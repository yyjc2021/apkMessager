package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Tka, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59232Tka implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long amount;
    public Integer amountOffset;
    public String currency;
    public Long groupThreadFbId;
    public Boolean hasMemoMultimedia;
    public MLI initialStatus;
    public Long irisSeqId;
    public List irisTags;
    public String memoText;
    public Long offlineThreadingId;
    public Long requestFbId;
    public Long requesteeFbId;
    public Long requesterFbId;
    public Long themeId;
    public Long timestampMs;
    public static final C58942lE A0C = ECF.A0z("requestFbId", (byte) 10, 1);
    public static final C58942lE A0B = ECF.A0z("requesterFbId", (byte) 10, 2);
    public static final C58942lE A0A = ECK.A0w("requesteeFbId", (byte) 10);
    public static final C58942lE A0E = ECH.A0X("timestampMs", (byte) 10);
    public static final C58942lE A05 = ECF.A0z("initialStatus", (byte) 8, 5);
    public static final C58942lE A02 = ECF.A0z("currency", (byte) 11, 6);
    public static final C58942lE A00 = ECH.A0a("amount", (byte) 10);
    public static final C58942lE A01 = new C58942lE("amountOffset", (byte) 8, 8);
    public static final C58942lE A09 = ECH.A0b("offlineThreadingId", (byte) 10);
    public static final C58942lE A08 = ECF.A0z("memoText", (byte) 11, 10);
    public static final C58942lE A04 = ECF.A0z("hasMemoMultimedia", (byte) 2, 11);
    public static final C58942lE A0D = ECF.A0z("themeId", (byte) 10, 12);
    public static final C58942lE A03 = ECF.A0z("groupThreadFbId", (byte) 10, 13);
    public static final C58942lE A06 = ECK.A0q();
    public static final C58942lE A07 = AbstractC56226RyZ.A0a();

    public static void A00(C59232Tka c59232Tka) {
        if (c59232Tka.requestFbId == null) {
            throw FEj.A02(c59232Tka, "Required field 'requestFbId' was not present! Struct: ");
        }
        if (c59232Tka.requesterFbId == null) {
            throw FEj.A02(c59232Tka, "Required field 'requesterFbId' was not present! Struct: ");
        }
        if (c59232Tka.requesteeFbId == null) {
            throw FEj.A02(c59232Tka, "Required field 'requesteeFbId' was not present! Struct: ");
        }
        if (c59232Tka.timestampMs == null) {
            throw FEj.A02(c59232Tka, "Required field 'timestampMs' was not present! Struct: ");
        }
        if (c59232Tka.initialStatus == null) {
            throw FEj.A02(c59232Tka, "Required field 'initialStatus' was not present! Struct: ");
        }
        if (c59232Tka.currency == null) {
            throw FEj.A02(c59232Tka, "Required field 'currency' was not present! Struct: ");
        }
        if (c59232Tka.amount == null) {
            throw FEj.A02(c59232Tka, "Required field 'amount' was not present! Struct: ");
        }
        if (c59232Tka.amountOffset == null) {
            throw FEj.A02(c59232Tka, "Required field 'amountOffset' was not present! Struct: ");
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
        if (this.requestFbId != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.requestFbId);
        }
        if (this.requesterFbId != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.requesterFbId);
        }
        if (this.requesteeFbId != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.requesteeFbId);
        }
        if (this.timestampMs != null) {
            abstractC30253EFc.A0y(A0E);
            C18Q.A0T(abstractC30253EFc, this.timestampMs);
        }
        if (this.initialStatus != null) {
            abstractC30253EFc.A0y(A05);
            MLI mli = this.initialStatus;
            abstractC30253EFc.A0w(mli == null ? 0 : mli.value);
        }
        if (this.currency != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.currency);
        }
        if (this.amount != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.amount);
        }
        if (this.amountOffset != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.amountOffset);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A09);
            C18Q.A0T(abstractC30253EFc, this.offlineThreadingId);
        }
        if (this.memoText != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.memoText);
        }
        if (this.hasMemoMultimedia != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.hasMemoMultimedia);
        }
        if (this.themeId != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.themeId);
        }
        if (this.groupThreadFbId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.groupThreadFbId);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A07);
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
                if (obj instanceof C59232Tka) {
                    C59232Tka c59232Tka = (C59232Tka) obj;
                    Long l = this.requestFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59232Tka.requestFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.requesterFbId;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c59232Tka.requesterFbId;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            Long l5 = this.requesteeFbId;
                            boolean zA1S3 = AnonymousClass001.A1S(l5);
                            Long l6 = c59232Tka.requesteeFbId;
                            if (GTE.A0B(l5, l6, zA1S3, AnonymousClass001.A1S(l6))) {
                                Long l7 = this.timestampMs;
                                boolean zA1S4 = AnonymousClass001.A1S(l7);
                                Long l8 = c59232Tka.timestampMs;
                                if (GTE.A0B(l7, l8, zA1S4, AnonymousClass001.A1S(l8))) {
                                    MLI mli = this.initialStatus;
                                    boolean zA1S5 = AnonymousClass001.A1S(mli);
                                    MLI mli2 = c59232Tka.initialStatus;
                                    if (GTE.A06(mli, mli2, zA1S5, AnonymousClass001.A1S(mli2))) {
                                        String str = this.currency;
                                        boolean zA1S6 = AnonymousClass001.A1S(str);
                                        String str2 = c59232Tka.currency;
                                        if (GTE.A0D(str, str2, zA1S6, AnonymousClass001.A1S(str2))) {
                                            Long l9 = this.amount;
                                            boolean zA1S7 = AnonymousClass001.A1S(l9);
                                            Long l10 = c59232Tka.amount;
                                            if (GTE.A0B(l9, l10, zA1S7, AnonymousClass001.A1S(l10))) {
                                                Integer num = this.amountOffset;
                                                boolean zA1S8 = AnonymousClass001.A1S(num);
                                                Integer num2 = c59232Tka.amountOffset;
                                                if (GTE.A0A(num, num2, zA1S8, AnonymousClass001.A1S(num2))) {
                                                    Long l11 = this.offlineThreadingId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l11);
                                                    Long l12 = c59232Tka.offlineThreadingId;
                                                    if (GTE.A0B(l11, l12, zA1S9, AnonymousClass001.A1S(l12))) {
                                                        String str3 = this.memoText;
                                                        boolean zA1S10 = AnonymousClass001.A1S(str3);
                                                        String str4 = c59232Tka.memoText;
                                                        if (GTE.A0D(str3, str4, zA1S10, AnonymousClass001.A1S(str4))) {
                                                            Boolean bool = this.hasMemoMultimedia;
                                                            boolean zA1S11 = AnonymousClass001.A1S(bool);
                                                            Boolean bool2 = c59232Tka.hasMemoMultimedia;
                                                            if (GTE.A07(bool, bool2, zA1S11, AnonymousClass001.A1S(bool2))) {
                                                                Long l13 = this.themeId;
                                                                boolean zA1S12 = AnonymousClass001.A1S(l13);
                                                                Long l14 = c59232Tka.themeId;
                                                                if (GTE.A0B(l13, l14, zA1S12, AnonymousClass001.A1S(l14))) {
                                                                    Long l15 = this.groupThreadFbId;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(l15);
                                                                    Long l16 = c59232Tka.groupThreadFbId;
                                                                    if (GTE.A0B(l15, l16, zA1S13, AnonymousClass001.A1S(l16))) {
                                                                        Long l17 = this.irisSeqId;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(l17);
                                                                        Long l18 = c59232Tka.irisSeqId;
                                                                        if (GTE.A0B(l17, l18, zA1S14, AnonymousClass001.A1S(l18))) {
                                                                            List list = this.irisTags;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(list);
                                                                            List list2 = c59232Tka.irisTags;
                                                                            if (!GTE.A0E(list, list2, zA1S15, AnonymousClass001.A1S(list2))) {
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
        return Arrays.deepHashCode(new Object[]{this.requestFbId, this.requesterFbId, this.requesteeFbId, this.timestampMs, this.initialStatus, this.currency, this.amount, this.amountOffset, this.offlineThreadingId, this.memoText, this.hasMemoMultimedia, this.themeId, this.groupThreadFbId, this.irisSeqId, this.irisTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
