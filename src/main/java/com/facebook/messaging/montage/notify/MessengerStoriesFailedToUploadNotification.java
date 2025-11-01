package com.facebook.messaging.montage.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class MessengerStoriesFailedToUploadNotification extends MessagingNotification implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(15);
    public String A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
    }
}
