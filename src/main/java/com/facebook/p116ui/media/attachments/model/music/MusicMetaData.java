package com.facebook.p116ui.media.attachments.model.music;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class MusicMetaData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(64);
    public int A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0087, TryCatch #0 {Exception -> 0x0087, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0036, B:16:0x003e, B:17:0x0048, B:19:0x0050, B:20:0x005a, B:22:0x0062, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -378601952:
                                if (!strA1q.equals("trim_start_ms")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                            case -373202742:
                                if (strA1q.equals("asset_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "assetId");
                                    break;
                                }
                                break;
                            case 1202474906:
                                if (strA1q.equals("music_picker_mode")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "musicPickerMode");
                                    break;
                                }
                                break;
                            case 1366322335:
                                if (strA1q.equals("music_browse_session_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "musicBrowseSessionId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MusicMetaData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MusicMetaData musicMetaData = new MusicMetaData();
            C2N6.A07(strA04, "assetId");
            musicMetaData.A01 = strA04;
            C2N6.A07(strA042, "musicBrowseSessionId");
            musicMetaData.A02 = strA042;
            C2N6.A07(strA043, "musicPickerMode");
            musicMetaData.A03 = strA043;
            musicMetaData.A00 = iA1y;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return musicMetaData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MusicMetaData musicMetaData = (MusicMetaData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "asset_id", musicMetaData.A01);
            AbstractC39481nm.A0E(c4mk, "music_browse_session_id", musicMetaData.A02);
            AbstractC39481nm.A0E(c4mk, "music_picker_mode", musicMetaData.A03);
            ECK.A1W(c4mk, "trim_start_ms", musicMetaData.A00);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MusicMetaData) {
                MusicMetaData musicMetaData = (MusicMetaData) obj;
                if (!C24750yX.areEqual(this.A01, musicMetaData.A01) || !C24750yX.areEqual(this.A02, musicMetaData.A02) || !C24750yX.areEqual(this.A03, musicMetaData.A03) || this.A00 != musicMetaData.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
    }
}
