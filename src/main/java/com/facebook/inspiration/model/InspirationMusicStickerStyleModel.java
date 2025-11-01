package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationMusicStickerStyleModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(74);
    public int A00;
    public int A01;
    public int A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017 A[Catch: Exception -> 0x005d, TryCatch #0 {Exception -> 0x005d, blocks: (B:3:0x0004, B:5:0x000c, B:6:0x0014, B:7:0x0017, B:11:0x0023, B:13:0x002b, B:14:0x0030, B:16:0x0038, B:17:0x003d, B:19:0x0045, B:20:0x004a, B:22:0x0052, B:8:0x001a), top: B:28:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            int iA1y = 0;
            int iA1y2 = 0;
            int iA1y3 = -1;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1967345615:
                                if (!strA0q.equals("music_lyrics_background_style")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1941923164:
                                if (strA0q.equals("music_lyrics_sticker_text_color")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 296780693:
                                if (strA0q.equals("music_sticker_style")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 736752473:
                                if (strA0q.equals("avatar_sticker_enabled")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationMusicStickerStyleModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationMusicStickerStyleModel(iA1y2, iA1y3, iA1y, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationMusicStickerStyleModel inspirationMusicStickerStyleModel = (InspirationMusicStickerStyleModel) obj;
            c4mk.A0m();
            boolean z = inspirationMusicStickerStyleModel.A03;
            c4mk.A16("avatar_sticker_enabled");
            c4mk.A1D(z);
            int i = inspirationMusicStickerStyleModel.A00;
            c4mk.A16("music_lyrics_background_style");
            c4mk.A0q(i);
            int i2 = inspirationMusicStickerStyleModel.A01;
            c4mk.A16("music_lyrics_sticker_text_color");
            c4mk.A0q(i2);
            ECK.A1W(c4mk, "music_sticker_style", inspirationMusicStickerStyleModel.A02);
        }
    }

    public InspirationMusicStickerStyleModel(int i, int i2, int i3, boolean z) {
        this.A03 = z;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationMusicStickerStyleModel) {
                InspirationMusicStickerStyleModel inspirationMusicStickerStyleModel = (InspirationMusicStickerStyleModel) obj;
                if (this.A03 != inspirationMusicStickerStyleModel.A03 || this.A00 != inspirationMusicStickerStyleModel.A00 || this.A01 != inspirationMusicStickerStyleModel.A01 || this.A02 != inspirationMusicStickerStyleModel.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C2N6.A05(this.A03) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
    }
}
