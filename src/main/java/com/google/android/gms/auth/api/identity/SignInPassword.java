package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC93744aC;
import p000X.AbstractC94814cG;
import p000X.C1ZW;
import p000X.C48761NRv;

@Deprecated
/* loaded from: classes9.dex */
public final class SignInPassword extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(56);
    public final String A00;
    public final String A01;

    public SignInPassword(String str, String str2) {
        C1ZW.A03(str, "Account identifier cannot be null");
        String strTrim = str.trim();
        C1ZW.A06(strTrim, "Account identifier cannot be empty");
        this.A00 = strTrim;
        C1ZW.A04(str2);
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInPassword)) {
            return false;
        }
        SignInPassword signInPassword = (SignInPassword) obj;
        return AbstractC94814cG.A01(this.A00, signInPassword.A00) && AbstractC94814cG.A01(this.A01, signInPassword.A01);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A00, 1);
        AbstractC48712Cu.A0A(parcel, this.A01, 2);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
