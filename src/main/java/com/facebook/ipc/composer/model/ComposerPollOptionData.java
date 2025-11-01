package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.composer.model.richtext.ComposerRichTextStyle;
import com.facebook.ipc.media.data.MediaData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.SUF;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerPollOptionData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(91);
    public ComposerMusicData A00;
    public SUF A01;
    public ComposerRichTextStyle A02;
    public MediaData A03;
    public Long A04;
    public String A05;
    public String A06;
    public String A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x00c4, TryCatch #0 {Exception -> 0x00c4, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x0039, B:16:0x0041, B:17:0x004a, B:19:0x0052, B:20:0x0057, B:22:0x005f, B:23:0x0064, B:25:0x006c, B:26:0x0071, B:28:0x0079, B:29:0x0083, B:31:0x008b, B:32:0x0094, B:34:0x009c, B:8:0x001f), top: B:40:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            MediaData mediaData = null;
            ComposerMusicData composerMusicData = null;
            String strA04 = null;
            String strA042 = null;
            Long lA19 = null;
            SUF suf = null;
            ComposerRichTextStyle composerRichTextStyle = null;
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1782920192:
                                if (!strA1q.equals("image_media")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    mediaData = (MediaData) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaData.class);
                                    break;
                                }
                            case -906365777:
                                if (strA1q.equals("satp_media")) {
                                    composerRichTextStyle = (ComposerRichTextStyle) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerRichTextStyle.class);
                                    break;
                                }
                                break;
                            case -358451529:
                                if (strA1q.equals("option_text")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "optionText");
                                    break;
                                }
                                break;
                            case -358448041:
                                if (strA1q.equals("option_time")) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 103935146:
                                if (strA1q.equals("option_gif_url")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 260112024:
                                if (strA1q.equals("option_photo_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 832452671:
                                if (strA1q.equals("poll_option_media_type")) {
                                    suf = (SUF) AbstractC39481nm.A03(abstractC78133k5, c4mv, SUF.class);
                                    break;
                                }
                                break;
                            case 1583272266:
                                if (strA1q.equals("music_media")) {
                                    composerMusicData = (ComposerMusicData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerMusicData.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerPollOptionData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerPollOptionData composerPollOptionData = new ComposerPollOptionData();
            composerPollOptionData.A03 = mediaData;
            composerPollOptionData.A00 = composerMusicData;
            composerPollOptionData.A05 = strA04;
            composerPollOptionData.A06 = strA042;
            C2N6.A07(strA043, "optionText");
            composerPollOptionData.A07 = strA043;
            composerPollOptionData.A04 = lA19;
            composerPollOptionData.A01 = suf;
            composerPollOptionData.A02 = composerRichTextStyle;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerPollOptionData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerPollOptionData composerPollOptionData = (ComposerPollOptionData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPollOptionData.A03, "image_media");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPollOptionData.A00, "music_media");
            AbstractC39481nm.A0E(c4mk, "option_gif_url", composerPollOptionData.A05);
            AbstractC39481nm.A0E(c4mk, "option_photo_url", composerPollOptionData.A06);
            AbstractC39481nm.A0E(c4mk, "option_text", composerPollOptionData.A07);
            AbstractC39481nm.A0D(c4mk, composerPollOptionData.A04, "option_time");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPollOptionData.A01, "poll_option_media_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPollOptionData.A02, "satp_media");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerPollOptionData) {
                ComposerPollOptionData composerPollOptionData = (ComposerPollOptionData) obj;
                if (!C24750yX.areEqual(this.A03, composerPollOptionData.A03) || !C24750yX.areEqual(this.A00, composerPollOptionData.A00) || !C24750yX.areEqual(this.A05, composerPollOptionData.A05) || !C24750yX.areEqual(this.A06, composerPollOptionData.A06) || !C24750yX.areEqual(this.A07, composerPollOptionData.A07) || !C24750yX.areEqual(this.A04, composerPollOptionData.A04) || this.A01 != composerPollOptionData.A01 || !C24750yX.areEqual(this.A02, composerPollOptionData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A04(this.A04, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A00, C2N6.A03(this.A03)))))) * 31) + AbstractC165647oU.A08(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        MediaData mediaData = this.A03;
        if (mediaData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaData.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A00, i);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        parcel.writeString(this.A07);
        C18P.A0z(parcel, this.A04);
        C18P.A0x(parcel, this.A01);
        ComposerRichTextStyle composerRichTextStyle = this.A02;
        if (composerRichTextStyle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerRichTextStyle.writeToParcel(parcel, i);
        }
    }
}
