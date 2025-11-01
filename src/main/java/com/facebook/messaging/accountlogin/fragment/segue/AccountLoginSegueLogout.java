package com.facebook.messaging.accountlogin.fragment.segue;

import p000X.EnumC46585MGs;

/* loaded from: classes9.dex */
public final class AccountLoginSegueLogout extends AccountLoginSegueBase {
    public AccountLoginSegueLogout() {
        super(EnumC46585MGs.A0E, false);
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        if (enumC46585MGs == EnumC46585MGs.A0B) {
            return new AccountLoginSegueSplash();
        }
        if (enumC46585MGs == EnumC46585MGs.A03) {
            return new AccountLoginSegueBloksLogin();
        }
        if (enumC46585MGs == EnumC46585MGs.A0F) {
            return new AccountLoginSegueMainScreen();
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 14;
    }
}
