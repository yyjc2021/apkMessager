package com.facebook.inspiration.capture.multicapture.remix.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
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
import p000X.C54144QqG;
import p000X.ECE;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationRemixableVideoAssetMetaData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(39);
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:54:0x001d A[Catch: Exception -> 0x00ba, TryCatch #0 {Exception -> 0x00ba, blocks: (B:50:0x000a, B:52:0x0012, B:53:0x001a, B:54:0x001d, B:58:0x002a, B:60:0x0032, B:61:0x0037, B:63:0x0040, B:64:0x0045, B:66:0x004d, B:67:0x0052, B:69:0x005a, B:70:0x005f, B:72:0x0068, B:73:0x006d, B:75:0x0076, B:76:0x0081, B:78:0x008d, B:79:0x0092, B:81:0x009a, B:82:0x009f, B:84:0x00a8, B:55:0x0020), top: B:90:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            int iA1y = 0;
            int iA1y2 = 0;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = "";
            String strA046 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1838388567:
                                if (!strA0q.equals("soundtrack_info_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1634804297:
                                if (strA0q.equals("video_download_session_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1459502776:
                                if (strA0q.equals("soundtrack_info_type")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -784763565:
                                if (strA0q.equals("is_captured")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -525783333:
                                if (strA0q.equals("video_owner_name")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -178262404:
                                if (strA0q.equals("video_download_url")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "videoDownloadUrl");
                                    break;
                                }
                                break;
                            case 115581542:
                                if (strA0q.equals(ECE.A00(18))) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1020038929:
                                if (strA0q.equals("soundtrack_info_audio_asset_start_time_in_ms")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1151387487:
                                if (strA0q.equals(TraceFieldType.VideoId)) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "videoId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationRemixableVideoAssetMetaData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationRemixableVideoAssetMetaData(strA04, strA042, strA043, strA045, strA046, strA044, iA1y, iA1y2, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationRemixableVideoAssetMetaData inspirationRemixableVideoAssetMetaData = (InspirationRemixableVideoAssetMetaData) obj;
            c4mk.A0m();
            boolean z = inspirationRemixableVideoAssetMetaData.A08;
            c4mk.A16("is_captured");
            c4mk.A1D(z);
            String strA00 = ECE.A00(18);
            int i = inspirationRemixableVideoAssetMetaData.A00;
            c4mk.A16(strA00);
            c4mk.A0q(i);
            int i2 = inspirationRemixableVideoAssetMetaData.A01;
            c4mk.A16("soundtrack_info_audio_asset_start_time_in_ms");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "soundtrack_info_id", inspirationRemixableVideoAssetMetaData.A02);
            AbstractC39481nm.A0E(c4mk, "soundtrack_info_type", inspirationRemixableVideoAssetMetaData.A03);
            AbstractC39481nm.A0E(c4mk, "video_download_session_id", inspirationRemixableVideoAssetMetaData.A04);
            AbstractC39481nm.A0E(c4mk, "video_download_url", inspirationRemixableVideoAssetMetaData.A05);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.VideoId, inspirationRemixableVideoAssetMetaData.A06);
            AbstractC39481nm.A0E(c4mk, "video_owner_name", inspirationRemixableVideoAssetMetaData.A07);
            c4mk.A0j();
        }
    }

    public InspirationRemixableVideoAssetMetaData(String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, boolean z) {
        this.A08 = z;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        C2N6.A07(str4, "videoDownloadUrl");
        this.A05 = str4;
        C2N6.A07(str5, "videoId");
        this.A06 = str5;
        this.A07 = str6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationRemixableVideoAssetMetaData) {
                InspirationRemixableVideoAssetMetaData inspirationRemixableVideoAssetMetaData = (InspirationRemixableVideoAssetMetaData) obj;
                if (this.A08 != inspirationRemixableVideoAssetMetaData.A08 || this.A00 != inspirationRemixableVideoAssetMetaData.A00 || this.A01 != inspirationRemixableVideoAssetMetaData.A01 || !C24750yX.areEqual(this.A02, inspirationRemixableVideoAssetMetaData.A02) || !C24750yX.areEqual(this.A03, inspirationRemixableVideoAssetMetaData.A03) || !C24750yX.areEqual(this.A04, inspirationRemixableVideoAssetMetaData.A04) || !C24750yX.areEqual(this.A05, inspirationRemixableVideoAssetMetaData.A05) || !C24750yX.areEqual(this.A06, inspirationRemixableVideoAssetMetaData.A06) || !C24750yX.areEqual(this.A07, inspirationRemixableVideoAssetMetaData.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, (((C2N6.A05(this.A08) * 31) + this.A00) * 31) + this.A01))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        String str = this.A07;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
