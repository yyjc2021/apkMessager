package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.tigon.tigonhuc.HucClient;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECE;
import p000X.ECG;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerMusicData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(82);
    public int A00;
    public int A01;
    public MediaData A02;
    public MusicTrackParams A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public boolean A0C;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0026 A[Catch: Exception -> 0x0135, TryCatch #0 {Exception -> 0x0135, blocks: (B:3:0x000f, B:5:0x0019, B:6:0x0023, B:7:0x0026, B:11:0x0033, B:13:0x003b, B:14:0x0046, B:16:0x0051, B:17:0x0056, B:19:0x0062, B:20:0x0067, B:22:0x006f, B:23:0x0074, B:25:0x007c, B:26:0x0081, B:28:0x0089, B:29:0x0094, B:31:0x009c, B:32:0x00a6, B:34:0x00b2, B:35:0x00b8, B:37:0x00c0, B:38:0x00c6, B:40:0x00ce, B:41:0x00d4, B:43:0x00dc, B:44:0x00e2, B:46:0x00ea, B:47:0x00f0, B:49:0x00f8, B:8:0x0029), top: B:55:0x000f }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            int iA1y = 0;
            boolean zA1S = false;
            String strA043 = null;
            MediaData mediaData = null;
            MusicTrackParams musicTrackParams = null;
            String strA044 = null;
            String strA045 = null;
            String strA0z = "";
            int iA1y2 = HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
            String strA046 = "";
            String strA047 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1698851154:
                                if (!strA1q.equals("song_title")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA047, "songTitle");
                                    break;
                                }
                            case -1409097913:
                                if (strA1q.equals("artist")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "artist");
                                    break;
                                }
                                break;
                            case -582466885:
                                if (strA1q.equals("progressive_url")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -86243665:
                                if (strA1q.equals("small_album_cover")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 55068821:
                                if (strA1q.equals("duration_in_ms")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 450318201:
                                if (strA1q.equals(AbstractC44809L6o.A00(124))) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 460897700:
                                if (strA1q.equals("music_asset_id")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "musicAssetId");
                                    break;
                                }
                                break;
                            case 478374612:
                                if (strA1q.equals("music_track_params")) {
                                    musicTrackParams = (MusicTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicTrackParams.class);
                                    break;
                                }
                                break;
                            case 695551551:
                                if (strA1q.equals("larger_album_cover")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1128191036:
                                if (strA1q.equals("dash_manifest")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1630845353:
                                if (strA1q.equals(ECE.A00(14))) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1674018787:
                                if (strA1q.equals(AbstractC93724aA.A00(7))) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1939375909:
                                if (strA1q.equals("media_data")) {
                                    mediaData = (MediaData) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaData.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMusicData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerMusicData composerMusicData = new ComposerMusicData();
            C2N6.A07(strA0z, "artist");
            composerMusicData.A04 = strA0z;
            composerMusicData.A05 = strA04;
            composerMusicData.A06 = strA042;
            composerMusicData.A00 = iA1y2;
            composerMusicData.A01 = iA1y;
            composerMusicData.A0C = zA1S;
            composerMusicData.A07 = strA043;
            composerMusicData.A02 = mediaData;
            C2N6.A07(strA046, "musicAssetId");
            composerMusicData.A08 = strA046;
            composerMusicData.A03 = musicTrackParams;
            composerMusicData.A09 = strA044;
            composerMusicData.A0A = strA045;
            C2N6.A07(strA047, "songTitle");
            composerMusicData.A0B = strA047;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerMusicData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerMusicData composerMusicData = (ComposerMusicData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "artist", composerMusicData.A04);
            AbstractC39481nm.A0E(c4mk, AbstractC93724aA.A00(7), composerMusicData.A05);
            AbstractC39481nm.A0E(c4mk, "dash_manifest", composerMusicData.A06);
            int i = composerMusicData.A00;
            c4mk.A16("duration_in_ms");
            c4mk.A0q(i);
            String strA00 = AbstractC44809L6o.A00(124);
            int i2 = composerMusicData.A01;
            c4mk.A16(strA00);
            c4mk.A0q(i2);
            String strA002 = ECE.A00(14);
            boolean z = composerMusicData.A0C;
            c4mk.A16(strA002);
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "larger_album_cover", composerMusicData.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMusicData.A02, "media_data");
            AbstractC39481nm.A0E(c4mk, "music_asset_id", composerMusicData.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMusicData.A03, "music_track_params");
            AbstractC39481nm.A0E(c4mk, "progressive_url", composerMusicData.A09);
            AbstractC39481nm.A0E(c4mk, "small_album_cover", composerMusicData.A0A);
            AbstractC39481nm.A0E(c4mk, "song_title", composerMusicData.A0B);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerMusicData) {
                ComposerMusicData composerMusicData = (ComposerMusicData) obj;
                if (!C24750yX.areEqual(this.A04, composerMusicData.A04) || !C24750yX.areEqual(this.A05, composerMusicData.A05) || !C24750yX.areEqual(this.A06, composerMusicData.A06) || this.A00 != composerMusicData.A00 || this.A01 != composerMusicData.A01 || this.A0C != composerMusicData.A0C || !C24750yX.areEqual(this.A07, composerMusicData.A07) || !C24750yX.areEqual(this.A02, composerMusicData.A02) || !C24750yX.areEqual(this.A08, composerMusicData.A08) || !C24750yX.areEqual(this.A03, composerMusicData.A03) || !C24750yX.areEqual(this.A09, composerMusicData.A09) || !C24750yX.areEqual(this.A0A, composerMusicData.A0A) || !C24750yX.areEqual(this.A0B, composerMusicData.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A03, C2N6.A04(this.A08, C2N6.A04(this.A02, C2N6.A04(this.A07, C2N6.A02((((C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A03(this.A04))) * 31) + this.A00) * 31) + this.A01, this.A0C))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A0C ? 1 : 0);
        C18P.A10(parcel, this.A07);
        MediaData mediaData = this.A02;
        if (mediaData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaData.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A08);
        MusicTrackParams musicTrackParams = this.A03;
        if (musicTrackParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            musicTrackParams.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        parcel.writeString(this.A0B);
    }
}
