package com.facebook.messaging.notify.backgroundaccount.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.HashMap;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class BackgroundAccountReplyReminderNotification extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = EIV.A00(85);
    public PushProperty A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public HashMap A03() {
        HashMap mapA03 = super.A03();
        mapA03.put("reply_reminder_type", this.A02);
        return mapA03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A01);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
    }
}
