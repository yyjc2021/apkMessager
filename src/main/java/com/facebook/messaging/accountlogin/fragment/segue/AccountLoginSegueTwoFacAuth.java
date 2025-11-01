package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import com.facebook.auth.login.p006ui.LoginErrorData;
import p000X.EnumC46585MGs;

/* loaded from: classes9.dex */
public final class AccountLoginSegueTwoFacAuth extends AccountLoginSegueBase {
    public LoginErrorData A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public AccountLoginSegueTwoFacAuth(LoginErrorData loginErrorData, String str, String str2, String str3, String str4, boolean z) {
        super(EnumC46585MGs.A0T, true);
        this.A03 = "";
        this.A04 = str;
        this.A07 = str2;
        this.A00 = loginErrorData;
        this.A05 = str3;
        this.A06 = str4;
        this.A08 = z;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        String str;
        EnumC46585MGs enumC46585MGs2 = EnumC46585MGs.A09;
        if (enumC46585MGs != enumC46585MGs2) {
            if (enumC46585MGs != EnumC46585MGs.A04 || (str = this.A02) == null) {
                return null;
            }
            return new AccountLoginSegueCheckpoint(str, this.A01);
        }
        String str2 = this.A04;
        String str3 = this.A07;
        AccountLoginSegueSilent accountLoginSegueSilent = new AccountLoginSegueSilent(enumC46585MGs2, false);
        accountLoginSegueSilent.A00 = str2;
        accountLoginSegueSilent.A01 = str3;
        return accountLoginSegueSilent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 13;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A07);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A08 ? 1 : 0);
    }
}
