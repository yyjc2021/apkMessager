package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.messaging.accountlogin.helper.SSOAccountModel;
import java.util.List;
import p000X.AnonymousClass066;
import p000X.EnumC46585MGs;

/* loaded from: classes9.dex */
public final class AccountLoginSegueSSO extends AccountLoginSegueBase {
    public LoginErrorData A00;
    public SSOAccountModel A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;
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
            String str = this.A03;
            if (str != null) {
                return new AccountLoginSegueCheckpoint(str, this.A02);
            }
        } else if (enumC46585MGs == EnumC46585MGs.A0T) {
            AnonymousClass066.A00(this.A00);
            AnonymousClass066.A00(this.A01);
            SSOAccountModel sSOAccountModel = this.A01;
            String str2 = sSOAccountModel.A06;
            String str3 = sSOAccountModel.A05;
            if (str3 != null) {
                str2 = str3;
            }
            AnonymousClass066.A00(str2);
            return new AccountLoginSegueTwoFacAuth(this.A00, str2, "", this.A05, this.A04, this.A07);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 29;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.A06);
    }
}
