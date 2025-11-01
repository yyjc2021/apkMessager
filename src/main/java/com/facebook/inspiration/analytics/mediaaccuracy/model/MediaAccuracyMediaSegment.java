package com.facebook.inspiration.analytics.mediaaccuracy.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.location.platform.api.Location;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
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
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyMediaSegment implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(31);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:51:0x001c A[Catch: Exception -> 0x0099, TryCatch #0 {Exception -> 0x0099, blocks: (B:47:0x0009, B:49:0x0011, B:50:0x0019, B:51:0x001c, B:55:0x0028, B:57:0x0030, B:58:0x0035, B:60:0x003e, B:61:0x0043, B:63:0x004b, B:64:0x0050, B:66:0x0058, B:67:0x005d, B:69:0x0066, B:70:0x006b, B:72:0x0074, B:73:0x0079, B:75:0x0081, B:76:0x0086, B:78:0x008e, B:52:0x001f), top: B:84:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            String strA042 = null;
            int iA1y = -1;
            float fA1e = 1.0f;
            int iA1y2 = -1;
            int iA1y3 = -1;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1867331664:
                                if (!strA0q.equals("is_remix_original_segment")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1622313401:
                                if (strA0q.equals("trim_end_ms")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1468661111:
                                if (strA0q.equals("effect_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1182679087:
                                if (strA0q.equals("is_photo_segment")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -378601952:
                                if (strA0q.equals("trim_start_ms")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 116076:
                                if (strA0q.equals(TraceFieldType.Uri)) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 109641799:
                                if (strA0q.equals(Location.SPEED)) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 756220611:
                                if (strA0q.equals("original_duration_ms")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyMediaSegment.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyMediaSegment(strA04, strA042, fA1e, iA1y, iA1y2, iA1y3, zA1S, zA1S2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyMediaSegment mediaAccuracyMediaSegment = (MediaAccuracyMediaSegment) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "effect_id", mediaAccuracyMediaSegment.A04);
            boolean z = mediaAccuracyMediaSegment.A06;
            c4mk.A16("is_photo_segment");
            c4mk.A1D(z);
            boolean z2 = mediaAccuracyMediaSegment.A07;
            c4mk.A16("is_remix_original_segment");
            c4mk.A1D(z2);
            int i = mediaAccuracyMediaSegment.A01;
            c4mk.A16("original_duration_ms");
            c4mk.A0q(i);
            float f = mediaAccuracyMediaSegment.A00;
            c4mk.A16(Location.SPEED);
            c4mk.A0p(f);
            int i2 = mediaAccuracyMediaSegment.A02;
            c4mk.A16("trim_end_ms");
            c4mk.A0q(i2);
            int i3 = mediaAccuracyMediaSegment.A03;
            c4mk.A16("trim_start_ms");
            c4mk.A0q(i3);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, mediaAccuracyMediaSegment.A05);
            c4mk.A0j();
        }
    }

    public MediaAccuracyMediaSegment(String str, String str2, float f, int i, int i2, int i3, boolean z, boolean z2) {
        this.A04 = str;
        this.A06 = z;
        this.A07 = z2;
        this.A01 = i;
        this.A00 = f;
        this.A02 = i2;
        this.A03 = i3;
        this.A05 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyMediaSegment) {
                MediaAccuracyMediaSegment mediaAccuracyMediaSegment = (MediaAccuracyMediaSegment) obj;
                if (!C24750yX.areEqual(this.A04, mediaAccuracyMediaSegment.A04) || this.A06 != mediaAccuracyMediaSegment.A06 || this.A07 != mediaAccuracyMediaSegment.A07 || this.A01 != mediaAccuracyMediaSegment.A01 || this.A00 != mediaAccuracyMediaSegment.A00 || this.A02 != mediaAccuracyMediaSegment.A02 || this.A03 != mediaAccuracyMediaSegment.A03 || !C24750yX.areEqual(this.A05, mediaAccuracyMediaSegment.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, (((AbstractC36440HSv.A05((C2N6.A02(C2N6.A02(C2N6.A03(this.A04), this.A06), this.A07) * 31) + this.A01, this.A00) * 31) + this.A02) * 31) + this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A04);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A01);
        parcel.writeFloat(this.A00);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
