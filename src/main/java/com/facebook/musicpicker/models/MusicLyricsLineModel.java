package com.facebook.musicpicker.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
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
public final class MusicLyricsLineModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(18);
    public int A00;
    public int A01;
    public ImmutableList A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:39:0x001a A[Catch: Exception -> 0x006a, TryCatch #0 {Exception -> 0x006a, blocks: (B:35:0x0007, B:37:0x000f, B:38:0x0017, B:39:0x001a, B:43:0x0026, B:45:0x002e, B:46:0x0033, B:48:0x003c, B:49:0x0049, B:51:0x0052, B:52:0x0057, B:54:0x005f, B:40:0x001d), top: B:60:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            String strA04 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -673702133:
                                if (!strA1q.equals("start_time_in_ms")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                            case 3556653:
                                if (strA1q.equals("text")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 108130827:
                                if (strA1q.equals("word_offsets")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, MusicLyricsLineWordOffsetsModel.class);
                                    C2N6.A07(immutableListM410of, "wordOffsets");
                                    break;
                                }
                                break;
                            case 506856690:
                                if (strA1q.equals("end_time_in_ms")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MusicLyricsLineModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MusicLyricsLineModel(immutableListM410of, strA04, iA1y, iA1y2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MusicLyricsLineModel musicLyricsLineModel = (MusicLyricsLineModel) obj;
            c4mk.A0m();
            int i = musicLyricsLineModel.A00;
            c4mk.A16("end_time_in_ms");
            c4mk.A0q(i);
            int i2 = musicLyricsLineModel.A01;
            c4mk.A16("start_time_in_ms");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "text", musicLyricsLineModel.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "word_offsets", musicLyricsLineModel.A02);
            c4mk.A0j();
        }
    }

    public MusicLyricsLineModel(ImmutableList immutableList, String str, int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        this.A03 = str;
        C2N6.A07(immutableList, "wordOffsets");
        this.A02 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MusicLyricsLineModel) {
                MusicLyricsLineModel musicLyricsLineModel = (MusicLyricsLineModel) obj;
                if (this.A00 != musicLyricsLineModel.A00 || this.A01 != musicLyricsLineModel.A01 || !C24750yX.areEqual(this.A03, musicLyricsLineModel.A03) || !C24750yX.areEqual(this.A02, musicLyricsLineModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A03, ((this.A00 + 31) * 31) + this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        ECK.A1N(parcel, this.A03);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((MusicLyricsLineWordOffsetsModel) c4ggA0a.next(), i);
        }
    }
}
