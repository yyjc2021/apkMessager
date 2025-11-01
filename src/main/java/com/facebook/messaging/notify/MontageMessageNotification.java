package com.facebook.messaging.notify;

import android.os.Parcel;
import p000X.C24750yX;

/* loaded from: classes3.dex */
public final class MontageMessageNotification extends SimpleMessageNotification {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // com.facebook.messaging.notify.SimpleMessageNotification, com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A03);
        parcel.writeString(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
    }
}
