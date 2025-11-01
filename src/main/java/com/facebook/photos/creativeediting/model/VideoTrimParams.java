package com.facebook.photos.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C272118f;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C48634NDk;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51155Ol7;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.InterfaceC09250Jq;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class VideoTrimParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(73);
    public int A00;
    public int A01;
    public int A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0086, TryCatch #0 {Exception -> 0x0086, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0033, B:16:0x003c, B:17:0x0043, B:19:0x004b, B:20:0x0052, B:22:0x005a, B:23:0x0061, B:25:0x006a, B:26:0x0071, B:28:0x0079, B:8:0x001b), top: B:34:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C48634NDk c48634NDk = new C48634NDk();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1858196122:
                                if (!strA1q.equals("is_manual_trim")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c48634NDk.A04 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -666543074:
                                if (strA1q.equals("trim_start_time_ms")) {
                                    c48634NDk.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -376207781:
                                if (strA1q.equals("is_unsafe")) {
                                    c48634NDk.A05 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 350199773:
                                if (strA1q.equals("is_auto_trim")) {
                                    c48634NDk.A03 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 624878679:
                                if (strA1q.equals("trim_end_time_ms")) {
                                    c48634NDk.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 2002227139:
                                if (strA1q.equals("scroll_start_offset_ms")) {
                                    c48634NDk.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, VideoTrimParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new VideoTrimParams(c48634NDk);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            VideoTrimParams videoTrimParams = (VideoTrimParams) obj;
            c4mk.A0m();
            boolean z = videoTrimParams.A03;
            c4mk.A16("is_auto_trim");
            c4mk.A1D(z);
            boolean z2 = videoTrimParams.A04;
            c4mk.A16("is_manual_trim");
            c4mk.A1D(z2);
            boolean z3 = videoTrimParams.A05;
            c4mk.A16("is_unsafe");
            c4mk.A1D(z3);
            int i = videoTrimParams.A00;
            c4mk.A16("scroll_start_offset_ms");
            c4mk.A0q(i);
            int i2 = videoTrimParams.A01;
            c4mk.A16("trim_end_time_ms");
            c4mk.A0q(i2);
            ECK.A1W(c4mk, "trim_start_time_ms", videoTrimParams.A02);
        }
    }

    public VideoTrimParams(C48634NDk c48634NDk) {
        this.A03 = c48634NDk.A03;
        this.A04 = c48634NDk.A04;
        this.A05 = c48634NDk.A05;
        this.A00 = c48634NDk.A00;
        this.A01 = c48634NDk.A01;
        int i = c48634NDk.A02;
        this.A02 = i;
        if (i < -1) {
            A00(this, "illegal_trim_start");
        }
        int i2 = this.A01;
        if (i2 < -1) {
            A00(this, "illegal_trim_end");
        }
        if ((i2 == -1 ? Integer.MAX_VALUE : i2) <= (i == -1 ? 0 : i)) {
            A00(this, "illegal_end_lower_equal_start");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final void A00(VideoTrimParams videoTrimParams, String str) {
        InterfaceC09250Jq interfaceC09250JqA02 = ((C51155Ol7) C272118f.A01(99493)).A02("invalid_video_trim_params", "VideoTrimParams", str);
        if (interfaceC09250JqA02 != null) {
            interfaceC09250JqA02.A8a("trimStartTimeMs", videoTrimParams.A02);
            interfaceC09250JqA02.A8a("trimEndTimeMs", videoTrimParams.A01);
            interfaceC09250JqA02.A8d("isAutoTrim", videoTrimParams.A03);
            interfaceC09250JqA02.A8d("isManual", videoTrimParams.A04);
            interfaceC09250JqA02.A8a("scrollStartOffsetMs", videoTrimParams.A00);
            interfaceC09250JqA02.report();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoTrimParams) {
                VideoTrimParams videoTrimParams = (VideoTrimParams) obj;
                if (this.A03 != videoTrimParams.A03 || this.A04 != videoTrimParams.A04 || this.A05 != videoTrimParams.A05 || this.A00 != videoTrimParams.A00 || this.A01 != videoTrimParams.A01 || this.A02 != videoTrimParams.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C2N6.A02(C2N6.A02(C2N6.A05(this.A03), this.A04), this.A05) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
    }
}
