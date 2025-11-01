package com.facebook.payments.auth.pin.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.Absent;
import com.google.common.base.Present;
import p000X.AbstractC44811L6q;
import p000X.AbstractC93744aC;
import p000X.L8J;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PaymentPinDeserializer.class)
/* loaded from: classes9.dex */
public class PaymentPin implements Parcelable {
    public static final PaymentPin A00 = new PaymentPin();
    public static final Parcelable.Creator CREATOR = L8J.A00(49);

    @JsonProperty("id")
    public Long mPinId = null;

    @JsonProperty("fbpay_pin_status")
    public String mFBPayPinStatus = null;

    public PaymentPin() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PaymentPin paymentPin = (PaymentPin) obj;
                if (AbstractC44811L6q.A1X(this) == AbstractC44811L6q.A1X(paymentPin)) {
                    if (!AbstractC44811L6q.A1X(this) && !AbstractC44811L6q.A1X(paymentPin)) {
                        String str = paymentPin.mFBPayPinStatus;
                        String str2 = this.mFBPayPinStatus;
                        if (str2 != null ? !str2.equals(str) : str != null) {
                        }
                    }
                    Long l = this.mPinId;
                    Object obj2 = (l != null ? new Present(l) : Absent.INSTANCE).get();
                    Long l2 = paymentPin.mPinId;
                    if (obj2.equals((l2 != null ? new Present(l2) : Absent.INSTANCE).get())) {
                        String str3 = paymentPin.mFBPayPinStatus;
                        String str4 = this.mFBPayPinStatus;
                        if (str4 == null) {
                            if (str3 != null) {
                            }
                        } else if (str4.equals(str3)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.mPinId, this.mFBPayPinStatus);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(String.valueOf(this.mPinId));
        parcel.writeString(this.mFBPayPinStatus);
    }
}
