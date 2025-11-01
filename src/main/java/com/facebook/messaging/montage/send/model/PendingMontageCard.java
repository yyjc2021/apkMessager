package com.facebook.messaging.montage.send.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EIV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class PendingMontageCard implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(17);
    public long A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0026 A[Catch: Exception -> 0x0108, TryCatch #0 {Exception -> 0x0108, blocks: (B:3:0x000f, B:5:0x0019, B:6:0x0023, B:7:0x0026, B:11:0x0033, B:13:0x003b, B:14:0x0042, B:16:0x004a, B:17:0x004f, B:19:0x0057, B:20:0x005c, B:22:0x0064, B:23:0x0069, B:25:0x0071, B:26:0x0076, B:28:0x007e, B:29:0x0083, B:31:0x008b, B:32:0x0092, B:34:0x009a, B:35:0x009f, B:37:0x00a7, B:38:0x00af, B:40:0x00b7, B:41:0x00bd, B:43:0x00c5, B:44:0x00d0, B:46:0x00d8, B:8:0x0029), top: B:52:0x000f }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            String strA04 = null;
            boolean zA1S = false;
            ImmutableList immutableListA012 = null;
            String strA042 = null;
            ImmutableList immutableListA013 = null;
            boolean zA1S2 = false;
            String strA043 = null;
            ImmutableList immutableListA014 = null;
            String strA044 = null;
            long jA16 = 0;
            String strA045 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1394435882:
                                if (!strA1q.equals("montage_supported_features")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListA013 = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                    break;
                                }
                            case -1195408547:
                                if (strA1q.equals("sticker_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1038098060:
                                if (strA1q.equals("text_body")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -575383910:
                                if (strA1q.equals("copy_media")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -214086507:
                                if (strA1q.equals("blob_attachment_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -77047741:
                                if (strA1q.equals("montage_source")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3552281:
                                if (strA1q.equals(QplEventsProvider.TAG_IDENTIFIER)) {
                                    immutableListA014 = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                    break;
                                }
                                break;
                            case 55126294:
                                if (strA1q.equals("timestamp")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 869687578:
                                if (strA1q.equals("applied_art_ids")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                    break;
                                }
                                break;
                            case 1461608609:
                                if (strA1q.equals("scan_attachment_for_nudity")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1905753678:
                                if (strA1q.equals("offline_card_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "offlineCardId");
                                    break;
                                }
                                break;
                            case 2050018379:
                                if (strA1q.equals("montage_overlays")) {
                                    immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, MontageFeedbackOverlay.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, PendingMontageCard.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            PendingMontageCard pendingMontageCard = new PendingMontageCard();
            pendingMontageCard.A01 = immutableListA01;
            pendingMontageCard.A05 = strA04;
            pendingMontageCard.A0A = zA1S;
            pendingMontageCard.A02 = immutableListA012;
            pendingMontageCard.A06 = strA042;
            pendingMontageCard.A03 = immutableListA013;
            C2N6.A07(strA045, "offlineCardId");
            pendingMontageCard.A07 = strA045;
            pendingMontageCard.A0B = zA1S2;
            pendingMontageCard.A08 = strA043;
            pendingMontageCard.A04 = immutableListA014;
            pendingMontageCard.A09 = strA044;
            pendingMontageCard.A00 = jA16;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return pendingMontageCard;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            PendingMontageCard pendingMontageCard = (PendingMontageCard) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "applied_art_ids", pendingMontageCard.A01);
            AbstractC39481nm.A0E(c4mk, "blob_attachment_id", pendingMontageCard.A05);
            boolean z = pendingMontageCard.A0A;
            c4mk.A16("copy_media");
            c4mk.A1D(z);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "montage_overlays", pendingMontageCard.A02);
            AbstractC39481nm.A0E(c4mk, "montage_source", pendingMontageCard.A06);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "montage_supported_features", pendingMontageCard.A03);
            AbstractC39481nm.A0E(c4mk, "offline_card_id", pendingMontageCard.A07);
            boolean z2 = pendingMontageCard.A0B;
            c4mk.A16("scan_attachment_for_nudity");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "sticker_id", pendingMontageCard.A08);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, QplEventsProvider.TAG_IDENTIFIER, pendingMontageCard.A04);
            AbstractC39481nm.A0E(c4mk, "text_body", pendingMontageCard.A09);
            ECK.A1X(c4mk, "timestamp", pendingMontageCard.A00);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PendingMontageCard) {
                PendingMontageCard pendingMontageCard = (PendingMontageCard) obj;
                if (!C24750yX.areEqual(this.A01, pendingMontageCard.A01) || !C24750yX.areEqual(this.A05, pendingMontageCard.A05) || this.A0A != pendingMontageCard.A0A || !C24750yX.areEqual(this.A02, pendingMontageCard.A02) || !C24750yX.areEqual(this.A06, pendingMontageCard.A06) || !C24750yX.areEqual(this.A03, pendingMontageCard.A03) || !C24750yX.areEqual(this.A07, pendingMontageCard.A07) || this.A0B != pendingMontageCard.A0B || !C24750yX.areEqual(this.A08, pendingMontageCard.A08) || !C24750yX.areEqual(this.A04, pendingMontageCard.A04) || !C24750yX.areEqual(this.A09, pendingMontageCard.A09) || this.A00 != pendingMontageCard.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A09, C2N6.A04(this.A04, C2N6.A04(this.A08, C2N6.A02(C2N6.A04(this.A07, C2N6.A04(this.A03, C2N6.A04(this.A06, C2N6.A04(this.A02, C2N6.A02(C2N6.A04(this.A05, C2N6.A03(this.A01)), this.A0A))))), this.A0B)))), this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A0A ? 1 : 0);
        ImmutableList immutableList2 = this.A02;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                ((MontageFeedbackOverlay) c4ggA162.next()).writeToParcel(parcel, i);
            }
        }
        C18P.A10(parcel, this.A06);
        ImmutableList immutableList3 = this.A03;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
            while (c4ggA163.hasNext()) {
                C18O.A0z(parcel, c4ggA163);
            }
        }
        parcel.writeString(this.A07);
        parcel.writeInt(this.A0B ? 1 : 0);
        C18P.A10(parcel, this.A08);
        ImmutableList immutableList4 = this.A04;
        if (immutableList4 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA164 = ECK.A16(parcel, immutableList4);
            while (c4ggA164.hasNext()) {
                C18O.A0z(parcel, c4ggA164);
            }
        }
        C18P.A10(parcel, this.A09);
        parcel.writeLong(this.A00);
    }
}
