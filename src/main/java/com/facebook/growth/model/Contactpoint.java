package com.facebook.growth.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.Objects;
import java.util.Arrays;
import p000X.C18N;
import p000X.C51270Op4;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = ContactpointDeserializer.class)
/* loaded from: classes7.dex */
public class Contactpoint implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51270Op4(98);

    @JsonProperty("normalized_contactpoint")
    public String normalized = null;

    @JsonProperty("contactpoint_type")
    public ContactpointType type = ContactpointType.UNKNOWN;

    @JsonProperty("iso_country_code")
    public String isoCountryCode = null;

    public Contactpoint() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof Contactpoint)) {
                Contactpoint contactpoint = (Contactpoint) obj;
                if (!Objects.equal(this.type, contactpoint.type) || !Objects.equal(this.isoCountryCode, contactpoint.isoCountryCode) || !Objects.equal(this.normalized, contactpoint.normalized)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.type, this.normalized, this.isoCountryCode});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.normalized);
        C18N.A1D(parcel, this.type);
        parcel.writeString(this.isoCountryCode);
    }
}
