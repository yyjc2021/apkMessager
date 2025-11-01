package com.facebook.camerarollprocessor.model;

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
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class Location implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(4);
    public double A00;
    public double A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:42:0x001a A[Catch: Exception -> 0x007a, TryCatch #0 {Exception -> 0x007a, blocks: (B:38:0x0007, B:40:0x000f, B:41:0x0017, B:42:0x001a, B:46:0x0026, B:48:0x002e, B:49:0x0033, B:51:0x003b, B:52:0x0040, B:54:0x0048, B:55:0x004d, B:57:0x0055, B:58:0x005a, B:60:0x0062, B:43:0x001d), top: B:66:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            double dA12 = 0.0d;
            String strA042 = null;
            double dA122 = 0.0d;
            String strA043 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1439978388:
                                if (!strA0q.equals(com.facebook.location.platform.api.Location.LATITUDE)) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    dA12 = abstractC78133k5.A12();
                                    break;
                                }
                            case -732008740:
                                if (strA0q.equals("sub_admin_area")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 137365935:
                                if (strA0q.equals("longitude")) {
                                    dA122 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 1481386388:
                                if (strA0q.equals("country_name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1900805475:
                                if (strA0q.equals("locality")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, Location.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            Location location = new Location();
            location.A02 = strA04;
            location.A00 = dA12;
            location.A03 = strA042;
            location.A01 = dA122;
            location.A04 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return location;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            Location location = (Location) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "country_name", location.A02);
            double d = location.A00;
            c4mk.A16(com.facebook.location.platform.api.Location.LATITUDE);
            c4mk.A0o(d);
            AbstractC39481nm.A0E(c4mk, "locality", location.A03);
            double d2 = location.A01;
            c4mk.A16("longitude");
            c4mk.A0o(d2);
            AbstractC39481nm.A0E(c4mk, "sub_admin_area", location.A04);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Location) {
                Location location = (Location) obj;
                if (!C24750yX.areEqual(this.A02, location.A02) || this.A00 != location.A00 || !C24750yX.areEqual(this.A03, location.A03) || this.A01 != location.A01 || !C24750yX.areEqual(this.A04, location.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A00(this.A01, C2N6.A04(this.A03, C2N6.A00(this.A00, C2N6.A03(this.A02)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        parcel.writeDouble(this.A00);
        C18P.A10(parcel, this.A03);
        parcel.writeDouble(this.A01);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
