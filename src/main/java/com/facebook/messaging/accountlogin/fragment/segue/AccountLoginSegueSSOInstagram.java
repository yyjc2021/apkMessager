package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.protocol.InstagramSSOUserInfo;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.auth.protocol.UserTypeResult;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import p000X.AnonymousClass066;
import p000X.C0RG;
import p000X.C47921MqW;
import p000X.EnumC46585MGs;

/* loaded from: classes9.dex */
public final class AccountLoginSegueSSOInstagram extends AccountLoginSegueBase {
    public LoginErrorData A00;
    public InstagramSSOUserInfo A01;
    public C47921MqW A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        C47921MqW c47921MqW;
        if (enumC46585MGs == EnumC46585MGs.A07) {
            return new AccountLoginSegueCredentials(true);
        }
        if (enumC46585MGs == EnumC46585MGs.A09) {
            return new AccountLoginSegueSilent();
        }
        if (enumC46585MGs != EnumC46585MGs.A0O || (c47921MqW = this.A02) == null) {
            if (enumC46585MGs != EnumC46585MGs.A0T) {
                return null;
            }
            AnonymousClass066.A00(this.A00);
            return new AccountLoginSegueTwoFacAuth(this.A00, ((InstagramUserInfo) this.A01).A00.A00, "", this.A04, this.A03, this.A05);
        }
        InstagramSSOUserInfo instagramSSOUserInfo = this.A01;
        String strA01 = c47921MqW.A00.A01(((InstagramUserInfo) instagramSSOUserInfo).A00.A05);
        if (strA01 == null) {
            strA01 = "";
        }
        boolean zEquals = "messenger_only".equals(((InstagramUserInfo) this.A01).A00.A01);
        UserTypeResult userTypeResult = ((InstagramUserInfo) instagramSSOUserInfo).A00;
        return new AccountLoginSegueRegSoftMatchLogin(new RecoveredAccount(userTypeResult.A00, userTypeResult.A02, userTypeResult.A07, userTypeResult.A03, userTypeResult.A08, zEquals ? 1 : 0, userTypeResult.A09), C0RG.A01, strA01);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 8;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A06 ? 1 : 0);
    }
}
