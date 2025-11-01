package com.facebook.payments.paymentmethods.picker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.facebook.payments.picker.model.PickerScreenFetcherParams;
import org.json.JSONObject;
import p000X.AbstractC93754aD;
import p000X.C44888LAh;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PaymentMethodsPickerScreenFetcherParams implements PickerScreenFetcherParams {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(27);
    public Country A00;
    public String A01;
    public JSONObject A02;
    public boolean A03 = true;

    public PaymentMethodsPickerScreenFetcherParams(Country country, String str, JSONObject jSONObject) {
        this.A02 = jSONObject;
        this.A01 = str;
        this.A00 = country;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeString(AbstractC93754aD.A0s(this.A02));
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
    }
}
