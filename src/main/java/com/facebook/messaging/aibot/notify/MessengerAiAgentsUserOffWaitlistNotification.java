package com.facebook.messaging.aibot.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes7.dex */
public final class MessengerAiAgentsUserOffWaitlistNotification extends MessagingNotification implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(39);
    public PushProperty A00;
    public String A01;
    public String A02;
    public boolean A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
