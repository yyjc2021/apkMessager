package com.facebook.messaging.events.reminder.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadEventReminder;
import p000X.C24750yX;
import p000X.C51T;
import p000X.ELt;
import p000X.EnumC32494FMm;

/* loaded from: classes7.dex */
public final class EventReminderEditTimeParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(21);
    public int A00;
    public long A01;
    public long A02;
    public EnumC32494FMm A03;
    public ThreadKey A04;
    public ThreadEventReminder A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A09);
        parcel.writeString(this.A08);
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A05, i);
        C51T.A0F(parcel, this.A03);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A02);
        parcel.writeString(this.A07);
    }
}
