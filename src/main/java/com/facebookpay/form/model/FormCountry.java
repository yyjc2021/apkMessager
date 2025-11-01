package com.facebookpay.form.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.C24750yX;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class FormCountry implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(17);

    @SerializedName("country")
    public Country A00;

    @SerializedName("formFields")
    public List A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A01);
        while (itA12.hasNext()) {
            ((FormField) itA12.next()).writeToParcel(parcel, i);
        }
    }
}
