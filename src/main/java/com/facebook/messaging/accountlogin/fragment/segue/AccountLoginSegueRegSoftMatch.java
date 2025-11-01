package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import java.util.List;
import p000X.C0RG;
import p000X.C46189Lsz;
import p000X.EnumC46585MGs;
import p000X.InterfaceC50460OTs;

/* loaded from: classes8.dex */
public final class AccountLoginSegueRegSoftMatch extends AccountLoginSegueRegBaseData {
    public int A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public AccountLoginSegueRegSoftMatch(AccountLoginSegueRegBaseData accountLoginSegueRegBaseData, int i) {
        EnumC46585MGs enumC46585MGs = EnumC46585MGs.A0N;
        String str = accountLoginSegueRegBaseData.A03;
        String str2 = accountLoginSegueRegBaseData.A05;
        String str3 = accountLoginSegueRegBaseData.A06;
        String str4 = accountLoginSegueRegBaseData.A01;
        String str5 = accountLoginSegueRegBaseData.A04;
        String str6 = accountLoginSegueRegBaseData.A07;
        String str7 = accountLoginSegueRegBaseData.A08;
        String str8 = accountLoginSegueRegBaseData.A02;
        boolean z = accountLoginSegueRegBaseData.A0C;
        AccountLoginSegueBase accountLoginSegueBase = accountLoginSegueRegBaseData.A00;
        List list = accountLoginSegueRegBaseData.A0A;
        List list2 = accountLoginSegueRegBaseData.A0B;
        List list3 = accountLoginSegueRegBaseData.A09;
        super(enumC46585MGs, true);
        this.A03 = str;
        this.A05 = str2;
        this.A06 = str3;
        ((AccountLoginSegueRegBaseData) this).A01 = str4;
        this.A04 = str5;
        this.A07 = str6;
        this.A08 = str7;
        ((AccountLoginSegueRegBaseData) this).A02 = str8;
        this.A0C = z;
        ((AccountLoginSegueRegBaseData) this).A00 = accountLoginSegueBase;
        this.A0A = list;
        this.A0B = list2;
        this.A09 = list3;
        this.A00 = i;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegBaseData, com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        RecoveredAccount recoveredAccountA09;
        return enumC46585MGs == EnumC46585MGs.A0N ? new AccountLoginSegueRegSoftMatch(this, this.A00 + 1) : (enumC46585MGs != EnumC46585MGs.A0O || (recoveredAccountA09 = A09()) == null) ? super.A03(enumC46585MGs) : new AccountLoginSegueRegSoftMatchLogin(recoveredAccountA09, C0RG.A0P, this.A05);
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public boolean A05() {
        return true;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public boolean A06(FbUserSession fbUserSession, InterfaceC50460OTs interfaceC50460OTs) {
        return A07(new C46189Lsz(), interfaceC50460OTs);
    }

    public RecoveredAccount A09() {
        int i = this.A00;
        if (i < this.A09.size()) {
            return (RecoveredAccount) this.A09.get(i);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 9;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegBaseData, com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.A00);
    }
}
