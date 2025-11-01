package com.facebook.messaging.publicchats.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.push.constants.PushProperty;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class MessengerChannelsNewChannelNotification extends BaseMessengerChannelsNotification {
    public static final Parcelable.Creator CREATOR = EGL.A00(34);
    public PushProperty A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A06);
        parcel.writeString(this.A04);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
    }
}
