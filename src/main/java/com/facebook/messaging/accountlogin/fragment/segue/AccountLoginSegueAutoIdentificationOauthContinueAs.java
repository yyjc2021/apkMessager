package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.login.p006ui.LoginErrorData;
import p000X.AnonymousClass066;
import p000X.EnumC46585MGs;
import p000X.MHA;

/* loaded from: classes9.dex */
public final class AccountLoginSegueAutoIdentificationOauthContinueAs extends AccountLoginSegueBase {
    public int A00;
    public AccountCandidateModel A01;
    public LoginErrorData A02;
    public MHA A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        String str;
        if (enumC46585MGs == EnumC46585MGs.A07) {
            return new AccountLoginSegueCredentials(true);
        }
        if (enumC46585MGs == EnumC46585MGs.A09) {
            return new AccountLoginSegueSilent();
        }
        if (enumC46585MGs == EnumC46585MGs.A0T) {
            AnonymousClass066.A00(this.A02);
            return new AccountLoginSegueTwoFacAuth(this.A02, this.A08, "", this.A07, this.A06, this.A09);
        }
        if (enumC46585MGs != EnumC46585MGs.A04 || (str = this.A05) == null) {
            return null;
        }
        return new AccountLoginSegueCheckpoint(str, this.A04);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.A00;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A08);
        parcel.writeString(this.A03.mFlowType);
        parcel.writeInt(this.A00);
    }
}
