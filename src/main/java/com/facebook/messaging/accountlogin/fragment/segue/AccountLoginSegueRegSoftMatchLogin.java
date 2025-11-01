package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import android.text.TextUtils;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.google.common.base.Preconditions;
import p000X.AnonymousClass001;
import p000X.EnumC46585MGs;

/* loaded from: classes9.dex */
public final class AccountLoginSegueRegSoftMatchLogin extends AccountLoginSegueBase {
    public LoginErrorData A00;
    public RecoveredAccount A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;

    public AccountLoginSegueRegSoftMatchLogin(RecoveredAccount recoveredAccount, Integer num, String str) {
        super(EnumC46585MGs.A0O, true);
        this.A08 = "";
        this.A09 = "";
        this.A0A = "";
        this.A07 = str;
        this.A01 = recoveredAccount;
        this.A0B = false;
        this.A02 = num;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003c  */
    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        String str;
        boolean z;
        if (enumC46585MGs == EnumC46585MGs.A09) {
            return new AccountLoginSegueSilent();
        }
        EnumC46585MGs enumC46585MGs2 = EnumC46585MGs.A0L;
        if (enumC46585MGs == enumC46585MGs2) {
            AccountLoginSegueRecAccountSearch accountLoginSegueRecAccountSearch = new AccountLoginSegueRecAccountSearch(this, enumC46585MGs2, this.A07);
            accountLoginSegueRecAccountSearch.A00 = AnonymousClass001.A0t();
            accountLoginSegueRecAccountSearch.A01 = true;
            return accountLoginSegueRecAccountSearch;
        }
        if (enumC46585MGs != EnumC46585MGs.A0T) {
            if (enumC46585MGs != EnumC46585MGs.A04 || (str = this.A04) == null) {
                return null;
            }
            return new AccountLoginSegueCheckpoint(str, this.A03);
        }
        Preconditions.checkNotNull(this.A00);
        String str2 = this.A07;
        if (TextUtils.isEmpty(str2)) {
            z = TextUtils.isEmpty(this.A01.A01) ? false : true;
        }
        Preconditions.checkArgument(z, "2-fac auth is not possible, both contact point and accountId are empty");
        if (TextUtils.isEmpty(str2)) {
            str2 = this.A01.A01;
        }
        return new AccountLoginSegueTwoFacAuth(this.A00, str2, this.A08, this.A06, this.A05, this.A0C);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 10;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeString(this.A06);
    }
}
