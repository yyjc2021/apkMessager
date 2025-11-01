package com.facebook.interstitial.logging;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC57474So7;
import p000X.C24750yX;
import p000X.C58577TWh;

/* loaded from: classes9.dex */
public final class LogInterstitialParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C58577TWh(5);
    public ImmutableMap A00;
    public Integer A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(AbstractC57474So7.A00(this.A01));
        parcel.writeMap(this.A00);
    }
}
