package com.facebook.video.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PeL;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FBLayoutTransform implements Parcelable {
    public static volatile PeL A0A;
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(79);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public int A06;
    public PeL A07;
    public Set A08;
    public boolean A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0021 A[Catch: Exception -> 0x00b7, TryCatch #0 {Exception -> 0x00b7, blocks: (B:50:0x000e, B:52:0x0016, B:53:0x001e, B:54:0x0021, B:58:0x002e, B:60:0x0036, B:61:0x003b, B:63:0x0044, B:64:0x0049, B:66:0x0051, B:67:0x0056, B:69:0x005e, B:70:0x0063, B:72:0x006b, B:73:0x0070, B:75:0x0079, B:76:0x007e, B:78:0x0087, B:79:0x008c, B:81:0x0094, B:82:0x0099, B:84:0x00a1, B:55:0x0024), top: B:90:0x000e }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            PeL peL = null;
            boolean zA1S = false;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            float fA1e4 = 0.0f;
            int iA1y = 0;
            int iA1y2 = 0;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            float fA1e5 = 1.0f;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1817104942:
                                if (!strA0q.equals("left_percentage")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                            case -497438517:
                                if (strA0q.equals("underlay_gradient_bottom_color")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -409633101:
                                if (strA0q.equals("crop_aspect_ratio")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 99192021:
                                if (strA0q.equals("hflip")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 109250890:
                                if (strA0q.equals("scale")) {
                                    fA1e5 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 720621508:
                                if (strA0q.equals("top_percentage")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 812409085:
                                if (strA0q.equals("underlay_gradient_top_color")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 964805478:
                                if (strA0q.equals("rotation_degrees")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1293985673:
                                if (strA0q.equals("crop_type")) {
                                    peL = (PeL) AbstractC39481nm.A03(abstractC78133k5, c4mv, PeL.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(peL, "cropType", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FBLayoutTransform.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new FBLayoutTransform(peL, hashSetA0x, fA1e, fA1e2, fA1e3, fA1e5, fA1e4, iA1y, iA1y2, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FBLayoutTransform fBLayoutTransform = (FBLayoutTransform) obj;
            c4mk.A0m();
            float f = fBLayoutTransform.A00;
            c4mk.A16("crop_aspect_ratio");
            c4mk.A0p(f);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBLayoutTransform.A00(), "crop_type");
            boolean z = fBLayoutTransform.A09;
            c4mk.A16("hflip");
            c4mk.A1D(z);
            float f2 = fBLayoutTransform.A01;
            c4mk.A16("left_percentage");
            c4mk.A0p(f2);
            float f3 = fBLayoutTransform.A02;
            c4mk.A16("rotation_degrees");
            c4mk.A0p(f3);
            float f4 = fBLayoutTransform.A03;
            c4mk.A16("scale");
            c4mk.A0p(f4);
            float f5 = fBLayoutTransform.A04;
            c4mk.A16("top_percentage");
            c4mk.A0p(f5);
            int i = fBLayoutTransform.A05;
            c4mk.A16("underlay_gradient_bottom_color");
            c4mk.A0q(i);
            ECK.A1W(c4mk, "underlay_gradient_top_color", fBLayoutTransform.A06);
        }
    }

    public FBLayoutTransform(PeL peL, Set set, float f, float f2, float f3, float f4, float f5, int i, int i2, boolean z) {
        this.A00 = f;
        this.A07 = peL;
        this.A09 = z;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = f4;
        this.A04 = f5;
        this.A05 = i;
        this.A06 = i2;
        this.A08 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PeL A00() {
        if (this.A08.contains("cropType")) {
            return this.A07;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = PeL.A03;
                }
            }
        }
        return A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FBLayoutTransform) {
                FBLayoutTransform fBLayoutTransform = (FBLayoutTransform) obj;
                if (this.A00 != fBLayoutTransform.A00 || A00() != fBLayoutTransform.A00() || this.A09 != fBLayoutTransform.A09 || this.A01 != fBLayoutTransform.A01 || this.A02 != fBLayoutTransform.A02 || this.A03 != fBLayoutTransform.A03 || this.A04 != fBLayoutTransform.A04 || this.A05 != fBLayoutTransform.A05 || this.A06 != fBLayoutTransform.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(C2N6.A02((AbstractC50865Og0.A01(this.A00) * 31) + AbstractC165647oU.A08(A00()), this.A09), this.A01), this.A02), this.A03), this.A04) * 31) + this.A05) * 31) + this.A06;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeInt(ECK.A02(parcel, this.A07));
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A04);
        parcel.writeInt(this.A05);
        parcel.writeInt(this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A08);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
