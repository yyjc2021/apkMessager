package com.facebook.messaging.memories.notifications;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class MessengerMemoriesNotification extends MessagingNotification implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(17);
    public PushProperty A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A04 ? 1 : 0);
    }
}
