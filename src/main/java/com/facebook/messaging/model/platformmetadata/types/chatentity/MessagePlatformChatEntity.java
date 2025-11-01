package com.facebook.messaging.model.platformmetadata.types.chatentity;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes5.dex */
public final class MessagePlatformChatEntity implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EDQ(31);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
