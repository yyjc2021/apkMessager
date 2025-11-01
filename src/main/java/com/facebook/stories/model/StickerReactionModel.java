package com.facebook.stories.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECG;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class StickerReactionModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(41);
    public String A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[Catch: Exception -> 0x0055, TRY_LEAVE, TryCatch #0 {Exception -> 0x0055, blocks: (B:3:0x0003, B:5:0x000b, B:13:0x002a, B:15:0x0032, B:19:0x003f, B:10:0x001d, B:12:0x0025, B:16:0x0036), top: B:25:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 3355) {
                            if (iA03 == 1315628960 && strA1q.equals("asset_url")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("id")) {
                            strA0z = ECH.A0z(abstractC78133k5, "id");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, StickerReactionModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            StickerReactionModel stickerReactionModel = new StickerReactionModel();
            stickerReactionModel.A00 = strA04;
            C2N6.A07(strA0z, "id");
            stickerReactionModel.A01 = strA0z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return stickerReactionModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StickerReactionModel stickerReactionModel = (StickerReactionModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "asset_url", stickerReactionModel.A00);
            AbstractC39481nm.A0E(c4mk, "id", stickerReactionModel.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StickerReactionModel) {
                StickerReactionModel stickerReactionModel = (StickerReactionModel) obj;
                if (!C24750yX.areEqual(this.A00, stickerReactionModel.A00) || !C24750yX.areEqual(this.A01, stickerReactionModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ECK.A1N(parcel, this.A00);
        parcel.writeString(this.A01);
    }
}
