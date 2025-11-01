package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.C1ZW;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(61);

    @Deprecated
    public final String zba;

    @Deprecated
    public final String zbb;
    public final GoogleSignInAccount zbc;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.zbc = googleSignInAccount;
        C1ZW.A06(str, "8.3 and 8.4 SDKs require non-null email");
        this.zba = str;
        C1ZW.A06(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.zbb = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zba;
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, str, 4);
        AbstractC48712Cu.A09(parcel, this.zbc, 7, i);
        AbstractC48712Cu.A0A(parcel, this.zbb, 8);
        AbstractC48712Cu.A05(parcel, iA00);
    }

    public final GoogleSignInAccount zba() {
        return this.zbc;
    }
}
