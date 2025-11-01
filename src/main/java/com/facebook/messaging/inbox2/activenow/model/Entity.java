package com.facebook.messaging.inbox2.activenow.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import p000X.C18O;
import p000X.C4M6;
import p000X.C51T;
import p000X.EnumC82923sw;

/* loaded from: classes3.dex */
public final class Entity implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C4M6(10);
    public final EnumC82923sw A00;
    public final GroupPresenceInfo A01;
    public final User A02;

    public Entity(Parcel parcel) {
        this.A00 = (EnumC82923sw) C51T.A06(parcel, EnumC82923sw.class);
        this.A02 = (User) C18O.A07(parcel, User.class);
        this.A01 = (GroupPresenceInfo) C18O.A07(parcel, GroupPresenceInfo.class);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0F(parcel, this.A00);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A01, i);
    }

    public Entity(EnumC82923sw enumC82923sw, GroupPresenceInfo groupPresenceInfo, User user) {
        this.A00 = enumC82923sw;
        this.A02 = user;
        this.A01 = groupPresenceInfo;
    }
}
