package com.facebook.fbshorts.sharesheet.createreelfromvod.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.video.creativeediting.model.VideoCreativeEditingData;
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
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerCreateReelFromVodData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(85);
    public Uri A00;
    public InspirationEditingData A01;
    public MediaData A02;
    public VideoCreativeEditingData A03;
    public Boolean A04;
    public Long A05;
    public String A06;
    public String A07;
    public String A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x00c7, TryCatch #0 {Exception -> 0x00c7, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0029, B:13:0x0031, B:14:0x0036, B:16:0x003f, B:17:0x0048, B:19:0x0050, B:20:0x0055, B:22:0x005d, B:23:0x0066, B:25:0x006e, B:26:0x0073, B:28:0x007b, B:29:0x0080, B:31:0x0088, B:32:0x008d, B:34:0x0095, B:35:0x009a, B:37:0x00a2, B:8:0x001f), top: B:43:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            Uri uri = null;
            InspirationEditingData inspirationEditingData = null;
            Boolean boolA0h = null;
            Long lA19 = null;
            String strA042 = null;
            MediaData mediaDataA0U = null;
            String strA043 = null;
            VideoCreativeEditingData videoCreativeEditingData = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2027048256:
                                if (!strA0q.equals("is_reels_creation_selected")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -1276602435:
                                if (strA0q.equals("video_creative_editing_data")) {
                                    videoCreativeEditingData = (VideoCreativeEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoCreativeEditingData.class);
                                    break;
                                }
                                break;
                            case 376366423:
                                if (strA0q.equals("reel_description")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 686165599:
                                if (strA0q.equals("currently_selected_reel_thumbnail_uri")) {
                                    uri = (Uri) AbstractC39481nm.A03(abstractC78133k5, c4mv, Uri.class);
                                    break;
                                }
                                break;
                            case 867845496:
                                if (strA0q.equals("original_media_item_duration_in_ms")) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1422367829:
                                if (strA0q.equals("currently_selected_reel_thumbnail_handle")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1647499262:
                                if (strA0q.equals("reels_composer_media_data")) {
                                    mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1661853540:
                                if (strA0q.equals("session_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2019032358:
                                if (strA0q.equals("inspiration_editing_data")) {
                                    inspirationEditingData = (InspirationEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEditingData.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerCreateReelFromVodData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerCreateReelFromVodData composerCreateReelFromVodData = new ComposerCreateReelFromVodData();
            composerCreateReelFromVodData.A06 = strA04;
            composerCreateReelFromVodData.A00 = uri;
            composerCreateReelFromVodData.A01 = inspirationEditingData;
            composerCreateReelFromVodData.A04 = boolA0h;
            composerCreateReelFromVodData.A05 = lA19;
            composerCreateReelFromVodData.A07 = strA042;
            composerCreateReelFromVodData.A02 = mediaDataA0U;
            composerCreateReelFromVodData.A08 = strA043;
            composerCreateReelFromVodData.A03 = videoCreativeEditingData;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerCreateReelFromVodData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerCreateReelFromVodData composerCreateReelFromVodData = (ComposerCreateReelFromVodData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "currently_selected_reel_thumbnail_handle", composerCreateReelFromVodData.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerCreateReelFromVodData.A00, "currently_selected_reel_thumbnail_uri");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerCreateReelFromVodData.A01, "inspiration_editing_data");
            AbstractC39481nm.A09(c4mk, composerCreateReelFromVodData.A04, "is_reels_creation_selected");
            AbstractC39481nm.A0D(c4mk, composerCreateReelFromVodData.A05, "original_media_item_duration_in_ms");
            AbstractC39481nm.A0E(c4mk, "reel_description", composerCreateReelFromVodData.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerCreateReelFromVodData.A02, "reels_composer_media_data");
            AbstractC39481nm.A0E(c4mk, "session_id", composerCreateReelFromVodData.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerCreateReelFromVodData.A03, "video_creative_editing_data");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerCreateReelFromVodData) {
                ComposerCreateReelFromVodData composerCreateReelFromVodData = (ComposerCreateReelFromVodData) obj;
                if (!C24750yX.areEqual(this.A06, composerCreateReelFromVodData.A06) || !C24750yX.areEqual(this.A00, composerCreateReelFromVodData.A00) || !C24750yX.areEqual(this.A01, composerCreateReelFromVodData.A01) || !C24750yX.areEqual(this.A04, composerCreateReelFromVodData.A04) || !C24750yX.areEqual(this.A05, composerCreateReelFromVodData.A05) || !C24750yX.areEqual(this.A07, composerCreateReelFromVodData.A07) || !C24750yX.areEqual(this.A02, composerCreateReelFromVodData.A02) || !C24750yX.areEqual(this.A08, composerCreateReelFromVodData.A08) || !C24750yX.areEqual(this.A03, composerCreateReelFromVodData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A08, C2N6.A04(this.A02, C2N6.A04(this.A07, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A06)))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A06);
        C18P.A0w(parcel, this.A00, i);
        InspirationEditingData inspirationEditingData = this.A01;
        if (inspirationEditingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationEditingData.writeToParcel(parcel, i);
        }
        AbstractC93764aE.A0o(parcel, this.A04);
        C18P.A0z(parcel, this.A05);
        C18P.A10(parcel, this.A07);
        AbstractC50866Og1.A0z(parcel, this.A02, i);
        C18P.A10(parcel, this.A08);
        VideoCreativeEditingData videoCreativeEditingData = this.A03;
        if (videoCreativeEditingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            videoCreativeEditingData.writeToParcel(parcel, i);
        }
    }
}
