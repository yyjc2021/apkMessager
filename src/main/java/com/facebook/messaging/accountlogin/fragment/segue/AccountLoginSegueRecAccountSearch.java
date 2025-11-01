package com.facebook.messaging.accountlogin.fragment.segue;

import java.util.List;
import p000X.EnumC46585MGs;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AccountLoginSegueRecAccountSearch extends AccountLoginSegueRecBaseData {
    public List A00;
    public boolean A01;

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData, com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        EnumC46585MGs enumC46585MGs2 = EnumC46585MGs.A0H;
        if (enumC46585MGs == enumC46585MGs2 && !this.A00.isEmpty()) {
            List list = this.A00;
            AccountLoginSegueRecAccountSelection accountLoginSegueRecAccountSelection = new AccountLoginSegueRecAccountSelection(this, enumC46585MGs2);
            accountLoginSegueRecAccountSelection.A00 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return accountLoginSegueRecAccountSelection;
        }
        EnumC46585MGs enumC46585MGs3 = EnumC46585MGs.A0I;
        if (enumC46585MGs == enumC46585MGs3 && ((AccountLoginSegueRecBaseData) this).A02 != null) {
            return new AccountLoginSegueRecMethodSelection(this, enumC46585MGs3);
        }
        EnumC46585MGs enumC46585MGs4 = EnumC46585MGs.A0M;
        return enumC46585MGs == enumC46585MGs4 ? new AccountLoginSegueRecSecurity(this, enumC46585MGs4) : super.A03(enumC46585MGs);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 18;
    }
}
