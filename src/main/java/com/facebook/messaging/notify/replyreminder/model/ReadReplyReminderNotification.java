package com.facebook.messaging.notify.replyreminder.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.HashMap;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class ReadReplyReminderNotification extends MessagingNotification implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(87);
    public ThreadKey A00;
    public PushProperty A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public HashMap A03() {
        return super.A03();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
