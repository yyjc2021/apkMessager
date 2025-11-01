package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.dextricks.StringTreeSet;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36434HSp;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECF;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationStickerAssetModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(81);
    public double A00;
    public double A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x0077, TryCatch #0 {Exception -> 0x0077, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x002f, B:14:0x0034, B:16:0x003c, B:17:0x0041, B:19:0x004d, B:20:0x0052, B:22:0x005a, B:23:0x0064, B:25:0x006c, B:8:0x001e), top: B:31:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            double dA12 = 0.0d;
            double dA122 = 0.0d;
            String strA04 = null;
            String strA0z = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -636516523:
                                if (!strA0q.equals("original_height")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    dA12 = abstractC78133k5.A12();
                                    break;
                                }
                            case 3355:
                                if (strA0q.equals("id")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "id");
                                    break;
                                }
                                break;
                            case 1360037569:
                                if (strA0q.equals(AbstractC36434HSp.A00(StringTreeSet.OFFSET_BASE_ENCODING))) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1597052778:
                                if (strA0q.equals("sticker_uri")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "stickerUri");
                                    break;
                                }
                                break;
                            case 1933097432:
                                if (strA0q.equals("original_width")) {
                                    dA122 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationStickerAssetModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationStickerAssetModel(strA0z, strA04, strA042, dA12, dA122);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationStickerAssetModel inspirationStickerAssetModel = (InspirationStickerAssetModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", inspirationStickerAssetModel.A02);
            double d = inspirationStickerAssetModel.A00;
            c4mk.A16("original_height");
            c4mk.A0o(d);
            double d2 = inspirationStickerAssetModel.A01;
            c4mk.A16("original_width");
            c4mk.A0o(d2);
            AbstractC39481nm.A0E(c4mk, AbstractC36434HSp.A00(StringTreeSet.OFFSET_BASE_ENCODING), inspirationStickerAssetModel.A03);
            AbstractC39481nm.A0E(c4mk, "sticker_uri", inspirationStickerAssetModel.A04);
            c4mk.A0j();
        }
    }

    public InspirationStickerAssetModel(String str, String str2, String str3, double d, double d2) {
        ECF.A1W(str);
        this.A02 = str;
        this.A00 = d;
        this.A01 = d2;
        this.A03 = str2;
        C2N6.A07(str3, "stickerUri");
        this.A04 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationStickerAssetModel) {
                InspirationStickerAssetModel inspirationStickerAssetModel = (InspirationStickerAssetModel) obj;
                if (!C24750yX.areEqual(this.A02, inspirationStickerAssetModel.A02) || this.A00 != inspirationStickerAssetModel.A00 || this.A01 != inspirationStickerAssetModel.A01 || !C24750yX.areEqual(this.A03, inspirationStickerAssetModel.A03) || !C24750yX.areEqual(this.A04, inspirationStickerAssetModel.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A00(this.A01, C2N6.A00(this.A00, C2N6.A03(this.A02)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeDouble(this.A00);
        parcel.writeDouble(this.A01);
        ECK.A1N(parcel, this.A03);
        parcel.writeString(this.A04);
    }
}
