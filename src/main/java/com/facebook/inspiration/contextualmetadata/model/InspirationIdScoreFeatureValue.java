package com.facebook.inspiration.contextualmetadata.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationIdScoreFeatureValue implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(42);
    public double A00;
    public int A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0051 A[Catch: Exception -> 0x005b, TRY_LEAVE, TryCatch #0 {Exception -> 0x005b, blocks: (B:37:0x0005, B:39:0x000d, B:52:0x003c, B:54:0x0044, B:58:0x0051, B:46:0x0024, B:48:0x002c, B:49:0x0031, B:51:0x0037, B:55:0x0048), top: B:64:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            double dA12 = 0.0d;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 3355) {
                            if (iHashCode != 3373707) {
                                if (iHashCode == 109264530 && strA0q.equals("score")) {
                                    dA12 = abstractC78133k5.A12();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("name")) {
                                strA0z = ECH.A0z(abstractC78133k5, "name");
                            }
                        } else if (AbstractC44810L6p.A1V(strA0q)) {
                            iA1y = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationIdScoreFeatureValue.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationIdScoreFeatureValue(iA1y, strA0z, dA12);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationIdScoreFeatureValue inspirationIdScoreFeatureValue = (InspirationIdScoreFeatureValue) obj;
            c4mk.A0m();
            int i = inspirationIdScoreFeatureValue.A01;
            c4mk.A16("id");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "name", inspirationIdScoreFeatureValue.A02);
            double d = inspirationIdScoreFeatureValue.A00;
            c4mk.A16("score");
            c4mk.A0o(d);
            c4mk.A0j();
        }
    }

    public InspirationIdScoreFeatureValue(int i, String str, double d) {
        this.A01 = i;
        C2N6.A07(str, "name");
        this.A02 = str;
        this.A00 = d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationIdScoreFeatureValue) {
                InspirationIdScoreFeatureValue inspirationIdScoreFeatureValue = (InspirationIdScoreFeatureValue) obj;
                if (this.A01 != inspirationIdScoreFeatureValue.A01 || !C24750yX.areEqual(this.A02, inspirationIdScoreFeatureValue.A02) || this.A00 != inspirationIdScoreFeatureValue.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A00(this.A00, C2N6.A04(this.A02, this.A01 + 31));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01);
        parcel.writeString(this.A02);
        parcel.writeDouble(this.A00);
    }
}
