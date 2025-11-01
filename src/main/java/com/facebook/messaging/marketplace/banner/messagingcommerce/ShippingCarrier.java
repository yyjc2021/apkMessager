package com.facebook.messaging.marketplace.banner.messagingcommerce;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ELt;

/* loaded from: classes7.dex */
public final class ShippingCarrier implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(83);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ShippingCarrier) {
                ShippingCarrier shippingCarrier = (ShippingCarrier) obj;
                if (!C24750yX.areEqual(this.A00, shippingCarrier.A00) || !C24750yX.areEqual(this.A01, shippingCarrier.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        String str = this.A01;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
