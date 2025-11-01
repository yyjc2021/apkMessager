package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoCropParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(86);
    public double A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:51:0x001c A[Catch: Exception -> 0x0098, TryCatch #0 {Exception -> 0x0098, blocks: (B:47:0x0009, B:49:0x0011, B:50:0x0019, B:51:0x001c, B:55:0x0028, B:57:0x0031, B:58:0x0036, B:60:0x003e, B:61:0x0043, B:63:0x004b, B:64:0x0050, B:66:0x0058, B:67:0x005d, B:69:0x0065, B:70:0x006a, B:72:0x0072, B:73:0x0077, B:75:0x007f, B:76:0x0084, B:78:0x008d, B:52:0x001f), top: B:84:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            float fA1e4 = 0.0f;
            float fA1e5 = 0.0f;
            float fA1e6 = 0.0f;
            double dA12 = 0.0d;
            float fA1e7 = 0.0f;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1518229669:
                                if (!strA0q.equals("top_percent")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e7 = abstractC78133k5.A1e();
                                    break;
                                }
                            case -755984436:
                                if (strA0q.equals("offset_x")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -755984435:
                                if (strA0q.equals("offset_y")) {
                                    fA1e5 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -443960307:
                                if (strA0q.equals("left_percent")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -233895069:
                                if (strA0q.equals("crop_box_width")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 109250890:
                                if (strA0q.equals("scale")) {
                                    fA1e6 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 906192682:
                                if (strA0q.equals("crop_box_height")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1590012519:
                                if (strA0q.equals("timestamp_us")) {
                                    dA12 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoCropParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoCropParams(dA12, fA1e, fA1e2, fA1e3, fA1e4, fA1e5, fA1e6, fA1e7);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoCropParams inspirationVideoCropParams = (InspirationVideoCropParams) obj;
            c4mk.A0m();
            float f = inspirationVideoCropParams.A01;
            c4mk.A16("crop_box_height");
            c4mk.A0p(f);
            float f2 = inspirationVideoCropParams.A02;
            c4mk.A16("crop_box_width");
            c4mk.A0p(f2);
            float f3 = inspirationVideoCropParams.A03;
            c4mk.A16("left_percent");
            c4mk.A0p(f3);
            float f4 = inspirationVideoCropParams.A04;
            c4mk.A16("offset_x");
            c4mk.A0p(f4);
            float f5 = inspirationVideoCropParams.A05;
            c4mk.A16("offset_y");
            c4mk.A0p(f5);
            float f6 = inspirationVideoCropParams.A06;
            c4mk.A16("scale");
            c4mk.A0p(f6);
            double d = inspirationVideoCropParams.A00;
            c4mk.A16("timestamp_us");
            c4mk.A0o(d);
            AbstractC44814L6t.A1M(c4mk, "top_percent", inspirationVideoCropParams.A07);
        }
    }

    public InspirationVideoCropParams(double d, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.A01 = f;
        this.A02 = f2;
        this.A03 = f3;
        this.A04 = f4;
        this.A05 = f5;
        this.A06 = f6;
        this.A00 = d;
        this.A07 = f7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoCropParams) {
                InspirationVideoCropParams inspirationVideoCropParams = (InspirationVideoCropParams) obj;
                if (this.A01 != inspirationVideoCropParams.A01 || this.A02 != inspirationVideoCropParams.A02 || this.A03 != inspirationVideoCropParams.A03 || this.A04 != inspirationVideoCropParams.A04 || this.A05 != inspirationVideoCropParams.A05 || this.A06 != inspirationVideoCropParams.A06 || this.A00 != inspirationVideoCropParams.A00 || this.A07 != inspirationVideoCropParams.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(C2N6.A00(this.A00, AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC50865Og0.A01(this.A01), this.A02), this.A03), this.A04), this.A05), this.A06)), this.A07);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A04);
        parcel.writeFloat(this.A05);
        parcel.writeFloat(this.A06);
        parcel.writeDouble(this.A00);
        parcel.writeFloat(this.A07);
    }
}
