package com.facebook.messaging.montage.model.montagemetadata;

import android.os.Parcel;
import android.os.Parcelable;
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
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.EIV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class MontageXRaySmartFeature implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(12);
    public double A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[Catch: Exception -> 0x0055, TRY_LEAVE, TryCatch #0 {Exception -> 0x0055, blocks: (B:3:0x0004, B:5:0x000c, B:13:0x002c, B:15:0x0034, B:19:0x0041, B:10:0x001f, B:12:0x0027, B:16:0x0038), top: B:25:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            double dA12 = 0.0d;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 3373707) {
                            if (iA03 == 111972721 && strA1q.equals("value")) {
                                dA12 = abstractC78133k5.A12();
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("name")) {
                            strA0z = ECH.A0z(abstractC78133k5, "name");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageXRaySmartFeature.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MontageXRaySmartFeature montageXRaySmartFeature = new MontageXRaySmartFeature();
            ECF.A1X(strA0z);
            montageXRaySmartFeature.A01 = strA0z;
            montageXRaySmartFeature.A00 = dA12;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return montageXRaySmartFeature;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageXRaySmartFeature montageXRaySmartFeature = (MontageXRaySmartFeature) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "name", montageXRaySmartFeature.A01);
            double d = montageXRaySmartFeature.A00;
            c4mk.A16("value");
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
            if (obj instanceof MontageXRaySmartFeature) {
                MontageXRaySmartFeature montageXRaySmartFeature = (MontageXRaySmartFeature) obj;
                if (!C24750yX.areEqual(this.A01, montageXRaySmartFeature.A01) || this.A00 != montageXRaySmartFeature.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A00(this.A00, C2N6.A03(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeDouble(this.A00);
    }
}
