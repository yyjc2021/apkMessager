package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationAvatarStickerModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(59);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x00a4, TryCatch #0 {Exception -> 0x00a4, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x002f, B:14:0x0039, B:16:0x0041, B:17:0x004b, B:19:0x0054, B:20:0x0059, B:22:0x0061, B:23:0x0066, B:25:0x0072, B:26:0x0080, B:28:0x008c, B:29:0x0091, B:31:0x0099, B:8:0x001e), top: B:37:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = "";
            String strA0z = "";
            String strA045 = "";
            String strA046 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2030994180:
                                if (!strA0q.equals("sticker_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "stickerType");
                                    break;
                                }
                            case -752665391:
                                if (strA0q.equals("preview_image_uri")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "previewImageUri");
                                    break;
                                }
                                break;
                            case -4889962:
                                if (strA0q.equals("tag_f_b_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA0q.equals("id")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "id");
                                    break;
                                }
                                break;
                            case 858994456:
                                if (strA0q.equals(AbstractC93724aA.A00(65))) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, AbstractC44809L6o.A00(99));
                                    break;
                                }
                                break;
                            case 860100936:
                                if (strA0q.equals(AbstractC93724aA.A00(305))) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1746464963:
                                if (strA0q.equals("accessibility_label")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationAvatarStickerModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationAvatarStickerModel(strA04, strA044, strA042, strA0z, strA045, strA046, strA043);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationAvatarStickerModel inspirationAvatarStickerModel = (InspirationAvatarStickerModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "accessibility_label", inspirationAvatarStickerModel.A00);
            AbstractC39481nm.A0E(c4mk, AbstractC93724aA.A00(65), inspirationAvatarStickerModel.A01);
            AbstractC39481nm.A0E(c4mk, AbstractC93724aA.A00(305), inspirationAvatarStickerModel.A02);
            AbstractC39481nm.A0E(c4mk, "id", inspirationAvatarStickerModel.A03);
            AbstractC39481nm.A0E(c4mk, "preview_image_uri", inspirationAvatarStickerModel.A04);
            AbstractC39481nm.A0E(c4mk, "sticker_type", inspirationAvatarStickerModel.A05);
            AbstractC39481nm.A0E(c4mk, "tag_f_b_id", inspirationAvatarStickerModel.A06);
            c4mk.A0j();
        }
    }

    public InspirationAvatarStickerModel(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.A00 = str;
        C2N6.A07(str2, AbstractC44809L6o.A00(99));
        this.A01 = str2;
        this.A02 = str3;
        ECF.A1W(str4);
        this.A03 = str4;
        C2N6.A07(str5, "previewImageUri");
        this.A04 = str5;
        C2N6.A07(str6, "stickerType");
        this.A05 = str6;
        this.A06 = str7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationAvatarStickerModel) {
                InspirationAvatarStickerModel inspirationAvatarStickerModel = (InspirationAvatarStickerModel) obj;
                if (!C24750yX.areEqual(this.A00, inspirationAvatarStickerModel.A00) || !C24750yX.areEqual(this.A01, inspirationAvatarStickerModel.A01) || !C24750yX.areEqual(this.A02, inspirationAvatarStickerModel.A02) || !C24750yX.areEqual(this.A03, inspirationAvatarStickerModel.A03) || !C24750yX.areEqual(this.A04, inspirationAvatarStickerModel.A04) || !C24750yX.areEqual(this.A05, inspirationAvatarStickerModel.A05) || !C24750yX.areEqual(this.A06, inspirationAvatarStickerModel.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        parcel.writeString(this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        String str = this.A06;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
