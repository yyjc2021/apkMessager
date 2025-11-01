package com.facebook.ipc.composer.model;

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
import p000X.C54143QqF;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InteractiveOverlayStickerData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(30);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public String A05;
    public boolean A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x002f, B:14:0x0039, B:16:0x0041, B:17:0x0046, B:19:0x004e, B:20:0x0053, B:22:0x005b, B:23:0x0060, B:25:0x0068, B:26:0x006d, B:28:0x0075, B:29:0x007a, B:31:0x0082, B:8:0x001e), top: B:37:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            int iA1y = 0;
            int iA1y2 = 0;
            int iA1y3 = 0;
            int iA1y4 = 0;
            int iA1y5 = 0;
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1379709888:
                                if (!strA0q.equals("sticker_rotation")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1053459121:
                                if (strA0q.equals("sticker_x_length")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -147040655:
                                if (strA0q.equals("sticker_y_position")) {
                                    iA1y5 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 49472850:
                                if (strA0q.equals("sticker_x_position")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 489446404:
                                if (strA0q.equals("is_image_sticker")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 689351214:
                                if (strA0q.equals("sticker_y_length")) {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 750094197:
                                if (strA0q.equals("image_string")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "imageString");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InteractiveOverlayStickerData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InteractiveOverlayStickerData interactiveOverlayStickerData = new InteractiveOverlayStickerData();
            C2N6.A07(strA04, "imageString");
            interactiveOverlayStickerData.A05 = strA04;
            interactiveOverlayStickerData.A06 = zA1S;
            interactiveOverlayStickerData.A00 = iA1y;
            interactiveOverlayStickerData.A01 = iA1y2;
            interactiveOverlayStickerData.A02 = iA1y3;
            interactiveOverlayStickerData.A03 = iA1y4;
            interactiveOverlayStickerData.A04 = iA1y5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return interactiveOverlayStickerData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InteractiveOverlayStickerData interactiveOverlayStickerData = (InteractiveOverlayStickerData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "image_string", interactiveOverlayStickerData.A05);
            boolean z = interactiveOverlayStickerData.A06;
            c4mk.A16("is_image_sticker");
            c4mk.A1D(z);
            int i = interactiveOverlayStickerData.A00;
            c4mk.A16("sticker_rotation");
            c4mk.A0q(i);
            int i2 = interactiveOverlayStickerData.A01;
            c4mk.A16("sticker_x_length");
            c4mk.A0q(i2);
            int i3 = interactiveOverlayStickerData.A02;
            c4mk.A16("sticker_x_position");
            c4mk.A0q(i3);
            int i4 = interactiveOverlayStickerData.A03;
            c4mk.A16("sticker_y_length");
            c4mk.A0q(i4);
            ECK.A1W(c4mk, "sticker_y_position", interactiveOverlayStickerData.A04);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InteractiveOverlayStickerData) {
                InteractiveOverlayStickerData interactiveOverlayStickerData = (InteractiveOverlayStickerData) obj;
                if (!C24750yX.areEqual(this.A05, interactiveOverlayStickerData.A05) || this.A06 != interactiveOverlayStickerData.A06 || this.A00 != interactiveOverlayStickerData.A00 || this.A01 != interactiveOverlayStickerData.A01 || this.A02 != interactiveOverlayStickerData.A02 || this.A03 != interactiveOverlayStickerData.A03 || this.A04 != interactiveOverlayStickerData.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((C2N6.A02(C2N6.A03(this.A05), this.A06) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03) * 31) + this.A04;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A05);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A04);
    }
}
