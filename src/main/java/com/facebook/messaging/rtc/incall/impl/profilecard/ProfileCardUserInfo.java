package com.facebook.messaging.rtc.incall.impl.profilecard;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import p000X.C24750yX;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ProfileCardUserInfo implements Parcelable {
    public static final EGL CREATOR = EGL.A00(58);
    public int A00;
    public int A01;
    public User A02;

    public ProfileCardUserInfo(User user, int i, int i2) {
        this.A02 = user;
        this.A00 = i;
        this.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
