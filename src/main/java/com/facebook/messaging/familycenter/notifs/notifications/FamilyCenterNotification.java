package com.facebook.messaging.familycenter.notifs.notifications;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import p000X.C18N;
import p000X.C24750yX;
import p000X.ELt;
import p000X.EnumC83273tb;

/* loaded from: classes7.dex */
public final class FamilyCenterNotification extends MessagingNotification implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(24);
    public EnumC83273tb A00;
    public PushProperty A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A01, i);
        C18N.A1D(parcel, this.A00);
    }
}
