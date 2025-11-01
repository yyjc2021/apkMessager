package com.facebook.camerarollprocessor.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FaceBox implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(2);
    public float A00;
    public float A01;
    public float A02;
    public float A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:29:0x0066 A[Catch: Exception -> 0x007b, TRY_LEAVE, TryCatch #0 {Exception -> 0x007b, blocks: (B:3:0x0004, B:5:0x000c, B:23:0x0050, B:25:0x0059, B:29:0x0066, B:14:0x0027, B:16:0x0030, B:17:0x0035, B:19:0x003e, B:20:0x0043, B:22:0x004b, B:26:0x005d), top: B:35:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            float fA1e4 = 0.0f;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1221029593) {
                            if (iHashCode != 113126854) {
                                if (iHashCode != 120) {
                                    if (iHashCode == 121 && strA0q.equals("y")) {
                                        fA1e4 = abstractC78133k5.A1e();
                                    } else {
                                        abstractC78133k5.A2B();
                                    }
                                } else if (strA0q.equals("x")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                }
                            } else if (strA0q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                fA1e2 = abstractC78133k5.A1e();
                            }
                        } else if (strA0q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                            fA1e = abstractC78133k5.A1e();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FaceBox.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            FaceBox faceBox = new FaceBox();
            faceBox.A00 = fA1e;
            faceBox.A01 = fA1e2;
            faceBox.A02 = fA1e3;
            faceBox.A03 = fA1e4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return faceBox;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FaceBox faceBox = (FaceBox) obj;
            c4mk.A0m();
            float f = faceBox.A00;
            c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
            c4mk.A0p(f);
            float f2 = faceBox.A01;
            c4mk.A16(Property.ICON_TEXT_FIT_WIDTH);
            c4mk.A0p(f2);
            float f3 = faceBox.A02;
            c4mk.A16("x");
            c4mk.A0p(f3);
            AbstractC44814L6t.A1M(c4mk, "y", faceBox.A03);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FaceBox) {
                FaceBox faceBox = (FaceBox) obj;
                if (this.A00 != faceBox.A00 || this.A01 != faceBox.A01 || this.A02 != faceBox.A02 || this.A03 != faceBox.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC50865Og0.A01(this.A00), this.A01), this.A02), this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
    }
}
