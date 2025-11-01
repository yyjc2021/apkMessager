package com.facebook.messaging.montage.forked.viewer.model;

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
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.EDQ;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class ReactionStickerModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(71);
    public String A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[Catch: Exception -> 0x007c, TRY_LEAVE, TryCatch #0 {Exception -> 0x007c, blocks: (B:3:0x0004, B:5:0x000c, B:18:0x0047, B:20:0x004f, B:24:0x005c, B:12:0x0023, B:14:0x002b, B:15:0x0035, B:17:0x003d, B:21:0x0053), top: B:30:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA0z = "";
            String strA04 = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1712611956) {
                            if (iA03 != -109978597) {
                                if (iA03 == 3355 && strA1q.equals("id")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "id");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("static_uri")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA04, "staticUri");
                            }
                        } else if (strA1q.equals("sticker_asset_id")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA042, "stickerAssetId");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ReactionStickerModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ReactionStickerModel reactionStickerModel = new ReactionStickerModel();
            ECF.A1W(strA0z);
            reactionStickerModel.A00 = strA0z;
            C2N6.A07(strA04, "staticUri");
            reactionStickerModel.A01 = strA04;
            C2N6.A07(strA042, "stickerAssetId");
            reactionStickerModel.A02 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return reactionStickerModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ReactionStickerModel reactionStickerModel = (ReactionStickerModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", reactionStickerModel.A00);
            AbstractC39481nm.A0E(c4mk, "static_uri", reactionStickerModel.A01);
            AbstractC39481nm.A0E(c4mk, "sticker_asset_id", reactionStickerModel.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReactionStickerModel) {
                ReactionStickerModel reactionStickerModel = (ReactionStickerModel) obj;
                if (!C24750yX.areEqual(this.A00, reactionStickerModel.A00) || !C24750yX.areEqual(this.A01, reactionStickerModel.A01) || !C24750yX.areEqual(this.A02, reactionStickerModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
