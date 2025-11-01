package com.facebook.musicpicker.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.L8J;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class MusicLyricsLineWordOffsetsModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(19);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0018 A[Catch: Exception -> 0x0078, TryCatch #0 {Exception -> 0x0078, blocks: (B:38:0x0005, B:40:0x000d, B:41:0x0015, B:42:0x0018, B:46:0x0024, B:48:0x002c, B:49:0x0031, B:51:0x0039, B:52:0x003e, B:54:0x0046, B:55:0x004b, B:57:0x0053, B:58:0x0058, B:60:0x0060, B:43:0x001b), top: B:66:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            int iA1y3 = 0;
            int iA1y4 = 0;
            int iA1y5 = 0;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1532887371:
                                if (!strA1q.equals("start_index")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1010839954:
                                if (strA1q.equals("end_offset_ms")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 111815415:
                                if (strA1q.equals("num_trailing_spaces")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 752192821:
                                if (strA1q.equals("start_offset_ms")) {
                                    iA1y5 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1942471790:
                                if (strA1q.equals("end_index")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MusicLyricsLineWordOffsetsModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MusicLyricsLineWordOffsetsModel musicLyricsLineWordOffsetsModel = new MusicLyricsLineWordOffsetsModel();
            musicLyricsLineWordOffsetsModel.A00 = iA1y;
            musicLyricsLineWordOffsetsModel.A01 = iA1y2;
            musicLyricsLineWordOffsetsModel.A02 = iA1y3;
            musicLyricsLineWordOffsetsModel.A03 = iA1y4;
            musicLyricsLineWordOffsetsModel.A04 = iA1y5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return musicLyricsLineWordOffsetsModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MusicLyricsLineWordOffsetsModel musicLyricsLineWordOffsetsModel = (MusicLyricsLineWordOffsetsModel) obj;
            c4mk.A0m();
            int i = musicLyricsLineWordOffsetsModel.A00;
            c4mk.A16("end_index");
            c4mk.A0q(i);
            int i2 = musicLyricsLineWordOffsetsModel.A01;
            c4mk.A16("end_offset_ms");
            c4mk.A0q(i2);
            int i3 = musicLyricsLineWordOffsetsModel.A02;
            c4mk.A16("num_trailing_spaces");
            c4mk.A0q(i3);
            int i4 = musicLyricsLineWordOffsetsModel.A03;
            c4mk.A16("start_index");
            c4mk.A0q(i4);
            ECK.A1W(c4mk, "start_offset_ms", musicLyricsLineWordOffsetsModel.A04);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MusicLyricsLineWordOffsetsModel) {
                MusicLyricsLineWordOffsetsModel musicLyricsLineWordOffsetsModel = (MusicLyricsLineWordOffsetsModel) obj;
                if (this.A00 != musicLyricsLineWordOffsetsModel.A00 || this.A01 != musicLyricsLineWordOffsetsModel.A01 || this.A02 != musicLyricsLineWordOffsetsModel.A02 || this.A03 != musicLyricsLineWordOffsetsModel.A03 || this.A04 != musicLyricsLineWordOffsetsModel.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((this.A00 + 31) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03) * 31) + this.A04;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A04);
    }
}
