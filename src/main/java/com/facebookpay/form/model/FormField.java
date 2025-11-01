package com.facebookpay.form.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.C24750yX;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class FormField implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(18);

    @SerializedName("valueType")
    public Integer A00;

    @SerializedName("errorMessage")
    public String A01;

    @SerializedName("fieldId")
    public String A02;

    @SerializedName("label")
    public String A03;

    @SerializedName("placeHolder")
    public String A04;

    @SerializedName("validationRules")
    public List A05;

    @SerializedName("isOptional")
    public boolean A06;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A06 ? 1 : 0);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A05);
        while (itA12.hasNext()) {
            parcel.writeParcelable((Parcelable) itA12.next(), i);
        }
        switch (this.A00.intValue()) {
            case 1:
                str = "ALPHA_NUMERIC_UPPERCASE";
                break;
            case 2:
                str = "NUMERICAL";
                break;
            case 3:
                str = "STRING";
                break;
            case 4:
                str = "STRING_UPPERCASE";
                break;
            case 5:
                str = "PHONE";
                break;
            case 6:
                str = PaymentDetailChangeTypes$Companion.EMAIL;
                break;
            default:
                str = "ALPHA_NUMERIC";
                break;
        }
        parcel.writeString(str);
    }
}
