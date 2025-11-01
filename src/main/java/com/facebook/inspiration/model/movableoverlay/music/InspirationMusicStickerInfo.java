package com.facebook.inspiration.model.movableoverlay.music;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53760QaT;
import p000X.C54145QqH;
import p000X.ECE;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationMusicStickerInfo implements Parcelable {
    public static volatile InspirationOverlayPosition A0Q;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(92);
    public double A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public InspirationOverlayPosition A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public Set A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:102:0x0018 A[Catch: Exception -> 0x01d0, TryCatch #0 {Exception -> 0x01d0, blocks: (B:98:0x0005, B:100:0x000d, B:101:0x0015, B:102:0x0018, B:106:0x0025, B:108:0x002d, B:109:0x0034, B:111:0x003c, B:112:0x0043, B:114:0x004b, B:115:0x0053, B:117:0x005b, B:118:0x0062, B:120:0x006a, B:121:0x0072, B:123:0x007a, B:124:0x0086, B:126:0x008e, B:127:0x0095, B:129:0x009d, B:130:0x00a5, B:132:0x00b1, B:133:0x00b9, B:135:0x00c1, B:136:0x00c9, B:138:0x00cf, B:139:0x00d8, B:141:0x00e0, B:142:0x00ed, B:144:0x00f5, B:145:0x00fd, B:147:0x0105, B:148:0x010d, B:150:0x0115, B:151:0x011d, B:153:0x0125, B:154:0x012d, B:156:0x0135, B:157:0x0142, B:159:0x014a, B:160:0x0152, B:162:0x015a, B:163:0x0162, B:165:0x016e, B:166:0x0176, B:168:0x017e, B:169:0x0186, B:171:0x018e, B:172:0x0196, B:174:0x01a2, B:175:0x01aa, B:177:0x01b2, B:178:0x01ba, B:180:0x01c2, B:103:0x001b), top: B:186:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53760QaT c53760QaT = new C53760QaT();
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
                                    c53760QaT.A04 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1941923164:
                                if (strA0q.equals("music_lyrics_sticker_text_color")) {
                                    c53760QaT.A05 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1937323901:
                                if (strA0q.equals("artist_name")) {
                                    c53760QaT.A01(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -1751053980:
                                if (strA0q.equals("clip_duration_in_ms")) {
                                    c53760QaT.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1698851154:
                                if (strA0q.equals("song_title")) {
                                    c53760QaT.A02(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -1195408547:
                                if (strA0q.equals("sticker_id")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53760QaT.A0J = strA04;
                                    C2N6.A07(strA04, "stickerId");
                                    break;
                                }
                                break;
                            case -1190926310:
                                if (strA0q.equals("clip_start_time_in_ms")) {
                                    c53760QaT.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1128818284:
                                if (strA0q.equals("is_per_word_lyrics_enabled")) {
                                    c53760QaT.A0P = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1051925603:
                                if (strA0q.equals(AbstractC44809L6o.A00(137))) {
                                    c53760QaT.A08 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -815223285:
                                if (strA0q.equals("is_auto_added_music")) {
                                    c53760QaT.A0L = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -561815496:
                                if (AbstractC44813L6s.A1R(strA0q)) {
                                    c53760QaT.A00(AbstractC44814L6t.A0M(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                            case -461949816:
                                if (strA0q.equals("album_title")) {
                                    String strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53760QaT.A0A = strA042;
                                    C2N6.A07(strA042, "albumTitle");
                                    break;
                                }
                                break;
                            case -98166093:
                                if (strA0q.equals("is_lyrics_available")) {
                                    c53760QaT.A0O = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -58807444:
                                if (strA0q.equals("cover_artwork")) {
                                    c53760QaT.A0C = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 100346066:
                                if (strA0q.equals("index")) {
                                    c53760QaT.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 296780693:
                                if (strA0q.equals("music_sticker_style")) {
                                    c53760QaT.A06 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 460897700:
                                if (strA0q.equals("music_asset_id")) {
                                    String strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53760QaT.A0E = strA043;
                                    C2N6.A07(strA043, "musicAssetId");
                                    break;
                                }
                                break;
                            case 513064310:
                                if (strA0q.equals("is_in_home_base_mode")) {
                                    c53760QaT.A0N = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 577296745:
                                if (strA0q.equals("music_track_source")) {
                                    c53760QaT.A0F = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1160789910:
                                if (strA0q.equals(AbstractC44809L6o.A00(136))) {
                                    c53760QaT.A07 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1167619811:
                                if (strA0q.equals("lyrics_cache_id")) {
                                    c53760QaT.A0D = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1420595726:
                                if (strA0q.equals("music_video_uri")) {
                                    c53760QaT.A0H = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1630845353:
                                if (strA0q.equals(ECE.A00(14))) {
                                    c53760QaT.A0M = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1985487929:
                                if (strA0q.equals("music_video_id")) {
                                    c53760QaT.A0G = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1993065956:
                                if (strA0q.equals("scale_factor")) {
                                    c53760QaT.A00 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationMusicStickerInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationMusicStickerInfo(c53760QaT);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationMusicStickerInfo inspirationMusicStickerInfo = (InspirationMusicStickerInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "album_title", inspirationMusicStickerInfo.A0A);
            AbstractC39481nm.A0E(c4mk, "artist_name", inspirationMusicStickerInfo.A0B);
            int i = inspirationMusicStickerInfo.A01;
            c4mk.A16("clip_duration_in_ms");
            c4mk.A0q(i);
            int i2 = inspirationMusicStickerInfo.A02;
            c4mk.A16("clip_start_time_in_ms");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "cover_artwork", inspirationMusicStickerInfo.A0C);
            int i3 = inspirationMusicStickerInfo.A03;
            c4mk.A16("index");
            c4mk.A0q(i3);
            boolean z = inspirationMusicStickerInfo.A0L;
            c4mk.A16("is_auto_added_music");
            c4mk.A1D(z);
            String strA00 = ECE.A00(14);
            boolean z2 = inspirationMusicStickerInfo.A0M;
            c4mk.A16(strA00);
            c4mk.A1D(z2);
            boolean z3 = inspirationMusicStickerInfo.A0N;
            c4mk.A16("is_in_home_base_mode");
            c4mk.A1D(z3);
            boolean z4 = inspirationMusicStickerInfo.A0O;
            c4mk.A16("is_lyrics_available");
            c4mk.A1D(z4);
            boolean z5 = inspirationMusicStickerInfo.A0P;
            c4mk.A16("is_per_word_lyrics_enabled");
            c4mk.A1D(z5);
            AbstractC39481nm.A0E(c4mk, "lyrics_cache_id", inspirationMusicStickerInfo.A0D);
            AbstractC39481nm.A0E(c4mk, "music_asset_id", inspirationMusicStickerInfo.A0E);
            int i4 = inspirationMusicStickerInfo.A04;
            c4mk.A16("music_lyrics_background_style");
            c4mk.A0q(i4);
            int i5 = inspirationMusicStickerInfo.A05;
            c4mk.A16("music_lyrics_sticker_text_color");
            c4mk.A0q(i5);
            int i6 = inspirationMusicStickerInfo.A06;
            c4mk.A16("music_sticker_style");
            c4mk.A0q(i6);
            AbstractC39481nm.A0E(c4mk, "music_track_source", inspirationMusicStickerInfo.A0F);
            String strA002 = AbstractC44809L6o.A00(136);
            int i7 = inspirationMusicStickerInfo.A07;
            c4mk.A16(strA002);
            c4mk.A0q(i7);
            AbstractC39481nm.A0E(c4mk, "music_video_id", inspirationMusicStickerInfo.A0G);
            String strA003 = AbstractC44809L6o.A00(137);
            int i8 = inspirationMusicStickerInfo.A08;
            c4mk.A16(strA003);
            c4mk.A0q(i8);
            AbstractC39481nm.A0E(c4mk, "music_video_uri", inspirationMusicStickerInfo.A0H);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMusicStickerInfo.A00(), "overlay_position");
            double d = inspirationMusicStickerInfo.A00;
            c4mk.A16("scale_factor");
            c4mk.A0o(d);
            AbstractC39481nm.A0E(c4mk, "song_title", inspirationMusicStickerInfo.A0I);
            AbstractC39481nm.A0E(c4mk, "sticker_id", inspirationMusicStickerInfo.A0J);
            c4mk.A0j();
        }
    }

    public InspirationMusicStickerInfo(C53760QaT c53760QaT) {
        String str = c53760QaT.A0A;
        C2N6.A07(str, "albumTitle");
        this.A0A = str;
        String str2 = c53760QaT.A0B;
        C2N6.A07(str2, "artistName");
        this.A0B = str2;
        this.A01 = c53760QaT.A01;
        this.A02 = c53760QaT.A02;
        this.A0C = c53760QaT.A0C;
        this.A03 = c53760QaT.A03;
        this.A0L = c53760QaT.A0L;
        this.A0M = c53760QaT.A0M;
        this.A0N = c53760QaT.A0N;
        this.A0O = c53760QaT.A0O;
        this.A0P = c53760QaT.A0P;
        this.A0D = c53760QaT.A0D;
        String str3 = c53760QaT.A0E;
        C2N6.A07(str3, "musicAssetId");
        this.A0E = str3;
        this.A04 = c53760QaT.A04;
        this.A05 = c53760QaT.A05;
        this.A06 = c53760QaT.A06;
        this.A0F = c53760QaT.A0F;
        this.A07 = c53760QaT.A07;
        this.A0G = c53760QaT.A0G;
        this.A08 = c53760QaT.A08;
        this.A0H = c53760QaT.A0H;
        this.A09 = c53760QaT.A09;
        this.A00 = c53760QaT.A00;
        String str4 = c53760QaT.A0I;
        C2N6.A07(str4, "songTitle");
        this.A0I = str4;
        String str5 = c53760QaT.A0J;
        C2N6.A07(str5, "stickerId");
        this.A0J = str5;
        this.A0K = Collections.unmodifiableSet(c53760QaT.A0K);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationOverlayPosition A00() {
        if (AbstractC44813L6s.A1S(this.A0K)) {
            return this.A09;
        }
        if (A0Q == null) {
            synchronized (this) {
                if (A0Q == null) {
                    A0Q = AbstractC44814L6t.A0L();
                }
            }
        }
        return A0Q;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationMusicStickerInfo) {
                InspirationMusicStickerInfo inspirationMusicStickerInfo = (InspirationMusicStickerInfo) obj;
                if (!C24750yX.areEqual(this.A0A, inspirationMusicStickerInfo.A0A) || !C24750yX.areEqual(this.A0B, inspirationMusicStickerInfo.A0B) || this.A01 != inspirationMusicStickerInfo.A01 || this.A02 != inspirationMusicStickerInfo.A02 || !C24750yX.areEqual(this.A0C, inspirationMusicStickerInfo.A0C) || this.A03 != inspirationMusicStickerInfo.A03 || this.A0L != inspirationMusicStickerInfo.A0L || this.A0M != inspirationMusicStickerInfo.A0M || this.A0N != inspirationMusicStickerInfo.A0N || this.A0O != inspirationMusicStickerInfo.A0O || this.A0P != inspirationMusicStickerInfo.A0P || !C24750yX.areEqual(this.A0D, inspirationMusicStickerInfo.A0D) || !C24750yX.areEqual(this.A0E, inspirationMusicStickerInfo.A0E) || this.A04 != inspirationMusicStickerInfo.A04 || this.A05 != inspirationMusicStickerInfo.A05 || this.A06 != inspirationMusicStickerInfo.A06 || !C24750yX.areEqual(this.A0F, inspirationMusicStickerInfo.A0F) || this.A07 != inspirationMusicStickerInfo.A07 || !C24750yX.areEqual(this.A0G, inspirationMusicStickerInfo.A0G) || this.A08 != inspirationMusicStickerInfo.A08 || !C24750yX.areEqual(this.A0H, inspirationMusicStickerInfo.A0H) || !C24750yX.areEqual(A00(), inspirationMusicStickerInfo.A00()) || this.A00 != inspirationMusicStickerInfo.A00 || !C24750yX.areEqual(this.A0I, inspirationMusicStickerInfo.A0I) || !C24750yX.areEqual(this.A0J, inspirationMusicStickerInfo.A0J)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0J, C2N6.A04(this.A0I, C2N6.A00(this.A00, C2N6.A04(A00(), C2N6.A04(this.A0H, (C2N6.A04(this.A0G, (C2N6.A04(this.A0F, (((((C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A0C, (((C2N6.A04(this.A0B, C2N6.A03(this.A0A)) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03, this.A0L), this.A0M), this.A0N), this.A0O), this.A0P))) * 31) + this.A04) * 31) + this.A05) * 31) + this.A06) * 31) + this.A07) * 31) + this.A08)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        C18P.A10(parcel, this.A0C);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        C18P.A10(parcel, this.A0D);
        parcel.writeString(this.A0E);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A05);
        parcel.writeInt(this.A06);
        C18P.A10(parcel, this.A0F);
        parcel.writeInt(this.A07);
        C18P.A10(parcel, this.A0G);
        parcel.writeInt(this.A08);
        C18P.A10(parcel, this.A0H);
        AbstractC44815L6u.A0y(parcel, this.A09, i);
        parcel.writeDouble(this.A00);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0J);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0K);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
