package com.facebook.video.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FBCropKeyframe implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(78);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0019 A[Catch: Exception -> 0x006d, TryCatch #0 {Exception -> 0x006d, blocks: (B:38:0x0006, B:40:0x000e, B:41:0x0016, B:42:0x0019, B:46:0x0025, B:48:0x002d, B:49:0x0032, B:51:0x003a, B:52:0x003f, B:54:0x0047, B:55:0x004c, B:57:0x0054, B:58:0x0059, B:60:0x0062, B:43:0x001c), top: B:66:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            int iA1y = 0;
            float fA1e4 = 1.0f;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -40300674:
                                if (!strA0q.equals("rotation")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                            case 109250890:
                                if (strA0q.equals("scale")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1381039842:
                                if (strA0q.equals("position_x")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1381039843:
                                if (strA0q.equals("position_y")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1590012271:
                                if (strA0q.equals("timestamp_ms")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FBCropKeyframe.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new FBCropKeyframe(iA1y, fA1e, fA1e2, fA1e3, fA1e4);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FBCropKeyframe fBCropKeyframe = (FBCropKeyframe) obj;
            c4mk.A0m();
            float f = fBCropKeyframe.A00;
            c4mk.A16("position_x");
            c4mk.A0p(f);
            float f2 = fBCropKeyframe.A01;
            c4mk.A16("position_y");
            c4mk.A0p(f2);
            float f3 = fBCropKeyframe.A02;
            c4mk.A16("rotation");
            c4mk.A0p(f3);
            float f4 = fBCropKeyframe.A03;
            c4mk.A16("scale");
            c4mk.A0p(f4);
            ECK.A1W(c4mk, "timestamp_ms", fBCropKeyframe.A04);
        }
    }

    public FBCropKeyframe(int i, float f, float f2, float f3, float f4) {
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = f4;
        this.A04 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FBCropKeyframe) {
                FBCropKeyframe fBCropKeyframe = (FBCropKeyframe) obj;
                if (this.A00 != fBCropKeyframe.A00 || this.A01 != fBCropKeyframe.A01 || this.A02 != fBCropKeyframe.A02 || this.A03 != fBCropKeyframe.A03 || this.A04 != fBCropKeyframe.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC50865Og0.A01(this.A00), this.A01), this.A02), this.A03) * 31) + this.A04;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
        parcel.writeInt(this.A04);
    }
}
