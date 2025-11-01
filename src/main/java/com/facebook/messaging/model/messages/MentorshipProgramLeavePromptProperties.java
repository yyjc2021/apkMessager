package com.facebook.messaging.model.messages;

import android.os.Parcel;
import p000X.C34471GUa;
import p000X.InterfaceC36415HRq;

/* loaded from: classes7.dex */
public final class MentorshipProgramLeavePromptProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new C34471GUa(5);
    public int A00;
    public String A01;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeInt(this.A00);
    }
}
