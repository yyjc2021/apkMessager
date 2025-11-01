package com.facebook.privacy.audience.uafprivacyoption;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.AbstractC93764aE;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes11.dex */
public final class UAFPrivacyImage extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(16);

    @JsonProperty("name")
    public String name = null;

    public UAFPrivacyImage() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof UAFPrivacyImage) && C24750yX.areEqual(this.name, ((UAFPrivacyImage) obj).name));
    }

    public int hashCode() {
        String str = this.name;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("UAFPrivacyImage(name=", this.name);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.name);
    }
}
