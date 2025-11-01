package com.facebook.securedaction.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import p000X.C44839L7x;

/* loaded from: classes9.dex */
public final class SecuredActionAssetUriFetchMethod$Result implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(62);
    public Map A00 = null;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.A00);
    }
}
