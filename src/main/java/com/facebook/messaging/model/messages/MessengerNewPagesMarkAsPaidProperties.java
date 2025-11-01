package com.facebook.messaging.model.messages;

import android.os.Parcel;
import p000X.C34471GUa;
import p000X.InterfaceC36415HRq;

/* loaded from: classes7.dex */
public final class MessengerNewPagesMarkAsPaidProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new C34471GUa(9);
    public String A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
    }
}
