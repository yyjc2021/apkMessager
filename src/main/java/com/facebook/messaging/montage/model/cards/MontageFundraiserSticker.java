package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECF;
import p000X.ECG;
import p000X.ECK;
import p000X.EIV;
import p000X.EnumC39391nP;
import p000X.GBY;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class MontageFundraiserSticker implements Parcelable {
    public static volatile MontageStickerOverlayBounds A0C;
    public static final Parcelable.Creator CREATOR = EIV.A00(3);
    public double A00;
    public MontageStickerOverlayBounds A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public Set A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0034, B:16:0x003c, B:17:0x0043, B:19:0x004b, B:20:0x0057, B:22:0x005f, B:23:0x0066, B:25:0x006e, B:26:0x0078, B:28:0x0080, B:29:0x0087, B:31:0x008f, B:32:0x0096, B:34:0x009e, B:35:0x00a6, B:37:0x00ae, B:38:0x00b6, B:40:0x00be, B:41:0x00c6, B:43:0x00ce, B:8:0x001b), top: B:49:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            GBY gby = new GBY();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2077350418:
                                if (!strA1q.equals("fundraiser_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    gby.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1304921495:
                                if (strA1q.equals("campaign_title")) {
                                    gby.A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -832833298:
                                if (strA1q.equals("montage_sticker_overlay_bounds")) {
                                    gby.A00((MontageStickerOverlayBounds) AbstractC39481nm.A03(abstractC78133k5, c4mv, MontageStickerOverlayBounds.class));
                                    break;
                                }
                                break;
                            case -60537909:
                                if (strA1q.equals("fundraiser_progress_text")) {
                                    gby.A05 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA1q.equals("id")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    gby.A08 = strA04;
                                    C2N6.A07(strA04, "id");
                                    break;
                                }
                                break;
                            case 109780401:
                                if (strA1q.equals("style")) {
                                    gby.A0A = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 506959956:
                                if (strA1q.equals("beneficiary_type")) {
                                    gby.A03 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 557119639:
                                if (strA1q.equals("owner_name")) {
                                    gby.A09 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 874230974:
                                if (strA1q.equals("beneficiary_profile_picture_url")) {
                                    gby.A02 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1022072288:
                                if (strA1q.equals("percent_goal_reached")) {
                                    gby.A00 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 1074807569:
                                if (strA1q.equals("fundraiser_sticker_id")) {
                                    gby.A06 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageFundraiserSticker.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MontageFundraiserSticker(gby);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageFundraiserSticker montageFundraiserSticker = (MontageFundraiserSticker) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "beneficiary_profile_picture_url", montageFundraiserSticker.A02);
            AbstractC39481nm.A0E(c4mk, "beneficiary_type", montageFundraiserSticker.A03);
            AbstractC39481nm.A0E(c4mk, "campaign_title", montageFundraiserSticker.A04);
            AbstractC39481nm.A0E(c4mk, "fundraiser_progress_text", montageFundraiserSticker.A05);
            AbstractC39481nm.A0E(c4mk, "fundraiser_sticker_id", montageFundraiserSticker.A06);
            AbstractC39481nm.A0E(c4mk, "fundraiser_type", montageFundraiserSticker.A07);
            AbstractC39481nm.A0E(c4mk, "id", montageFundraiserSticker.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageFundraiserSticker.A00(), "montage_sticker_overlay_bounds");
            AbstractC39481nm.A0E(c4mk, "owner_name", montageFundraiserSticker.A09);
            double d = montageFundraiserSticker.A00;
            c4mk.A16("percent_goal_reached");
            c4mk.A0o(d);
            AbstractC39481nm.A0E(c4mk, "style", montageFundraiserSticker.A0A);
            c4mk.A0j();
        }
    }

    public MontageFundraiserSticker(GBY gby) {
        this.A02 = gby.A02;
        this.A03 = gby.A03;
        this.A04 = gby.A04;
        this.A05 = gby.A05;
        this.A06 = gby.A06;
        this.A07 = gby.A07;
        String str = gby.A08;
        ECF.A1W(str);
        this.A08 = str;
        this.A01 = gby.A01;
        this.A09 = gby.A09;
        this.A00 = gby.A00;
        this.A0A = gby.A0A;
        this.A0B = Collections.unmodifiableSet(gby.A0B);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public MontageStickerOverlayBounds A00() {
        if (this.A0B.contains("montageStickerOverlayBounds")) {
            return this.A01;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = ECK.A0Z();
                }
            }
        }
        return A0C;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageFundraiserSticker) {
                MontageFundraiserSticker montageFundraiserSticker = (MontageFundraiserSticker) obj;
                if (!C24750yX.areEqual(this.A02, montageFundraiserSticker.A02) || !C24750yX.areEqual(this.A03, montageFundraiserSticker.A03) || !C24750yX.areEqual(this.A04, montageFundraiserSticker.A04) || !C24750yX.areEqual(this.A05, montageFundraiserSticker.A05) || !C24750yX.areEqual(this.A06, montageFundraiserSticker.A06) || !C24750yX.areEqual(this.A07, montageFundraiserSticker.A07) || !C24750yX.areEqual(this.A08, montageFundraiserSticker.A08) || !C24750yX.areEqual(A00(), montageFundraiserSticker.A00()) || !C24750yX.areEqual(this.A09, montageFundraiserSticker.A09) || this.A00 != montageFundraiserSticker.A00 || !C24750yX.areEqual(this.A0A, montageFundraiserSticker.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, C2N6.A00(this.A00, C2N6.A04(this.A09, C2N6.A04(A00(), C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A03(this.A02)))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeString(this.A08);
        ECK.A1M(parcel, this.A01, i);
        C18P.A10(parcel, this.A09);
        parcel.writeDouble(this.A00);
        C18P.A10(parcel, this.A0A);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0B);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
