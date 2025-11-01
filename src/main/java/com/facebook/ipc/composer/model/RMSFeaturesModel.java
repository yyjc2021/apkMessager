package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.Ph8;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class RMSFeaturesModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54143QqF(40);
    public Ph8 A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0043 A[Catch: Exception -> 0x0054, TRY_LEAVE, TryCatch #0 {Exception -> 0x0054, blocks: (B:3:0x0002, B:5:0x000a, B:13:0x002a, B:15:0x0032, B:19:0x0043, B:10:0x001d, B:12:0x0025, B:16:0x003a), top: B:25:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Ph8 ph8 = null;
            String strA04 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1167794456) {
                            if (iA03 == 1209016884 && strA1q.equals("feature_name")) {
                                ph8 = (Ph8) AbstractC39481nm.A03(abstractC78133k5, c4mv, Ph8.class);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("feature_value")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, RMSFeaturesModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            RMSFeaturesModel rMSFeaturesModel = new RMSFeaturesModel();
            rMSFeaturesModel.A00 = ph8;
            rMSFeaturesModel.A01 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return rMSFeaturesModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            RMSFeaturesModel rMSFeaturesModel = (RMSFeaturesModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, rMSFeaturesModel.A00, "feature_name");
            AbstractC39481nm.A0E(c4mk, "feature_value", rMSFeaturesModel.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RMSFeaturesModel) {
                RMSFeaturesModel rMSFeaturesModel = (RMSFeaturesModel) obj;
                if (this.A00 != rMSFeaturesModel.A00 || !C24750yX.areEqual(this.A01, rMSFeaturesModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, AbstractC165647oU.A08(this.A00) + 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        String str = this.A01;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
