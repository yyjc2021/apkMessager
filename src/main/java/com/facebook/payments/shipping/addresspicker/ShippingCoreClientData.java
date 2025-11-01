package com.facebook.payments.shipping.addresspicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.picker.model.CoreClientData;
import com.facebook.payments.shipping.model.AddressFormConfig;
import com.google.common.collect.ImmutableList;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class ShippingCoreClientData implements CoreClientData {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(36);
    public AddressFormConfig A00;
    public ImmutableList A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.A01);
        parcel.writeParcelable(this.A00, i);
    }
}
