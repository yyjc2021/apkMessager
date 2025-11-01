package com.facebook.goodwill.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class GoodwillInspirationComposerLoggingParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(90);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x0035, B:16:0x003d, B:17:0x0042, B:19:0x004a, B:20:0x004f, B:22:0x0057, B:23:0x005c, B:25:0x0064, B:26:0x0069, B:28:0x0071, B:29:0x0076, B:31:0x007e, B:32:0x0083, B:34:0x008b, B:35:0x0090, B:37:0x0098, B:8:0x001f), top: B:43:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA046 = null;
            String strA047 = null;
            String strA048 = null;
            String strA049 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1541669273:
                                if (!strA0q.equals("goodwill_promotion_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1065320916:
                                if (strA0q.equals("post_graph_q_l_id")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -983473963:
                                if (strA0q.equals("goodwill_story_id")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -225321868:
                                if (strA0q.equals("goodwill_story_type")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 308174970:
                                if (strA0q.equals("goodwill_campaign_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 519650475:
                                if (strA0q.equals("goodwill_share_source")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 531712199:
                                if (strA0q.equals("shared_text")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 678284739:
                                if (strA0q.equals("archived_story_card_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2086029455:
                                if (strA0q.equals("goodwill_promo_metadata")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, GoodwillInspirationComposerLoggingParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            GoodwillInspirationComposerLoggingParams goodwillInspirationComposerLoggingParams = new GoodwillInspirationComposerLoggingParams();
            goodwillInspirationComposerLoggingParams.A00 = strA04;
            goodwillInspirationComposerLoggingParams.A01 = strA042;
            goodwillInspirationComposerLoggingParams.A02 = strA043;
            goodwillInspirationComposerLoggingParams.A03 = strA044;
            goodwillInspirationComposerLoggingParams.A04 = strA045;
            goodwillInspirationComposerLoggingParams.A05 = strA046;
            goodwillInspirationComposerLoggingParams.A06 = strA047;
            goodwillInspirationComposerLoggingParams.A07 = strA048;
            goodwillInspirationComposerLoggingParams.A08 = strA049;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return goodwillInspirationComposerLoggingParams;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            GoodwillInspirationComposerLoggingParams goodwillInspirationComposerLoggingParams = (GoodwillInspirationComposerLoggingParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "archived_story_card_id", goodwillInspirationComposerLoggingParams.A00);
            AbstractC39481nm.A0E(c4mk, "goodwill_campaign_id", goodwillInspirationComposerLoggingParams.A01);
            AbstractC39481nm.A0E(c4mk, "goodwill_promo_metadata", goodwillInspirationComposerLoggingParams.A02);
            AbstractC39481nm.A0E(c4mk, "goodwill_promotion_id", goodwillInspirationComposerLoggingParams.A03);
            AbstractC39481nm.A0E(c4mk, "goodwill_share_source", goodwillInspirationComposerLoggingParams.A04);
            AbstractC39481nm.A0E(c4mk, "goodwill_story_id", goodwillInspirationComposerLoggingParams.A05);
            AbstractC39481nm.A0E(c4mk, "goodwill_story_type", goodwillInspirationComposerLoggingParams.A06);
            AbstractC39481nm.A0E(c4mk, "post_graph_q_l_id", goodwillInspirationComposerLoggingParams.A07);
            AbstractC39481nm.A0E(c4mk, "shared_text", goodwillInspirationComposerLoggingParams.A08);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GoodwillInspirationComposerLoggingParams) {
                GoodwillInspirationComposerLoggingParams goodwillInspirationComposerLoggingParams = (GoodwillInspirationComposerLoggingParams) obj;
                if (!C24750yX.areEqual(this.A00, goodwillInspirationComposerLoggingParams.A00) || !C24750yX.areEqual(this.A01, goodwillInspirationComposerLoggingParams.A01) || !C24750yX.areEqual(this.A02, goodwillInspirationComposerLoggingParams.A02) || !C24750yX.areEqual(this.A03, goodwillInspirationComposerLoggingParams.A03) || !C24750yX.areEqual(this.A04, goodwillInspirationComposerLoggingParams.A04) || !C24750yX.areEqual(this.A05, goodwillInspirationComposerLoggingParams.A05) || !C24750yX.areEqual(this.A06, goodwillInspirationComposerLoggingParams.A06) || !C24750yX.areEqual(this.A07, goodwillInspirationComposerLoggingParams.A07) || !C24750yX.areEqual(this.A08, goodwillInspirationComposerLoggingParams.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GoodwillInspirationComposerLoggingParams{archivedStoryCardId=");
        sbA0k.append(this.A00);
        sbA0k.append(", goodwillCampaignId=");
        sbA0k.append(this.A01);
        sbA0k.append(", goodwillPromoMetadata=");
        sbA0k.append(this.A02);
        sbA0k.append(", goodwillPromotionId=");
        sbA0k.append(this.A03);
        sbA0k.append(", goodwillShareSource=");
        sbA0k.append(this.A04);
        sbA0k.append(", goodwillStoryId=");
        sbA0k.append(this.A05);
        sbA0k.append(", goodwillStoryType=");
        sbA0k.append(this.A06);
        sbA0k.append(", postGraphQLId=");
        sbA0k.append(this.A07);
        sbA0k.append(", sharedText=");
        return AbstractC165647oU.A0b(this.A08, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        String str = this.A08;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
