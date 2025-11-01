package com.facebook.auth.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.L85;

/* loaded from: classes9.dex */
public class InstagramUserInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(39);
    public final UserTypeResult A00;

    public InstagramUserInfo(Parcel parcel) {
        this.A00 = (UserTypeResult) C18O.A07(parcel, UserTypeResult.class);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
    }
}
