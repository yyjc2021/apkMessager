package com.facebook.composer.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECE;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerMediaMetaAiImagineMetaData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(15);
    public Long A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x00e0, TryCatch #0 {Exception -> 0x00e0, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002b, B:13:0x0033, B:14:0x0038, B:16:0x0040, B:17:0x0045, B:19:0x004d, B:20:0x0052, B:22:0x005a, B:23:0x005f, B:25:0x0067, B:26:0x006c, B:28:0x0074, B:29:0x0079, B:31:0x0085, B:32:0x008a, B:34:0x0092, B:35:0x0097, B:37:0x009f, B:38:0x00a5, B:40:0x00ad, B:41:0x00b3, B:43:0x00bb, B:8:0x0021), top: B:49:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            Long lA19 = null;
            Long lA192 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA046 = null;
            boolean zA1S = false;
            String strA047 = null;
            String strA048 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2061768941:
                                if (!strA0q.equals("audio_asset_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -900774058:
                                if (strA0q.equals("media_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -724371246:
                                if (strA0q.equals("audio_start_time_ms")) {
                                    lA192 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -391211750:
                                if (strA0q.equals("post_id")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -388807511:
                                if (strA0q.equals("content_url")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 172934832:
                                if (strA0q.equals("campaign_key")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 712986815:
                                if (strA0q.equals(ECE.A00(51))) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1205731463:
                                if (strA0q.equals("prompt_piece_id")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1265524214:
                                if (strA0q.equals("audio_duration_time_ms")) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1614156501:
                                if (strA0q.equals("mute_video")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1939875509:
                                if (strA0q.equals("media_type")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMediaMetaAiImagineMetaData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerMediaMetaAiImagineMetaData composerMediaMetaAiImagineMetaData = new ComposerMediaMetaAiImagineMetaData();
            composerMediaMetaAiImagineMetaData.A02 = strA04;
            composerMediaMetaAiImagineMetaData.A00 = lA19;
            composerMediaMetaAiImagineMetaData.A01 = lA192;
            composerMediaMetaAiImagineMetaData.A03 = strA042;
            composerMediaMetaAiImagineMetaData.A04 = strA043;
            composerMediaMetaAiImagineMetaData.A05 = strA044;
            composerMediaMetaAiImagineMetaData.A06 = strA045;
            composerMediaMetaAiImagineMetaData.A07 = strA046;
            composerMediaMetaAiImagineMetaData.A0A = zA1S;
            composerMediaMetaAiImagineMetaData.A08 = strA047;
            composerMediaMetaAiImagineMetaData.A09 = strA048;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerMediaMetaAiImagineMetaData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerMediaMetaAiImagineMetaData composerMediaMetaAiImagineMetaData = (ComposerMediaMetaAiImagineMetaData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "audio_asset_id", composerMediaMetaAiImagineMetaData.A02);
            AbstractC39481nm.A0D(c4mk, composerMediaMetaAiImagineMetaData.A00, "audio_duration_time_ms");
            AbstractC39481nm.A0D(c4mk, composerMediaMetaAiImagineMetaData.A01, "audio_start_time_ms");
            AbstractC39481nm.A0E(c4mk, ECE.A00(51), composerMediaMetaAiImagineMetaData.A03);
            AbstractC39481nm.A0E(c4mk, "campaign_key", composerMediaMetaAiImagineMetaData.A04);
            AbstractC39481nm.A0E(c4mk, "content_url", composerMediaMetaAiImagineMetaData.A05);
            AbstractC39481nm.A0E(c4mk, "media_id", composerMediaMetaAiImagineMetaData.A06);
            AbstractC39481nm.A0E(c4mk, "media_type", composerMediaMetaAiImagineMetaData.A07);
            boolean z = composerMediaMetaAiImagineMetaData.A0A;
            c4mk.A16("mute_video");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "post_id", composerMediaMetaAiImagineMetaData.A08);
            AbstractC39481nm.A0E(c4mk, "prompt_piece_id", composerMediaMetaAiImagineMetaData.A09);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerMediaMetaAiImagineMetaData) {
                ComposerMediaMetaAiImagineMetaData composerMediaMetaAiImagineMetaData = (ComposerMediaMetaAiImagineMetaData) obj;
                if (!C24750yX.areEqual(this.A02, composerMediaMetaAiImagineMetaData.A02) || !C24750yX.areEqual(this.A00, composerMediaMetaAiImagineMetaData.A00) || !C24750yX.areEqual(this.A01, composerMediaMetaAiImagineMetaData.A01) || !C24750yX.areEqual(this.A03, composerMediaMetaAiImagineMetaData.A03) || !C24750yX.areEqual(this.A04, composerMediaMetaAiImagineMetaData.A04) || !C24750yX.areEqual(this.A05, composerMediaMetaAiImagineMetaData.A05) || !C24750yX.areEqual(this.A06, composerMediaMetaAiImagineMetaData.A06) || !C24750yX.areEqual(this.A07, composerMediaMetaAiImagineMetaData.A07) || this.A0A != composerMediaMetaAiImagineMetaData.A0A || !C24750yX.areEqual(this.A08, composerMediaMetaAiImagineMetaData.A08) || !C24750yX.areEqual(this.A09, composerMediaMetaAiImagineMetaData.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A02(C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A02)))))))), this.A0A)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A0z(parcel, this.A00);
        C18P.A0z(parcel, this.A01);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeInt(this.A0A ? 1 : 0);
        C18P.A10(parcel, this.A08);
        String str = this.A09;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
