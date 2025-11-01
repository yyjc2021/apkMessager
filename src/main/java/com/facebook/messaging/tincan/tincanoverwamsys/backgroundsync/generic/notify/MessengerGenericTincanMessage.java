package com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.generic.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes4.dex */
public final class MessengerGenericTincanMessage extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = new GUZ(88);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
