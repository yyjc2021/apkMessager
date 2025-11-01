package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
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
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import p000X.QKJ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class VideoSegmentContext implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(9);
    public int A00;
    public int A01;
    public Boolean A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002d, B:14:0x0034, B:16:0x003c, B:17:0x0043, B:19:0x004b, B:20:0x0052, B:22:0x005a, B:23:0x0061, B:25:0x0069, B:26:0x0070, B:28:0x0078, B:8:0x001b), top: B:34:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QKJ qkj = new QKJ();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -934799816:
                                if (!strA0q.equals("video_description")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qkj.A05 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -549498480:
                                if (strA0q.equals("original_media_height")) {
                                    qkj.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -482270773:
                                if (strA0q.equals("device_serial_number")) {
                                    qkj.A03 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 226484026:
                                if (strA0q.equals("photo_maker_note")) {
                                    qkj.A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1154224509:
                                if (strA0q.equals("has_audio_track")) {
                                    qkj.A02 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1243167805:
                                if (strA0q.equals("original_media_width")) {
                                    qkj.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, VideoSegmentContext.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new VideoSegmentContext(qkj);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            VideoSegmentContext videoSegmentContext = (VideoSegmentContext) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "device_serial_number", videoSegmentContext.A03);
            AbstractC39481nm.A09(c4mk, videoSegmentContext.A02, "has_audio_track");
            int i = videoSegmentContext.A00;
            c4mk.A16("original_media_height");
            c4mk.A0q(i);
            int i2 = videoSegmentContext.A01;
            c4mk.A16("original_media_width");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "photo_maker_note", videoSegmentContext.A04);
            AbstractC39481nm.A0E(c4mk, "video_description", videoSegmentContext.A05);
            c4mk.A0j();
        }
    }

    public VideoSegmentContext(QKJ qkj) {
        this.A03 = qkj.A03;
        this.A02 = qkj.A02;
        this.A00 = qkj.A00;
        this.A01 = qkj.A01;
        this.A04 = qkj.A04;
        this.A05 = qkj.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public VideoSegmentContext(Boolean bool, String str, String str2, String str3, int i, int i2) {
        this.A03 = str;
        this.A02 = bool;
        this.A00 = i;
        this.A01 = i2;
        this.A04 = str2;
        this.A05 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoSegmentContext) {
                VideoSegmentContext videoSegmentContext = (VideoSegmentContext) obj;
                if (!C24750yX.areEqual(this.A03, videoSegmentContext.A03) || !C24750yX.areEqual(this.A02, videoSegmentContext.A02) || this.A00 != videoSegmentContext.A00 || this.A01 != videoSegmentContext.A01 || !C24750yX.areEqual(this.A04, videoSegmentContext.A04) || !C24750yX.areEqual(this.A05, videoSegmentContext.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, (((C2N6.A04(this.A02, C2N6.A03(this.A03)) * 31) + this.A00) * 31) + this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A03);
        AbstractC93764aE.A0o(parcel, this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        C18P.A10(parcel, this.A04);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
