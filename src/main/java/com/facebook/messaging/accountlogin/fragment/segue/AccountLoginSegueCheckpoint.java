package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import p000X.EnumC46585MGs;
import p000X.G07;

/* loaded from: classes9.dex */
public final class AccountLoginSegueCheckpoint extends AccountLoginSegueBase {
    public G07 A00;
    public String A01;
    public String A02;
    public boolean A03;

    public AccountLoginSegueCheckpoint(String str, String str2) {
        super(EnumC46585MGs.A04, true);
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 17;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
    }
}
