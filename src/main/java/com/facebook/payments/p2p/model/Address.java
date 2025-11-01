package com.facebook.payments.p2p.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = AddressDeserializer.class)
/* loaded from: classes9.dex */
public class Address implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(42);

    @JsonProperty("postal_code")
    public String mPostalCode = null;

    public Address() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.mPostalCode.equals(((Address) obj).mPostalCode);
    }

    public int hashCode() {
        return AbstractC44811L6q.A01(this.mPostalCode);
    }

    public String toString() {
        return AbstractC44813L6s.A0e(MoreObjects.toStringHelper(this), this.mPostalCode, "postal_code");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mPostalCode);
    }
}
