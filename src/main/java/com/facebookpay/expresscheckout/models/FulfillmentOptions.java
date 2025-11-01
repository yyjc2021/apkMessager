package com.facebookpay.expresscheckout.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC44815L6u;
import p000X.C24750yX;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class FulfillmentOptions implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(7);

    @SerializedName("defaultSelection")
    public String A00;

    @SerializedName("fulfillmentOptionList")
    public ArrayList A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        Iterator itA0q = AbstractC44815L6u.A0q(parcel, this.A01);
        while (itA0q.hasNext()) {
            parcel.writeParcelable((Parcelable) itA0q.next(), i);
        }
    }
}
