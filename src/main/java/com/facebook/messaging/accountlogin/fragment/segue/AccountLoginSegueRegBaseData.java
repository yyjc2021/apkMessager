package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import java.util.List;
import p000X.EnumC46585MGs;

/* loaded from: classes8.dex */
public abstract class AccountLoginSegueRegBaseData extends AccountLoginSegueBase {
    public AccountLoginSegueBase A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public List A09;
    public List A0A;
    public List A0B;
    public boolean A0C;

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        if (enumC46585MGs == EnumC46585MGs.A07) {
            return new AccountLoginSegueCredentials();
        }
        if (enumC46585MGs == EnumC46585MGs.A0N) {
            return new AccountLoginSegueRegSoftMatch(this, 0);
        }
        if (enumC46585MGs == EnumC46585MGs.A09) {
            return new AccountLoginSegueSilent();
        }
        if (enumC46585MGs == EnumC46585MGs.A0F) {
            return new AccountLoginSegueMainScreen();
        }
        if (enumC46585MGs == EnumC46585MGs.A06) {
            return this.A00;
        }
        return null;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public void A04(AccountLoginSegueBase accountLoginSegueBase) {
        if (accountLoginSegueBase instanceof AccountLoginSegueRegBaseData) {
            AccountLoginSegueRegBaseData accountLoginSegueRegBaseData = (AccountLoginSegueRegBaseData) accountLoginSegueBase;
            this.A03 = accountLoginSegueRegBaseData.A03;
            this.A05 = accountLoginSegueRegBaseData.A05;
            this.A06 = accountLoginSegueRegBaseData.A06;
            this.A01 = accountLoginSegueRegBaseData.A01;
            this.A04 = accountLoginSegueRegBaseData.A04;
            this.A07 = accountLoginSegueRegBaseData.A07;
            this.A08 = accountLoginSegueRegBaseData.A08;
            this.A02 = accountLoginSegueRegBaseData.A02;
            this.A0C = accountLoginSegueRegBaseData.A0C;
            this.A00 = accountLoginSegueRegBaseData.A00;
            this.A0A = accountLoginSegueRegBaseData.A0A;
            this.A0B = accountLoginSegueRegBaseData.A0B;
            this.A09 = accountLoginSegueRegBaseData.A09;
        }
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A01);
        parcel.writeString(this.A04);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeList(this.A0A);
        parcel.writeList(this.A0B);
        parcel.writeList(this.A09);
    }
}
