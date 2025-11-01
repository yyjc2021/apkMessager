package com.facebook.camerarollprocessor.model;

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
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class EulerAngle implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(0);
    public float A00;
    public float A01;
    public float A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0016 A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:3:0x0003, B:5:0x000b, B:6:0x0013, B:7:0x0016, B:11:0x0022, B:13:0x002a, B:14:0x002f, B:16:0x0037, B:17:0x003c, B:19:0x0044, B:8:0x0019), top: B:25:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1398936286:
                                if (!strA0q.equals("euler_x")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                            case -1398936285:
                                if (strA0q.equals("euler_y")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1398936284:
                                if (strA0q.equals("euler_z")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, EulerAngle.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            EulerAngle eulerAngle = new EulerAngle();
            eulerAngle.A00 = fA1e;
            eulerAngle.A01 = fA1e2;
            eulerAngle.A02 = fA1e3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return eulerAngle;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            EulerAngle eulerAngle = (EulerAngle) obj;
            c4mk.A0m();
            float f = eulerAngle.A00;
            c4mk.A16("euler_x");
            c4mk.A0p(f);
            float f2 = eulerAngle.A01;
            c4mk.A16("euler_y");
            c4mk.A0p(f2);
            AbstractC44814L6t.A1M(c4mk, "euler_z", eulerAngle.A02);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EulerAngle) {
                EulerAngle eulerAngle = (EulerAngle) obj;
                if (this.A00 != eulerAngle.A00 || this.A01 != eulerAngle.A01 || this.A02 != eulerAngle.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC50865Og0.A01(this.A00), this.A01), this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
    }
}
