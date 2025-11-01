package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import p000X.EnumC46585MGs;

/* loaded from: classes9.dex */
public final class AccountLoginSegueClearCheckpoint extends AccountLoginSegueBase {
    public String A00;
    public String A01;

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        String str = this.A01;
        String str2 = this.A00;
        AccountLoginSegueSilent accountLoginSegueSilent = new AccountLoginSegueSilent(EnumC46585MGs.A09, false);
        accountLoginSegueSilent.A00 = str;
        accountLoginSegueSilent.A01 = str2;
        return accountLoginSegueSilent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 32;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
