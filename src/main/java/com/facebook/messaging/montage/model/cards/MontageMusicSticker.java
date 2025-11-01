package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.CL0;
import p000X.ECE;
import p000X.ECG;
import p000X.EIV;
import p000X.EnumC39391nP;
import p000X.TLM;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class MontageMusicSticker implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EIV(5);
    public final int A00;
    public final long A01;
    public final long A02;
    public final MontageStickerOverlayBounds A03;
    public final CL0 A04;
    public final MusicData A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0018 A[Catch: Exception -> 0x0101, TryCatch #0 {Exception -> 0x0101, blocks: (B:70:0x0005, B:72:0x000d, B:73:0x0015, B:74:0x0018, B:78:0x0025, B:80:0x0031, B:81:0x003c, B:83:0x0044, B:84:0x004b, B:86:0x0053, B:121:0x00f9, B:122:0x0100, B:89:0x005e, B:91:0x006a, B:92:0x0071, B:94:0x0079, B:95:0x0080, B:97:0x0088, B:98:0x0093, B:100:0x009b, B:103:0x00a7, B:105:0x00af, B:106:0x00b7, B:108:0x00bf, B:111:0x00cb, B:113:0x00d3, B:114:0x00df, B:116:0x00e7, B:75:0x001b), top: B:126:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04;
            String str;
            TLM tlm = new TLM();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2028672891:
                                if (!strA1q.equals("song_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    tlm.A09 = strA04;
                                    str = "songId";
                                    if (strA04 == null) {
                                        C2N6.A07(strA04, str);
                                        throw C0RU.createAndThrow();
                                    }
                                    break;
                                }
                            case -2021585481:
                                if (strA1q.equals("sticker_option")) {
                                    tlm.A04 = (CL0) AbstractC39481nm.A03(abstractC78133k5, c4mv, CL0.class);
                                    break;
                                }
                                break;
                            case -1937323901:
                                if (strA1q.equals("artist_name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    tlm.A07 = strA04;
                                    str = "artistName";
                                    if (strA04 == null) {
                                        C2N6.A07(strA04, str);
                                        throw C0RU.createAndThrow();
                                    }
                                    break;
                                }
                                break;
                            case -1463088713:
                                if (strA1q.equals("artist_page_url")) {
                                    tlm.A08 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -977548349:
                                if (strA1q.equals("album_art_url")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    tlm.A06 = strA04;
                                    str = "albumArtUrl";
                                    if (strA04 == null) {
                                        C2N6.A07(strA04, str);
                                        throw C0RU.createAndThrow();
                                    }
                                    break;
                                }
                                break;
                            case -780482172:
                                if (strA1q.equals("music_data")) {
                                    tlm.A05 = (MusicData) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicData.class);
                                    break;
                                }
                                break;
                            case -570304497:
                                if (strA1q.equals("snippet_duration_ms")) {
                                    tlm.A01 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 296780693:
                                if (strA1q.equals(AbstractC50862Ofx.A00(19))) {
                                    tlm.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 360653685:
                                if (strA1q.equals("song_name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    tlm.A0A = strA04;
                                    str = "songName";
                                    if (strA04 == null) {
                                        C2N6.A07(strA04, str);
                                        throw C0RU.createAndThrow();
                                    }
                                    break;
                                }
                                break;
                            case 1123506009:
                                if (strA1q.equals("starting_time_ms")) {
                                    tlm.A02 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1900313591:
                                if (strA1q.equals(ECE.A00(35))) {
                                    tlm.A03 = (MontageStickerOverlayBounds) AbstractC39481nm.A03(abstractC78133k5, c4mv, MontageStickerOverlayBounds.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageMusicSticker.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MontageMusicSticker(tlm);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageMusicSticker montageMusicSticker = (MontageMusicSticker) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "album_art_url", montageMusicSticker.A06);
            AbstractC39481nm.A0E(c4mk, "artist_name", montageMusicSticker.A07);
            AbstractC39481nm.A0E(c4mk, "artist_page_url", montageMusicSticker.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageMusicSticker.A05, "music_data");
            String strA00 = AbstractC50862Ofx.A00(19);
            int i = montageMusicSticker.A00;
            c4mk.A16(strA00);
            c4mk.A0q(i);
            long j = montageMusicSticker.A01;
            c4mk.A16("snippet_duration_ms");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "song_id", montageMusicSticker.A09);
            AbstractC39481nm.A0E(c4mk, "song_name", montageMusicSticker.A0A);
            long j2 = montageMusicSticker.A02;
            c4mk.A16("starting_time_ms");
            c4mk.A0u(j2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageMusicSticker.A03, ECE.A00(35));
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageMusicSticker.A04, "sticker_option");
            c4mk.A0j();
        }
    }

    public MontageMusicSticker(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A06 = parcel.readString();
        this.A07 = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A08 = null;
        } else {
            this.A08 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A05 = null;
        } else {
            this.A05 = (MusicData) parcel.readParcelable(classLoaderA0Q);
        }
        this.A00 = parcel.readInt();
        this.A01 = parcel.readLong();
        this.A09 = parcel.readString();
        this.A0A = parcel.readString();
        this.A02 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = (MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel);
        }
        this.A04 = parcel.readInt() != 0 ? CL0.values()[parcel.readInt()] : null;
    }

    public MontageMusicSticker(MontageStickerOverlayBounds montageStickerOverlayBounds, CL0 cl0, MusicData musicData, String str, String str2, String str3, String str4, String str5, long j, long j2) {
        this.A06 = str;
        this.A07 = str2;
        this.A08 = str3;
        this.A05 = musicData;
        this.A00 = 0;
        this.A01 = j;
        this.A09 = str4;
        this.A0A = str5;
        this.A02 = j2;
        this.A03 = montageStickerOverlayBounds;
        this.A04 = cl0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageMusicSticker) {
                MontageMusicSticker montageMusicSticker = (MontageMusicSticker) obj;
                if (!C24750yX.areEqual(this.A06, montageMusicSticker.A06) || !C24750yX.areEqual(this.A07, montageMusicSticker.A07) || !C24750yX.areEqual(this.A08, montageMusicSticker.A08) || !C24750yX.areEqual(this.A05, montageMusicSticker.A05) || this.A00 != montageMusicSticker.A00 || this.A01 != montageMusicSticker.A01 || !C24750yX.areEqual(this.A09, montageMusicSticker.A09) || !C24750yX.areEqual(this.A0A, montageMusicSticker.A0A) || this.A02 != montageMusicSticker.A02 || !C24750yX.areEqual(this.A03, montageMusicSticker.A03) || this.A04 != montageMusicSticker.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A03, C2N6.A01(C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A01((C2N6.A04(this.A05, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A03(this.A06)))) * 31) + this.A00, this.A01))), this.A02));
        return (iA04 * 31) + AbstractC165647oU.A08(this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A0w(parcel, this.A05, i);
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeLong(this.A02);
        MontageStickerOverlayBounds montageStickerOverlayBounds = this.A03;
        if (montageStickerOverlayBounds == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageStickerOverlayBounds.writeToParcel(parcel, i);
        }
        CL0 cl0 = this.A04;
        if (cl0 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC93734aB.A1J(parcel, cl0);
        }
    }

    public MontageMusicSticker(TLM tlm) {
        String str = tlm.A06;
        String str2 = "albumArtUrl";
        if (str != null) {
            this.A06 = str;
            str = tlm.A07;
            str2 = "artistName";
            if (str != null) {
                this.A07 = str;
                this.A08 = tlm.A08;
                this.A05 = tlm.A05;
                this.A00 = tlm.A00;
                this.A01 = tlm.A01;
                str = tlm.A09;
                str2 = "songId";
                if (str != null) {
                    this.A09 = str;
                    str = tlm.A0A;
                    str2 = "songName";
                    if (str != null) {
                        this.A0A = str;
                        this.A02 = tlm.A02;
                        this.A03 = tlm.A03;
                        this.A04 = tlm.A04;
                        return;
                    }
                }
            }
        }
        C2N6.A07(str, str2);
        throw C0RU.createAndThrow();
    }
}
