package com.facebook.privacy.audience.uafprivacyoption;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes8.dex */
public final class UAFPrivacyRowInputTargetingFields extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(19);

    @JsonProperty("targetedPublishingFields")
    public String targetedPublishingFields = null;

    @JsonProperty("targetedPublishingId")
    public String targetedPublishingId = null;

    public UAFPrivacyRowInputTargetingFields() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UAFPrivacyRowInputTargetingFields) {
                UAFPrivacyRowInputTargetingFields uAFPrivacyRowInputTargetingFields = (UAFPrivacyRowInputTargetingFields) obj;
                if (!C24750yX.areEqual(this.targetedPublishingFields, uAFPrivacyRowInputTargetingFields.targetedPublishingFields) || !C24750yX.areEqual(this.targetedPublishingId, uAFPrivacyRowInputTargetingFields.targetedPublishingId)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A05(this.targetedPublishingFields) * 31) + AbstractC93734aB.A04(this.targetedPublishingId);
    }

    public String toString() {
        return AbstractC36439HSu.A0s("UAFPrivacyRowInputTargetingFields(targetedPublishingFields=", this.targetedPublishingFields, ", targetedPublishingId=", this.targetedPublishingId);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.targetedPublishingFields);
        parcel.writeString(this.targetedPublishingId);
    }
}
