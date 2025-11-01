package com.facebook.contacts.server;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public final class UpdateContactIsMessengerUserParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(61);
    public String A00;
    public boolean A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UpdateContactIsMessengerUserParams {contactRepresentedProfileFbId = '");
        AbstractC50866Og1.A1T(sbA0k, this.A00);
        sbA0k.append(", isMessengerUser = ");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0f(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
