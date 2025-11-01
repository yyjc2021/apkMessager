package com.facebook.pages.bizapp.config.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.location.platform.api.Location;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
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
import p000X.L8J;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class BusinessProfileAddress implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(36);
    public Double A00;
    public Double A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005a A[Catch: Exception -> 0x006d, TRY_LEAVE, TryCatch #0 {Exception -> 0x006d, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x0045, B:20:0x004d, B:24:0x005a, B:12:0x0023, B:14:0x002b, B:15:0x0034, B:17:0x003c, B:21:0x0051), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Double d = null;
            Double d2 = null;
            String strA04 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1439978388) {
                            if (iA03 != 137365935) {
                                if (iA03 == 952917132 && strA1q.equals("physical_address")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("longitude")) {
                                d2 = (Double) AbstractC39481nm.A03(abstractC78133k5, c4mv, Double.class);
                            }
                        } else if (strA1q.equals(Location.LATITUDE)) {
                            d = (Double) AbstractC39481nm.A03(abstractC78133k5, c4mv, Double.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, BusinessProfileAddress.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            BusinessProfileAddress businessProfileAddress = new BusinessProfileAddress();
            businessProfileAddress.A00 = d;
            businessProfileAddress.A01 = d2;
            businessProfileAddress.A02 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return businessProfileAddress;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            BusinessProfileAddress businessProfileAddress = (BusinessProfileAddress) obj;
            c4mk.A0m();
            AbstractC39481nm.A0A(c4mk, businessProfileAddress.A00, Location.LATITUDE);
            AbstractC39481nm.A0A(c4mk, businessProfileAddress.A01, "longitude");
            AbstractC39481nm.A0E(c4mk, "physical_address", businessProfileAddress.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BusinessProfileAddress) {
                BusinessProfileAddress businessProfileAddress = (BusinessProfileAddress) obj;
                if (!C24750yX.areEqual(this.A00, businessProfileAddress.A00) || !C24750yX.areEqual(this.A01, businessProfileAddress.A01) || !C24750yX.areEqual(this.A02, businessProfileAddress.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A10(parcel, this.A00);
        AbstractC44815L6u.A10(parcel, this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
