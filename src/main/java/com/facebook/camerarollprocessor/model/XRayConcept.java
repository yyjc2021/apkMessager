package com.facebook.camerarollprocessor.model;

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
import p000X.AbstractC44814L6t;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class XRayConcept implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(6);
    public float A00;
    public int A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0058 A[Catch: Exception -> 0x0062, TRY_LEAVE, TryCatch #0 {Exception -> 0x0062, blocks: (B:37:0x0004, B:39:0x000c, B:52:0x0043, B:54:0x004b, B:58:0x0058, B:46:0x0024, B:48:0x002c, B:49:0x0036, B:51:0x003e, B:55:0x004f), top: B:64:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            float fA1e = 0.0f;
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1936261550) {
                            if (iA03 != -1026360830) {
                                if (iA03 == 1646948509 && strA1q.equals("confidence_score")) {
                                    fA1e = abstractC78133k5.A1e();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("concept_name")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA04, "conceptName");
                            }
                        } else if (strA1q.equals("concept_id")) {
                            iA1y = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, XRayConcept.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new XRayConcept(strA04, iA1y, fA1e);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            XRayConcept xRayConcept = (XRayConcept) obj;
            c4mk.A0m();
            int i = xRayConcept.A01;
            c4mk.A16("concept_id");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "concept_name", xRayConcept.A02);
            AbstractC44814L6t.A1M(c4mk, "confidence_score", xRayConcept.A00);
        }
    }

    public XRayConcept(String str, int i, float f) {
        this.A01 = i;
        C2N6.A07(str, "conceptName");
        this.A02 = str;
        this.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof XRayConcept) {
                XRayConcept xRayConcept = (XRayConcept) obj;
                if (this.A01 != xRayConcept.A01 || !C24750yX.areEqual(this.A02, xRayConcept.A02) || this.A00 != xRayConcept.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(C2N6.A04(this.A02, this.A01 + 31), this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01);
        parcel.writeString(this.A02);
        parcel.writeFloat(this.A00);
    }
}
