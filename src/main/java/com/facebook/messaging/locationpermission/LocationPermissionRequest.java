package com.facebook.messaging.locationpermission;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECK;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class LocationPermissionRequest implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(79);
    public Integer A00;
    public String A01;
    public boolean A02;

    public LocationPermissionRequest(Integer num, String str, boolean z) {
        this.A02 = z;
        this.A01 = str;
        C2N6.A07(num, Property.SYMBOL_Z_ORDER_SOURCE);
        this.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LocationPermissionRequest) {
                LocationPermissionRequest locationPermissionRequest = (LocationPermissionRequest) obj;
                if (this.A02 != locationPermissionRequest.A02 || !C24750yX.areEqual(this.A01, locationPermissionRequest.A01) || this.A00 != locationPermissionRequest.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A01, C2N6.A05(this.A02));
        return (iA04 * 31) + AbstractC165647oU.A09(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LocationPermissionRequest{backgroundCollectionRequired=");
        sbA0k.append(this.A02);
        sbA0k.append(", entryPoint=");
        sbA0k.append(this.A01);
        sbA0k.append(", source=");
        Integer num = this.A00;
        return AbstractC165647oU.A0b(num != null ? 1 - num.intValue() != 0 ? "LOCATION_SHARING" : "LOCATION_PICKER" : StrictModeDI.empty, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02 ? 1 : 0);
        ECK.A1N(parcel, this.A01);
        parcel.writeInt(this.A00.intValue());
    }
}
