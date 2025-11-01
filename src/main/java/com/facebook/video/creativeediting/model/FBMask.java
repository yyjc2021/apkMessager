package com.facebook.video.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.EnumC39391nP;
import p000X.InterfaceC56045Rut;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FBMask implements Parcelable, InterfaceC56045Rut {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(80);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public Float A04;
    public Float A05;
    public Float A06;
    public String A07;
    public boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:54:0x001d A[Catch: Exception -> 0x00ab, TryCatch #0 {Exception -> 0x00ab, blocks: (B:50:0x000a, B:52:0x0012, B:53:0x001a, B:54:0x001d, B:58:0x0029, B:60:0x0031, B:61:0x0036, B:63:0x003e, B:64:0x0043, B:66:0x004b, B:67:0x0050, B:69:0x0058, B:70:0x005d, B:72:0x0065, B:73:0x006a, B:75:0x0072, B:76:0x0077, B:78:0x007f, B:79:0x0089, B:81:0x0092, B:82:0x0097, B:84:0x009f, B:55:0x0020), top: B:90:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            Float fA0k = null;
            float fA1e3 = 0.0f;
            Float fA0k2 = null;
            boolean zA1S = false;
            float fA1e4 = 0.0f;
            Float fA0k3 = null;
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1693837630:
                                if (!strA0q.equals("feather_alpha")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                            case -852420850:
                                if (strA0q.equals("center_x")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -852420849:
                                if (strA0q.equals("center_y")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -361805646:
                                if (strA0q.equals("height_percentage")) {
                                    fA0k2 = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 48012732:
                                if (strA0q.equals("corner_radius")) {
                                    fA0k = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 627674869:
                                if (strA0q.equals("inverted")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 732009752:
                                if (strA0q.equals("shape_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "shapeType");
                                    break;
                                }
                                break;
                            case 770040499:
                                if (strA0q.equals("width_percentage")) {
                                    fA0k3 = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 964805478:
                                if (strA0q.equals("rotation_degrees")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FBMask.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new FBMask(fA0k, fA0k2, fA0k3, strA04, fA1e, fA1e2, fA1e3, fA1e4, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FBMask fBMask = (FBMask) obj;
            c4mk.A0m();
            float f = fBMask.A00;
            c4mk.A16("center_x");
            c4mk.A0p(f);
            float f2 = fBMask.A01;
            c4mk.A16("center_y");
            c4mk.A0p(f2);
            AbstractC39481nm.A0B(c4mk, fBMask.A04, "corner_radius");
            float f3 = fBMask.A02;
            c4mk.A16("feather_alpha");
            c4mk.A0p(f3);
            AbstractC39481nm.A0B(c4mk, fBMask.A05, "height_percentage");
            boolean z = fBMask.A08;
            c4mk.A16("inverted");
            c4mk.A1D(z);
            float f4 = fBMask.A03;
            c4mk.A16("rotation_degrees");
            c4mk.A0p(f4);
            AbstractC39481nm.A0E(c4mk, "shape_type", fBMask.A07);
            AbstractC39481nm.A0B(c4mk, fBMask.A06, "width_percentage");
            c4mk.A0j();
        }
    }

    public FBMask(Float f, Float f2, Float f3, String str, float f4, float f5, float f6, float f7, boolean z) {
        this.A00 = f4;
        this.A01 = f5;
        this.A04 = f;
        this.A02 = f6;
        this.A05 = f2;
        this.A08 = z;
        this.A03 = f7;
        C2N6.A07(str, "shapeType");
        this.A07 = str;
        this.A06 = f3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FBMask) {
                FBMask fBMask = (FBMask) obj;
                if (this.A00 != fBMask.A00 || this.A01 != fBMask.A01 || !C24750yX.areEqual(this.A04, fBMask.A04) || this.A02 != fBMask.A02 || !C24750yX.areEqual(this.A05, fBMask.A05) || this.A08 != fBMask.A08 || this.A03 != fBMask.A03 || !C24750yX.areEqual(this.A07, fBMask.A07) || !C24750yX.areEqual(this.A06, fBMask.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A07, AbstractC36440HSv.A05(C2N6.A02(C2N6.A04(this.A05, AbstractC36440HSv.A05(C2N6.A04(this.A04, AbstractC36440HSv.A05(AbstractC50865Og0.A01(this.A00), this.A01)), this.A02)), this.A08), this.A03)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        AbstractC50866Og1.A13(parcel, this.A04);
        parcel.writeFloat(this.A02);
        AbstractC50866Og1.A13(parcel, this.A05);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeFloat(this.A03);
        parcel.writeString(this.A07);
        Float f = this.A06;
        if (f == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f.floatValue());
        }
    }
}
