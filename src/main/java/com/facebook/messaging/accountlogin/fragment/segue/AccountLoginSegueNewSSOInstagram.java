package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import p000X.AnonymousClass066;
import p000X.EnumC46585MGs;

/* loaded from: classes9.dex */
public final class AccountLoginSegueNewSSOInstagram extends AccountLoginSegueBase {
    public LoginErrorData A00;
    public LinkedFbUserFromIgSessionInfo A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        if (enumC46585MGs == EnumC46585MGs.A09) {
            return new AccountLoginSegueSilent();
        }
        if (enumC46585MGs == EnumC46585MGs.A07) {
            return new AccountLoginSegueCredentials(true);
        }
        if (enumC46585MGs == EnumC46585MGs.A04) {
            String str = this.A04;
            if (str != null) {
                return new AccountLoginSegueCheckpoint(str, this.A03);
            }
        } else if (enumC46585MGs == EnumC46585MGs.A0T) {
            AnonymousClass066.A00(this.A00);
            return new AccountLoginSegueTwoFacAuth(this.A00, this.A01.A02, "", this.A06, this.A05, this.A07);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 27;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A02);
    }
}
