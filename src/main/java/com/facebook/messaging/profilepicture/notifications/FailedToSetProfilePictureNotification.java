package com.facebook.messaging.profilepicture.notifications;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class FailedToSetProfilePictureNotification extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = EGL.A00(25);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
