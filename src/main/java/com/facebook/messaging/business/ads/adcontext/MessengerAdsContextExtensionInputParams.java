package com.facebook.messaging.business.ads.adcontext;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.HVy;

/* loaded from: classes8.dex */
public final class MessengerAdsContextExtensionInputParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(54);
    public ThreadKey A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A01);
    }
}
