package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import java.util.HashSet;
import p000X.C271818c;
import p000X.EnumC46585MGs;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AccountLoginSegueSilent extends AccountLoginSegueBase {
    public String A00;
    public String A01;
    public HashSet A02;

    public AccountLoginSegueSilent() {
        super(EnumC46585MGs.A09, false);
        this.A00 = "";
        this.A01 = "";
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        if (enumC46585MGs == EnumC46585MGs.A0F) {
            return new AccountLoginSegueMainScreen();
        }
        EnumC46585MGs enumC46585MGs2 = EnumC46585MGs.A07;
        if (enumC46585MGs != enumC46585MGs2) {
            if (enumC46585MGs == EnumC46585MGs.A0E) {
                return new AccountLoginSegueLogout();
            }
            return null;
        }
        AccountLoginSegueCredentials accountLoginSegueCredentials = new AccountLoginSegueCredentials(enumC46585MGs2, false);
        accountLoginSegueCredentials.A05 = C271818c.A00(132345);
        accountLoginSegueCredentials.A0G = "";
        accountLoginSegueCredentials.A0F = "";
        accountLoginSegueCredentials.A0E = "";
        accountLoginSegueCredentials.A09 = "";
        accountLoginSegueCredentials.A00 = 0;
        accountLoginSegueCredentials.A0A = "";
        accountLoginSegueCredentials.A0D = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return accountLoginSegueCredentials;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 12;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeSerializable(this.A02);
    }
}
