package com.facebook.messaging.events.notifications;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.ELt;
import p000X.EnumC32494FMm;

/* loaded from: classes7.dex */
public final class EventReminderNotification extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = ELt.A00(20);
    public EnumC32494FMm A00;
    public ThreadKey A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeString(this.A00.toString());
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A03);
    }
}
