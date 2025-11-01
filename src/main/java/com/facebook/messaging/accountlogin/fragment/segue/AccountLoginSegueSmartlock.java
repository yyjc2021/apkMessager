package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.protocol.AuthCredentialCheckResult;
import p000X.AnonymousClass066;
import p000X.EnumC46585MGs;

/* loaded from: classes9.dex */
public final class AccountLoginSegueSmartlock extends AccountLoginSegueBase {
    public LoginErrorData A00;
    public AuthCredentialCheckResult A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        if (enumC46585MGs == EnumC46585MGs.A04) {
            String str = this.A03;
            if (str != null) {
                return new AccountLoginSegueCheckpoint(str, this.A02);
            }
        } else {
            if (enumC46585MGs == EnumC46585MGs.A09) {
                return new AccountLoginSegueSilent();
            }
            if (enumC46585MGs == EnumC46585MGs.A0T) {
                AnonymousClass066.A00(this.A00);
                return new AccountLoginSegueTwoFacAuth(this.A00, this.A04, this.A07, this.A06, this.A05, this.A08);
            }
            if (enumC46585MGs == EnumC46585MGs.A07) {
                AccountLoginSegueCredentials accountLoginSegueCredentials = new AccountLoginSegueCredentials(true);
                accountLoginSegueCredentials.A0L = true;
                return accountLoginSegueCredentials;
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 28;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A04);
        parcel.writeString(this.A07);
    }
}
