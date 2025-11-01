package com.facebook.privacy.audience.uafprivacyoption;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes9.dex */
public final class UAFPrivacyAudienceMember extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(15);

    @JsonProperty("typeName")
    public String typeName = null;

    /* renamed from: id */
    @JsonProperty("id")
    public String f3809id = null;

    @JsonProperty("name")
    public String name = null;

    public UAFPrivacyAudienceMember() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UAFPrivacyAudienceMember) {
                UAFPrivacyAudienceMember uAFPrivacyAudienceMember = (UAFPrivacyAudienceMember) obj;
                if (!C24750yX.areEqual(this.typeName, uAFPrivacyAudienceMember.typeName) || !C24750yX.areEqual(this.f3809id, uAFPrivacyAudienceMember.f3809id) || !C24750yX.areEqual(this.name, uAFPrivacyAudienceMember.name)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C18P.A05(this.typeName) * 31) + C18P.A05(this.f3809id)) * 31) + AbstractC93734aB.A04(this.name);
    }

    public String toString() {
        return AbstractC10760Rg.A14("UAFPrivacyAudienceMember(typeName=", this.typeName, ", id=", this.f3809id, ", name=", this.name, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.typeName);
        parcel.writeString(this.f3809id);
        parcel.writeString(this.name);
    }
}
