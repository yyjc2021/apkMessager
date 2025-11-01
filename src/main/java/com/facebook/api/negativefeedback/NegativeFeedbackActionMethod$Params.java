package com.facebook.api.negativefeedback;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.L85;

/* loaded from: classes9.dex */
public final class NegativeFeedbackActionMethod$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(2);
    public String A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
