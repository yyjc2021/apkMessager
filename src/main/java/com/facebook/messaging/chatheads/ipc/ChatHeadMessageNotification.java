package com.facebook.messaging.chatheads.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.Message;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class ChatHeadMessageNotification implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(0);
    public long A00;
    public long A01;
    public Message A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public final Message A00() {
        return this.A02;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Message message = this.A02;
        parcel.writeParcelable(message, i);
        parcel.writeString(String.valueOf(message.A0V));
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
    }
}
