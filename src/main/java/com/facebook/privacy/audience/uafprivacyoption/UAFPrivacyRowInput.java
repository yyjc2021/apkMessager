package com.facebook.privacy.audience.uafprivacyoption;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.collect.ImmutableList;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44839L7x;
import p000X.MG7;
import p000X.MGT;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes9.dex */
public final class UAFPrivacyRowInput extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(18);

    @JsonProperty("allow")
    public final ImmutableList<String> allow;

    @JsonProperty("baseState")
    public final MGT baseState;

    @JsonProperty("deny")
    public final ImmutableList<String> deny;

    @JsonProperty("privacyTargeting")
    public final UAFPrivacyRowInputTargetingFields privacyTargeting;

    @JsonProperty("tagExpansionState")
    public final MG7 tagExpansionState;

    public UAFPrivacyRowInput(MGT mgt, UAFPrivacyRowInputTargetingFields uAFPrivacyRowInputTargetingFields, MG7 mg7, ImmutableList immutableList, ImmutableList immutableList2) {
        C18P.A1K(mg7, mgt);
        this.privacyTargeting = uAFPrivacyRowInputTargetingFields;
        this.allow = immutableList;
        this.deny = immutableList2;
        this.tagExpansionState = mg7;
        this.baseState = mgt;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UAFPrivacyRowInput) {
                UAFPrivacyRowInput uAFPrivacyRowInput = (UAFPrivacyRowInput) obj;
                if (!C24750yX.areEqual(this.privacyTargeting, uAFPrivacyRowInput.privacyTargeting) || !C24750yX.areEqual(this.allow, uAFPrivacyRowInput.allow) || !C24750yX.areEqual(this.deny, uAFPrivacyRowInput.deny) || this.tagExpansionState != uAFPrivacyRowInput.tagExpansionState || this.baseState != uAFPrivacyRowInput.baseState) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.baseState, AnonymousClass002.A03(this.tagExpansionState, AnonymousClass002.A03(this.deny, AnonymousClass002.A03(this.allow, AnonymousClass001.A00(this.privacyTargeting) * 31))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UAFPrivacyRowInput(privacyTargeting=");
        sbA0k.append(this.privacyTargeting);
        sbA0k.append(", allow=");
        sbA0k.append(this.allow);
        sbA0k.append(", deny=");
        sbA0k.append(this.deny);
        sbA0k.append(", tagExpansionState=");
        sbA0k.append(this.tagExpansionState);
        sbA0k.append(", baseState=");
        return AnonymousClass001.A0a(this.baseState, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        UAFPrivacyRowInputTargetingFields uAFPrivacyRowInputTargetingFields = this.privacyTargeting;
        if (uAFPrivacyRowInputTargetingFields == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            uAFPrivacyRowInputTargetingFields.writeToParcel(parcel, i);
        }
        ImmutableList<String> immutableList = this.allow;
        C24750yX.A0G(immutableList, 0);
        parcel.writeStringList(immutableList);
        ImmutableList<String> immutableList2 = this.deny;
        C24750yX.A0G(immutableList2, 0);
        parcel.writeStringList(immutableList2);
        C18N.A1D(parcel, this.tagExpansionState);
        C18N.A1D(parcel, this.baseState);
    }

    public UAFPrivacyRowInput() {
        ImmutableList<String> immutableListM410of = ImmutableList.m410of();
        ImmutableList<String> immutableListM410of2 = ImmutableList.m410of();
        MG7 mg7 = MG7.A03;
        MGT mgt = MGT.A06;
        C18P.A1K(mg7, mgt);
        this.privacyTargeting = null;
        this.allow = immutableListM410of;
        this.deny = immutableListM410of2;
        this.tagExpansionState = mg7;
        this.baseState = mgt;
    }
}
