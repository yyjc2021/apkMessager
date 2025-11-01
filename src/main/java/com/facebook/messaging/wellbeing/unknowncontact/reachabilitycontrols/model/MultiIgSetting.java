package com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.L8J;

/* loaded from: classes7.dex */
public final class MultiIgSetting implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L8J(3);
    public DeliverySetting A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MultiIgSetting) {
                MultiIgSetting multiIgSetting = (MultiIgSetting) obj;
                if (!C24750yX.areEqual(this.A00, multiIgSetting.A00) || !C24750yX.areEqual(this.A01, multiIgSetting.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A01);
    }
}
