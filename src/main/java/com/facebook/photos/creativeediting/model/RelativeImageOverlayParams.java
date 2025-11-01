package com.facebook.photos.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.facebook.inspiration.model.movableoverlay.music.InspirationMusicStickerInfo;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44814L6t;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C48675NGk;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class RelativeImageOverlayParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(67);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public InspirationCaptionStickerInfo A05;
    public InspirationMusicStickerInfo A06;
    public InspirationTimedElementParams A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0018 A[Catch: Exception -> 0x00f5, TryCatch #0 {Exception -> 0x00f5, blocks: (B:59:0x0005, B:61:0x000d, B:62:0x0015, B:63:0x0018, B:67:0x0025, B:69:0x002d, B:70:0x0034, B:72:0x003c, B:73:0x0047, B:75:0x004f, B:76:0x0056, B:78:0x005e, B:79:0x0065, B:81:0x006e, B:82:0x0075, B:84:0x007d, B:85:0x0084, B:87:0x008d, B:88:0x0094, B:90:0x009d, B:91:0x00a9, B:93:0x00b1, B:94:0x00bd, B:96:0x00c6, B:97:0x00ce, B:99:0x00d7, B:100:0x00df, B:102:0x00e7, B:64:0x001b), top: B:108:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C48675NGk c48675NGk = new C48675NGk();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1817104942:
                                if (!strA1q.equals("left_percentage")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c48675NGk.A01 = abstractC78133k5.A1e();
                                    break;
                                }
                            case -1614813143:
                                if (strA1q.equals("caption_sticker_info")) {
                                    c48675NGk.A05 = (InspirationCaptionStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationCaptionStickerInfo.class);
                                    break;
                                }
                                break;
                            case -1355875421:
                                if (strA1q.equals("enable_giphy")) {
                                    c48675NGk.A0B = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -661613907:
                                if (strA1q.equals("rotation_degree")) {
                                    c48675NGk.A02 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -538310583:
                                if (strA1q.equals("unique_id")) {
                                    c48675NGk.A09 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -361805646:
                                if (strA1q.equals("height_percentage")) {
                                    c48675NGk.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 116076:
                                if (strA1q.equals(TraceFieldType.Uri)) {
                                    c48675NGk.A0A = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 533369030:
                                if (strA1q.equals("timed_elements_params")) {
                                    c48675NGk.A07 = (InspirationTimedElementParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTimedElementParams.class);
                                    break;
                                }
                                break;
                            case 563458634:
                                if (strA1q.equals("music_sticker_info")) {
                                    c48675NGk.A06 = (InspirationMusicStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationMusicStickerInfo.class);
                                    break;
                                }
                                break;
                            case 720621508:
                                if (strA1q.equals("top_percentage")) {
                                    c48675NGk.A03 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 770040499:
                                if (strA1q.equals("width_percentage")) {
                                    c48675NGk.A04 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1485102637:
                                if (strA1q.equals("serialized_strokes_uri")) {
                                    c48675NGk.A08 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, RelativeImageOverlayParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new RelativeImageOverlayParams(c48675NGk);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            RelativeImageOverlayParams relativeImageOverlayParams = (RelativeImageOverlayParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, relativeImageOverlayParams.A05, "caption_sticker_info");
            boolean z = relativeImageOverlayParams.A0B;
            c4mk.A16("enable_giphy");
            c4mk.A1D(z);
            float f = relativeImageOverlayParams.A00;
            c4mk.A16("height_percentage");
            c4mk.A0p(f);
            float f2 = relativeImageOverlayParams.A01;
            c4mk.A16("left_percentage");
            c4mk.A0p(f2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, relativeImageOverlayParams.A06, "music_sticker_info");
            float f3 = relativeImageOverlayParams.A02;
            c4mk.A16("rotation_degree");
            c4mk.A0p(f3);
            AbstractC39481nm.A0E(c4mk, "serialized_strokes_uri", relativeImageOverlayParams.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, relativeImageOverlayParams.A07, "timed_elements_params");
            float f4 = relativeImageOverlayParams.A03;
            c4mk.A16("top_percentage");
            c4mk.A0p(f4);
            AbstractC39481nm.A0E(c4mk, "unique_id", relativeImageOverlayParams.A09);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, relativeImageOverlayParams.A0A);
            AbstractC44814L6t.A1M(c4mk, "width_percentage", relativeImageOverlayParams.A04);
        }
    }

    public RelativeImageOverlayParams(C48675NGk c48675NGk) {
        this.A05 = c48675NGk.A05;
        this.A0B = c48675NGk.A0B;
        this.A00 = c48675NGk.A00;
        this.A01 = c48675NGk.A01;
        this.A06 = c48675NGk.A06;
        this.A02 = c48675NGk.A02;
        this.A08 = c48675NGk.A08;
        this.A07 = c48675NGk.A07;
        this.A03 = c48675NGk.A03;
        this.A09 = c48675NGk.A09;
        this.A0A = c48675NGk.A0A;
        this.A04 = c48675NGk.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RelativeImageOverlayParams) {
                RelativeImageOverlayParams relativeImageOverlayParams = (RelativeImageOverlayParams) obj;
                if (!C24750yX.areEqual(this.A05, relativeImageOverlayParams.A05) || this.A0B != relativeImageOverlayParams.A0B || this.A00 != relativeImageOverlayParams.A00 || this.A01 != relativeImageOverlayParams.A01 || !C24750yX.areEqual(this.A06, relativeImageOverlayParams.A06) || this.A02 != relativeImageOverlayParams.A02 || !C24750yX.areEqual(this.A08, relativeImageOverlayParams.A08) || !C24750yX.areEqual(this.A07, relativeImageOverlayParams.A07) || this.A03 != relativeImageOverlayParams.A03 || !C24750yX.areEqual(this.A09, relativeImageOverlayParams.A09) || !C24750yX.areEqual(this.A0A, relativeImageOverlayParams.A0A) || this.A04 != relativeImageOverlayParams.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(C2N6.A04(this.A0A, C2N6.A04(this.A09, AbstractC36440HSv.A05(C2N6.A04(this.A07, C2N6.A04(this.A08, AbstractC36440HSv.A05(C2N6.A04(this.A06, AbstractC36440HSv.A05(AbstractC36440HSv.A05(C2N6.A02(C2N6.A03(this.A05), this.A0B), this.A00), this.A01)), this.A02))), this.A03))), this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        InspirationCaptionStickerInfo inspirationCaptionStickerInfo = this.A05;
        if (inspirationCaptionStickerInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationCaptionStickerInfo.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        InspirationMusicStickerInfo inspirationMusicStickerInfo = this.A06;
        if (inspirationMusicStickerInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationMusicStickerInfo.writeToParcel(parcel, i);
        }
        parcel.writeFloat(this.A02);
        C18P.A10(parcel, this.A08);
        InspirationTimedElementParams inspirationTimedElementParams = this.A07;
        if (inspirationTimedElementParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationTimedElementParams.writeToParcel(parcel, i);
        }
        parcel.writeFloat(this.A03);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        parcel.writeFloat(this.A04);
    }
}
