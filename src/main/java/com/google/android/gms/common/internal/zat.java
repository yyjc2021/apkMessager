package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44813L6s;
import p000X.AbstractC48712Cu;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(72);
    public int A00;
    public int A01;
    public Account A02;
    public GoogleSignInAccount A03;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA02 = AbstractC44813L6s.A02(parcel, this.A00);
        AbstractC48712Cu.A09(parcel, this.A02, 2, i);
        AbstractC48712Cu.A06(parcel, 3, this.A01);
        AbstractC48712Cu.A09(parcel, this.A03, 4, i);
        AbstractC48712Cu.A05(parcel, iA02);
    }
}
