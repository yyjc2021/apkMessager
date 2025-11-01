package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import p000X.EnumC46585MGs;

/* loaded from: classes9.dex */
public final class AccountLoginSegueRecAccountSelection extends AccountLoginSegueRecBaseData {
    public List A00;

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData, com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        EnumC46585MGs enumC46585MGs2 = EnumC46585MGs.A0I;
        if (enumC46585MGs == enumC46585MGs2 && ImmutableList.copyOf((Collection) this.A00) != null) {
            return new AccountLoginSegueRecMethodSelection(this, enumC46585MGs2);
        }
        EnumC46585MGs enumC46585MGs3 = EnumC46585MGs.A0M;
        return enumC46585MGs == enumC46585MGs3 ? new AccountLoginSegueRecSecurity(this, enumC46585MGs3) : super.A03(enumC46585MGs);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 19;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData, com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeList(this.A00);
    }
}
