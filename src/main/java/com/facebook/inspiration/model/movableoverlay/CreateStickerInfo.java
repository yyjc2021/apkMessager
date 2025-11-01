package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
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
import p000X.C54145QqH;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class CreateStickerInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(18);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x0080, TryCatch #0 {Exception -> 0x0080, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0033, B:16:0x003b, B:17:0x0040, B:19:0x0048, B:20:0x004d, B:22:0x0056, B:23:0x005b, B:25:0x0063, B:26:0x0068, B:28:0x0070, B:8:0x001d), top: B:34:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            String strA0z = "";
            String strA04 = "";
            String strA0z2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2010667512:
                                if (!strA0q.equals("is_in_saved_section")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1488153322:
                                if (strA0q.equals("is_animated_sticker")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA0q.equals("id")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "id");
                                    break;
                                }
                                break;
                            case 116079:
                                if (strA0q.equals("url")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "url");
                                    break;
                                }
                                break;
                            case 124180274:
                                if (strA0q.equals("is_saved")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1634460456:
                                if (strA0q.equals("prompt_text")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "promptText");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CreateStickerInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new CreateStickerInfo(strA0z, strA04, strA0z2, zA1S, zA1S2, zA1S3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CreateStickerInfo createStickerInfo = (CreateStickerInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", createStickerInfo.A00);
            boolean z = createStickerInfo.A03;
            c4mk.A16("is_animated_sticker");
            c4mk.A1D(z);
            boolean z2 = createStickerInfo.A04;
            c4mk.A16("is_in_saved_section");
            c4mk.A1D(z2);
            boolean z3 = createStickerInfo.A05;
            c4mk.A16("is_saved");
            c4mk.A1D(z3);
            AbstractC39481nm.A0E(c4mk, "prompt_text", createStickerInfo.A01);
            AbstractC39481nm.A0E(c4mk, "url", createStickerInfo.A02);
            c4mk.A0j();
        }
    }

    public CreateStickerInfo(String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        ECF.A1W(str);
        this.A00 = str;
        this.A03 = z;
        this.A04 = z2;
        this.A05 = z3;
        C2N6.A07(str2, "promptText");
        this.A01 = str2;
        C2N6.A07(str3, "url");
        this.A02 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CreateStickerInfo) {
                CreateStickerInfo createStickerInfo = (CreateStickerInfo) obj;
                if (!C24750yX.areEqual(this.A00, createStickerInfo.A00) || this.A03 != createStickerInfo.A03 || this.A04 != createStickerInfo.A04 || this.A05 != createStickerInfo.A05 || !C24750yX.areEqual(this.A01, createStickerInfo.A01) || !C24750yX.areEqual(this.A02, createStickerInfo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A00), this.A03), this.A04), this.A05)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
