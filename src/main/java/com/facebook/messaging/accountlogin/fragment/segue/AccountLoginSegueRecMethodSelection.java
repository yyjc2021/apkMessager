package com.facebook.messaging.accountlogin.fragment.segue;

import p000X.EnumC46585MGs;

/* loaded from: classes9.dex */
public final class AccountLoginSegueRecMethodSelection extends AccountLoginSegueRecBaseData {
    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData, com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        EnumC46585MGs enumC46585MGs2 = EnumC46585MGs.A0K;
        return (enumC46585MGs != enumC46585MGs2 || ((AccountLoginSegueRecBaseData) this).A02 == null) ? super.A03(enumC46585MGs) : new AccountLoginSegueRecPin(this, enumC46585MGs2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 20;
    }
}
