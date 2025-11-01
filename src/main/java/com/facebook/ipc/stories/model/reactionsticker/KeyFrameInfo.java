package com.facebook.ipc.stories.model.reactionsticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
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
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.HVy;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class KeyFrameInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(1);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x00ab, TryCatch #0 {Exception -> 0x00ab, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x0035, B:16:0x003d, B:17:0x0042, B:19:0x004a, B:20:0x004f, B:22:0x0057, B:23:0x0061, B:25:0x0069, B:26:0x006e, B:28:0x0076, B:29:0x0080, B:31:0x0088, B:32:0x0092, B:34:0x009a, B:8:0x001f), top: B:40:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            float fA1e4 = 0.0f;
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2129583217:
                                if (!strA1q.equals("static_frame_height_percentage")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                            case -1613358097:
                                if (strA1q.equals("static_frame_left_percentage")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1503741898:
                                if (strA1q.equals("static_frame_width_percentage")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1447117035:
                                if (strA1q.equals("animation_type")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "animationType");
                                    break;
                                }
                                break;
                            case 865741319:
                                if (strA1q.equals("static_frame_top_percentage")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1173911478:
                                if (strA1q.equals("animation_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "animationId");
                                    break;
                                }
                                break;
                            case 1295046590:
                                if (strA1q.equals("key_frame_asset")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "keyFrameAsset");
                                    break;
                                }
                                break;
                            case 1670893660:
                                if (strA1q.equals("static_frame")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "staticFrame");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, KeyFrameInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new KeyFrameInfo(strA04, strA042, strA043, strA044, fA1e, fA1e2, fA1e3, fA1e4);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            KeyFrameInfo keyFrameInfo = (KeyFrameInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "animation_id", keyFrameInfo.A04);
            AbstractC39481nm.A0E(c4mk, "animation_type", keyFrameInfo.A05);
            AbstractC39481nm.A0E(c4mk, "key_frame_asset", keyFrameInfo.A06);
            AbstractC39481nm.A0E(c4mk, "static_frame", keyFrameInfo.A07);
            float f = keyFrameInfo.A00;
            c4mk.A16("static_frame_height_percentage");
            c4mk.A0p(f);
            float f2 = keyFrameInfo.A01;
            c4mk.A16("static_frame_left_percentage");
            c4mk.A0p(f2);
            float f3 = keyFrameInfo.A02;
            c4mk.A16("static_frame_top_percentage");
            c4mk.A0p(f3);
            float f4 = keyFrameInfo.A03;
            c4mk.A16("static_frame_width_percentage");
            c4mk.A0p(f4);
            c4mk.A0j();
        }
    }

    public KeyFrameInfo(String str, String str2, String str3, String str4, float f, float f2, float f3, float f4) {
        C2N6.A07(str, "animationId");
        this.A04 = str;
        C2N6.A07(str2, "animationType");
        this.A05 = str2;
        C2N6.A07(str3, "keyFrameAsset");
        this.A06 = str3;
        C2N6.A07(str4, "staticFrame");
        this.A07 = str4;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = f4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KeyFrameInfo) {
                KeyFrameInfo keyFrameInfo = (KeyFrameInfo) obj;
                if (!C24750yX.areEqual(this.A04, keyFrameInfo.A04) || !C24750yX.areEqual(this.A05, keyFrameInfo.A05) || !C24750yX.areEqual(this.A06, keyFrameInfo.A06) || !C24750yX.areEqual(this.A07, keyFrameInfo.A07) || this.A00 != keyFrameInfo.A00 || this.A01 != keyFrameInfo.A01 || this.A02 != keyFrameInfo.A02 || this.A03 != keyFrameInfo.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A03(this.A04)))), this.A00), this.A01), this.A02), this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
    }
}
