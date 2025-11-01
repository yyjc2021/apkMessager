package com.facebook.messaging.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.AbstractC38141kx;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class DirectMessageStorySeenNotification extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = EIV.A00(57);
    public AbstractC38141kx A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A01);
    }
}
