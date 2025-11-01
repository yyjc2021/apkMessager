package com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.common.data;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class XMAInformTreatmentParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(95);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof XMAInformTreatmentParams) {
                XMAInformTreatmentParams xMAInformTreatmentParams = (XMAInformTreatmentParams) obj;
                if (!C24750yX.areEqual(this.A01, xMAInformTreatmentParams.A01) || !C24750yX.areEqual(this.A00, xMAInformTreatmentParams.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        return AbstractC10760Rg.A0y("XMAInformTreatmentParams(treatmentType=", this.A01, ", contentName=", this.A00, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
