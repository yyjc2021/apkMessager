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
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationLazyStickerStyleInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(40);
    public int A00;
    public int A01;
    public int A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0063, TryCatch #0 {Exception -> 0x0063, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0031, B:16:0x0039, B:17:0x003e, B:19:0x0046, B:20:0x004b, B:22:0x0053, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            int iA1y3 = 0;
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -360123106:
                                if (!strA0q.equals("max_base_image_height")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                            case 140898031:
                                if (strA0q.equals("max_base_image_width")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 339358586:
                                if (strA0q.equals("lazy_style_size")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 2138320382:
                                if (strA0q.equals("original_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "originalUri");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationLazyStickerStyleInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationLazyStickerStyleInfo(iA1y, iA1y2, iA1y3, strA04);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationLazyStickerStyleInfo inspirationLazyStickerStyleInfo = (InspirationLazyStickerStyleInfo) obj;
            c4mk.A0m();
            int i = inspirationLazyStickerStyleInfo.A00;
            c4mk.A16("lazy_style_size");
            c4mk.A0q(i);
            int i2 = inspirationLazyStickerStyleInfo.A01;
            c4mk.A16("max_base_image_height");
            c4mk.A0q(i2);
            int i3 = inspirationLazyStickerStyleInfo.A02;
            c4mk.A16("max_base_image_width");
            c4mk.A0q(i3);
            AbstractC39481nm.A0E(c4mk, "original_uri", inspirationLazyStickerStyleInfo.A03);
            c4mk.A0j();
        }
    }

    public InspirationLazyStickerStyleInfo(int i, int i2, int i3, String str) {
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        C2N6.A07(str, "originalUri");
        this.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationLazyStickerStyleInfo) {
                InspirationLazyStickerStyleInfo inspirationLazyStickerStyleInfo = (InspirationLazyStickerStyleInfo) obj;
                if (this.A00 != inspirationLazyStickerStyleInfo.A00 || this.A01 != inspirationLazyStickerStyleInfo.A01 || this.A02 != inspirationLazyStickerStyleInfo.A02 || !C24750yX.areEqual(this.A03, inspirationLazyStickerStyleInfo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, ((((this.A00 + 31) * 31) + this.A01) * 31) + this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeString(this.A03);
    }
}
