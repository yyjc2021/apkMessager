package com.facebook.messaging.accountrecovery.notifications;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.HashMap;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EnumC83273tb;
import p000X.HVy;

/* loaded from: classes7.dex */
public final class PushToSessionNotification extends MessagingNotification implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(26);
    public EnumC83273tb A00;
    public PushProperty A01;
    public String A02;
    public String A03;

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
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A01, i);
        C18N.A1D(parcel, this.A00);
    }
}
