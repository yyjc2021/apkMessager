package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECF;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationWeekdayStickerModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(2);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:29:0x006a A[Catch: Exception -> 0x0074, TRY_LEAVE, TryCatch #0 {Exception -> 0x0074, blocks: (B:3:0x0005, B:5:0x000d, B:23:0x0055, B:25:0x005d, B:29:0x006a, B:14:0x0029, B:16:0x0031, B:17:0x003b, B:19:0x0043, B:20:0x0048, B:22:0x0050, B:26:0x0061), top: B:35:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            boolean zA1S = false;
            String strA0z = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 3355) {
                            if (iHashCode != 113257045) {
                                if (iHashCode != 846386620) {
                                    if (iHashCode == 1746464963 && strA0q.equals("accessibility_label")) {
                                        strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    } else {
                                        abstractC78133k5.A2B();
                                    }
                                } else if (strA0q.equals("image_asset_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "imageAssetUrl");
                                }
                            } else if (strA0q.equals("show_sticker_prompt_for_aggregation")) {
                                zA1S = abstractC78133k5.A1S();
                            }
                        } else if (strA0q.equals("id")) {
                            strA0z = ECH.A0z(abstractC78133k5, "id");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationWeekdayStickerModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationWeekdayStickerModel(strA04, strA0z, strA042, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationWeekdayStickerModel inspirationWeekdayStickerModel = (InspirationWeekdayStickerModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "accessibility_label", inspirationWeekdayStickerModel.A00);
            AbstractC39481nm.A0E(c4mk, "id", inspirationWeekdayStickerModel.A01);
            AbstractC39481nm.A0E(c4mk, "image_asset_url", inspirationWeekdayStickerModel.A02);
            AbstractC50866Og1.A1I(c4mk, "show_sticker_prompt_for_aggregation", inspirationWeekdayStickerModel.A03);
        }
    }

    public InspirationWeekdayStickerModel(String str, String str2, String str3, boolean z) {
        this.A00 = str;
        ECF.A1W(str2);
        this.A01 = str2;
        C2N6.A07(str3, "imageAssetUrl");
        this.A02 = str3;
        this.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationWeekdayStickerModel) {
                InspirationWeekdayStickerModel inspirationWeekdayStickerModel = (InspirationWeekdayStickerModel) obj;
                if (!C24750yX.areEqual(this.A00, inspirationWeekdayStickerModel.A00) || !C24750yX.areEqual(this.A01, inspirationWeekdayStickerModel.A01) || !C24750yX.areEqual(this.A02, inspirationWeekdayStickerModel.A02) || this.A03 != inspirationWeekdayStickerModel.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))), this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ECK.A1N(parcel, this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
