package com.facebook.messaging.accountlogin.fragment.segue;

import p000X.EnumC46585MGs;

/* loaded from: classes9.dex */
public final class AccountLoginSegueRecSmartAuthPin extends AccountLoginSegueRecBaseData {
    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData, com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        EnumC46585MGs enumC46585MGs2 = EnumC46585MGs.A0M;
        return enumC46585MGs == enumC46585MGs2 ? new AccountLoginSegueRecSecurity(this, enumC46585MGs2) : super.A03(enumC46585MGs);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 24;
    }
}
