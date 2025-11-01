package com.facebook.camerarollprocessor.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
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
import p000X.L85;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class ContextualFeatureConcept implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(98);
    public double A00;
    public int A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0059 A[Catch: Exception -> 0x0071, TRY_LEAVE, TryCatch #0 {Exception -> 0x0071, blocks: (B:37:0x0005, B:39:0x000d, B:52:0x0044, B:54:0x004c, B:58:0x0059, B:46:0x0025, B:48:0x002d, B:49:0x0037, B:51:0x003f, B:55:0x0050), top: B:64:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            double dA12 = 0.0d;
            String strA04 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1936261550) {
                            if (iA03 != -1026360830) {
                                if (iA03 == 1646948509 && strA1q.equals("confidence_score")) {
                                    dA12 = abstractC78133k5.A12();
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
                    AbstractC53796QbS.A01(abstractC78133k5, ContextualFeatureConcept.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ContextualFeatureConcept contextualFeatureConcept = new ContextualFeatureConcept();
            contextualFeatureConcept.A01 = iA1y;
            C2N6.A07(strA04, "conceptName");
            contextualFeatureConcept.A02 = strA04;
            contextualFeatureConcept.A00 = dA12;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return contextualFeatureConcept;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ContextualFeatureConcept contextualFeatureConcept = (ContextualFeatureConcept) obj;
            c4mk.A0m();
            int i = contextualFeatureConcept.A01;
            c4mk.A16("concept_id");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "concept_name", contextualFeatureConcept.A02);
            double d = contextualFeatureConcept.A00;
            c4mk.A16("confidence_score");
            c4mk.A0o(d);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ContextualFeatureConcept) {
                ContextualFeatureConcept contextualFeatureConcept = (ContextualFeatureConcept) obj;
                if (this.A01 != contextualFeatureConcept.A01 || !C24750yX.areEqual(this.A02, contextualFeatureConcept.A02) || this.A00 != contextualFeatureConcept.A00) {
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
