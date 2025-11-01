package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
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
import p000X.C54144QqG;
import p000X.ECF;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationStaticStickerModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(80);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[Catch: Exception -> 0x0084, TryCatch #0 {Exception -> 0x0084, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x001d, B:7:0x0020, B:11:0x002c, B:13:0x0034, B:14:0x0040, B:16:0x0048, B:17:0x004d, B:19:0x0055, B:20:0x005f, B:22:0x0067, B:23:0x006c, B:25:0x0074, B:8:0x0023), top: B:31:0x000d }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = "none";
            String strA0z = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2031017509:
                                if (!strA0q.equals("sticker_tags")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of2, "stickerTags");
                                    break;
                                }
                            case 3355:
                                if (strA0q.equals("id")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "id");
                                    break;
                                }
                                break;
                            case 390721939:
                                if (strA0q.equals("bloks_sticker_style_string")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "bloksStickerStyleString");
                                    break;
                                }
                                break;
                            case 1686508800:
                                if (strA0q.equals("sticker_instruction_text")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1875310789:
                                if (strA0q.equals("sticker_assets")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationStickerAssetModel.class);
                                    C2N6.A07(immutableListM410of, "stickerAssets");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationStaticStickerModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationStaticStickerModel(immutableListM410of, immutableListM410of2, strA042, strA0z, strA04);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationStaticStickerModel inspirationStaticStickerModel = (InspirationStaticStickerModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "bloks_sticker_style_string", inspirationStaticStickerModel.A02);
            AbstractC39481nm.A0E(c4mk, "id", inspirationStaticStickerModel.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "sticker_assets", inspirationStaticStickerModel.A00);
            AbstractC39481nm.A0E(c4mk, "sticker_instruction_text", inspirationStaticStickerModel.A04);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "sticker_tags", inspirationStaticStickerModel.A01);
            c4mk.A0j();
        }
    }

    public InspirationStaticStickerModel(ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3) {
        C2N6.A07(str, "bloksStickerStyleString");
        this.A02 = str;
        ECF.A1W(str2);
        this.A03 = str2;
        C2N6.A07(immutableList, "stickerAssets");
        this.A00 = immutableList;
        this.A04 = str3;
        C2N6.A07(immutableList2, "stickerTags");
        this.A01 = immutableList2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationStaticStickerModel) {
                InspirationStaticStickerModel inspirationStaticStickerModel = (InspirationStaticStickerModel) obj;
                if (!C24750yX.areEqual(this.A02, inspirationStaticStickerModel.A02) || !C24750yX.areEqual(this.A03, inspirationStaticStickerModel.A03) || !C24750yX.areEqual(this.A00, inspirationStaticStickerModel.A00) || !C24750yX.areEqual(this.A04, inspirationStaticStickerModel.A04) || !C24750yX.areEqual(this.A01, inspirationStaticStickerModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A04, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A03(this.A02)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationStickerAssetModel) c4ggA0a.next(), i);
        }
        ECK.A1N(parcel, this.A04);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
    }
}
