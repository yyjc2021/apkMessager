package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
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
public final class RemoteAutoCreatedReelMediaItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(5);
    public MusicTrackParams A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0021 A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001e, B:7:0x0021, B:11:0x002e, B:13:0x0036, B:14:0x003b, B:16:0x0043, B:17:0x0048, B:19:0x0051, B:20:0x0056, B:22:0x005f, B:23:0x0064, B:25:0x006c, B:26:0x0071, B:28:0x0079, B:29:0x007e, B:31:0x0086, B:32:0x008f, B:34:0x0098, B:35:0x00a3, B:37:0x00ab, B:38:0x00b1, B:40:0x00ba, B:41:0x00c6, B:43:0x00ce, B:8:0x0024), top: B:49:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            MusicTrackParams musicTrackParams = null;
            Integer numA0l = null;
            Integer numA0l2 = null;
            boolean zA1S = false;
            Integer numA0l3 = null;
            Integer numA0l4 = null;
            String strA0z = "";
            String strA04 = "";
            String strA0z2 = "";
            String strA042 = "";
            String strA0z3 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -636516523:
                                if (!strA0q.equals("original_height")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    numA0l3 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                            case 3355:
                                if (strA0q.equals("id")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "id");
                                    break;
                                }
                                break;
                            case 116076:
                                if (strA0q.equals(TraceFieldType.Uri)) {
                                    strA0z3 = ECH.A0z(abstractC78133k5, TraceFieldType.Uri);
                                    break;
                                }
                                break;
                            case 110541305:
                                if (strA0q.equals("token")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "token");
                                    break;
                                }
                                break;
                            case 127171878:
                                if (strA0q.equals("is_video")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 340878935:
                                if (strA0q.equals("gradient_background_color_top")) {
                                    numA0l2 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 761025740:
                                if (strA0q.equals("audio_asset_music_track_params")) {
                                    musicTrackParams = (MusicTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicTrackParams.class);
                                    break;
                                }
                                break;
                            case 1104502065:
                                if (strA0q.equals("type_of_highlight")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "typeOfHighlight");
                                    break;
                                }
                                break;
                            case 1306574313:
                                if (strA0q.equals("gradient_background_color_bottom")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1825632153:
                                if (strA0q.equals("thumbnail_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "thumbnailUri");
                                    break;
                                }
                                break;
                            case 1933097432:
                                if (strA0q.equals("original_width")) {
                                    numA0l4 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, RemoteAutoCreatedReelMediaItem.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new RemoteAutoCreatedReelMediaItem(musicTrackParams, numA0l, numA0l2, numA0l3, numA0l4, strA0z, strA04, strA0z2, strA042, strA0z3, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            RemoteAutoCreatedReelMediaItem remoteAutoCreatedReelMediaItem = (RemoteAutoCreatedReelMediaItem) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, remoteAutoCreatedReelMediaItem.A00, "audio_asset_music_track_params");
            AbstractC39481nm.A0C(c4mk, remoteAutoCreatedReelMediaItem.A01, "gradient_background_color_bottom");
            AbstractC39481nm.A0C(c4mk, remoteAutoCreatedReelMediaItem.A02, "gradient_background_color_top");
            AbstractC39481nm.A0E(c4mk, "id", remoteAutoCreatedReelMediaItem.A05);
            boolean z = remoteAutoCreatedReelMediaItem.A0A;
            c4mk.A16("is_video");
            c4mk.A1D(z);
            AbstractC39481nm.A0C(c4mk, remoteAutoCreatedReelMediaItem.A03, "original_height");
            AbstractC39481nm.A0C(c4mk, remoteAutoCreatedReelMediaItem.A04, "original_width");
            AbstractC39481nm.A0E(c4mk, "thumbnail_uri", remoteAutoCreatedReelMediaItem.A06);
            AbstractC39481nm.A0E(c4mk, "token", remoteAutoCreatedReelMediaItem.A07);
            AbstractC39481nm.A0E(c4mk, "type_of_highlight", remoteAutoCreatedReelMediaItem.A08);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, remoteAutoCreatedReelMediaItem.A09);
            c4mk.A0j();
        }
    }

    public RemoteAutoCreatedReelMediaItem(MusicTrackParams musicTrackParams, Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, String str3, String str4, String str5, boolean z) {
        this.A00 = musicTrackParams;
        this.A01 = num;
        this.A02 = num2;
        ECF.A1W(str);
        this.A05 = str;
        this.A0A = z;
        this.A03 = num3;
        this.A04 = num4;
        C2N6.A07(str2, "thumbnailUri");
        this.A06 = str2;
        C2N6.A07(str3, "token");
        this.A07 = str3;
        C2N6.A07(str4, "typeOfHighlight");
        this.A08 = str4;
        C2N6.A07(str5, TraceFieldType.Uri);
        this.A09 = str5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RemoteAutoCreatedReelMediaItem) {
                RemoteAutoCreatedReelMediaItem remoteAutoCreatedReelMediaItem = (RemoteAutoCreatedReelMediaItem) obj;
                if (!C24750yX.areEqual(this.A00, remoteAutoCreatedReelMediaItem.A00) || !C24750yX.areEqual(this.A01, remoteAutoCreatedReelMediaItem.A01) || !C24750yX.areEqual(this.A02, remoteAutoCreatedReelMediaItem.A02) || !C24750yX.areEqual(this.A05, remoteAutoCreatedReelMediaItem.A05) || this.A0A != remoteAutoCreatedReelMediaItem.A0A || !C24750yX.areEqual(this.A03, remoteAutoCreatedReelMediaItem.A03) || !C24750yX.areEqual(this.A04, remoteAutoCreatedReelMediaItem.A04) || !C24750yX.areEqual(this.A06, remoteAutoCreatedReelMediaItem.A06) || !C24750yX.areEqual(this.A07, remoteAutoCreatedReelMediaItem.A07) || !C24750yX.areEqual(this.A08, remoteAutoCreatedReelMediaItem.A08) || !C24750yX.areEqual(this.A09, remoteAutoCreatedReelMediaItem.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))), this.A0A)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC50866Og1.A10(parcel, this.A00, i);
        C18P.A0y(parcel, this.A01);
        C18P.A0y(parcel, this.A02);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A0A ? 1 : 0);
        C18P.A0y(parcel, this.A03);
        C18P.A0y(parcel, this.A04);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
    }
}
