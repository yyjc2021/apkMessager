package com.facebook.messaging.publicchats.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.push.constants.PushProperty;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EGL;
import p000X.EnumC83273tb;
import p000X.GEN;

/* loaded from: classes7.dex */
public final class MessengerChannelsDefaultNotification extends BaseMessengerChannelsNotification {
    public static final Parcelable.Creator CREATOR = EGL.A00(32);
    public EnumC83273tb A00;
    public PushProperty A01;
    public Integer A02;
    public Integer A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A09);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeString(this.A08);
        parcel.writeString(this.A07);
        Integer num = this.A03;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(GEN.A01(num));
        }
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A01, i);
        C18N.A1D(parcel, this.A00);
        Integer num2 = this.A02;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
    }
}
