package com.facebook.ipc.locationcomponents.locationpicker.model;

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
import p000X.C54143QqF;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class LocationPickerResultLocation implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(84);
    public int A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:29:0x006f A[Catch: Exception -> 0x0091, TRY_LEAVE, TryCatch #0 {Exception -> 0x0091, blocks: (B:3:0x0005, B:5:0x000d, B:23:0x0055, B:25:0x005d, B:29:0x006f, B:14:0x0029, B:16:0x0031, B:17:0x003b, B:19:0x0043, B:20:0x0048, B:22:0x0050, B:26:0x0066), top: B:35:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = "";
            String strA0z = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 3355) {
                            if (iHashCode != 100346066) {
                                if (iHashCode != 1515823801) {
                                    if (iHashCode == 1888239661 && strA0q.equals("location_place_topic_id")) {
                                        strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                        C2N6.A07(strA042, "locationPlaceTopicId");
                                    } else {
                                        abstractC78133k5.A2B();
                                    }
                                } else if (strA0q.equals("contextual_name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "contextualName");
                                }
                            } else if (strA0q.equals("index")) {
                                iA1y = abstractC78133k5.A1y();
                            }
                        } else if (strA0q.equals("id")) {
                            strA0z = ECH.A0z(abstractC78133k5, "id");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, LocationPickerResultLocation.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            LocationPickerResultLocation locationPickerResultLocation = new LocationPickerResultLocation();
            C2N6.A07(strA04, "contextualName");
            locationPickerResultLocation.A01 = strA04;
            ECF.A1W(strA0z);
            locationPickerResultLocation.A02 = strA0z;
            locationPickerResultLocation.A00 = iA1y;
            C2N6.A07(strA042, "locationPlaceTopicId");
            locationPickerResultLocation.A03 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return locationPickerResultLocation;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            LocationPickerResultLocation locationPickerResultLocation = (LocationPickerResultLocation) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "contextual_name", locationPickerResultLocation.A01);
            AbstractC39481nm.A0E(c4mk, "id", locationPickerResultLocation.A02);
            int i = locationPickerResultLocation.A00;
            c4mk.A16("index");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "location_place_topic_id", locationPickerResultLocation.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LocationPickerResultLocation) {
                LocationPickerResultLocation locationPickerResultLocation = (LocationPickerResultLocation) obj;
                if (!C24750yX.areEqual(this.A01, locationPickerResultLocation.A01) || !C24750yX.areEqual(this.A02, locationPickerResultLocation.A02) || this.A00 != locationPickerResultLocation.A00 || !C24750yX.areEqual(this.A03, locationPickerResultLocation.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, (C2N6.A04(this.A02, C2N6.A03(this.A01)) * 31) + this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A03);
    }
}
