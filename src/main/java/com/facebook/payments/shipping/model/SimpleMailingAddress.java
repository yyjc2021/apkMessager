package com.facebook.payments.shipping.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.AbstractC47326MgE;
import p000X.C44888LAh;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = SimpleMailingAddressDeserializer.class)
/* loaded from: classes9.dex */
public class SimpleMailingAddress implements MailingAddress {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(45);

    @JsonProperty("id")
    public String mId = null;

    @JsonProperty("addressee")
    public String mAddressee = null;

    @JsonProperty("street")
    public String mStreet = null;

    @JsonProperty("building")
    public String mBuilding = null;

    @JsonProperty(ServerW3CShippingAddressConstants.CITY)
    public String mCity = null;

    @JsonProperty("postal_code")
    public String mPostalCode = null;
    public Country A00 = null;

    @JsonProperty("label")
    public String mLabel = null;

    @JsonProperty("city_name")
    public String mCityName = null;

    @JsonProperty("region_name")
    public String mRegionName = null;

    @JsonProperty("is_default")
    public boolean mIsDefault = false;
    public String A01 = null;

    @JsonIgnore
    public SimpleMailingAddress() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                MailingAddress mailingAddress = (MailingAddress) obj;
                SimpleMailingAddress simpleMailingAddress = (SimpleMailingAddress) mailingAddress;
                if (!this.mId.equals(simpleMailingAddress.mId) || !LocaleMember.A02(this, this.mAddressee, this.mStreet, AbstractC47326MgE.A00(this)).equals(LocaleMember.A02(simpleMailingAddress, simpleMailingAddress.mAddressee, simpleMailingAddress.mStreet, AbstractC47326MgE.A00(mailingAddress)))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mId);
        parcel.writeString(this.mAddressee);
        parcel.writeString(this.mStreet);
        parcel.writeString(this.mBuilding);
        parcel.writeString(this.mCity);
        parcel.writeString(this.mPostalCode);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.mLabel);
        parcel.writeString(this.mCityName);
        parcel.writeString(this.mRegionName);
        parcel.writeInt(this.mIsDefault ? 1 : 0);
        parcel.writeString(this.A01);
    }
}
