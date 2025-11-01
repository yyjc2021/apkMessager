package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44811L6q;
import p000X.AbstractC47422Mhs;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C46504MBj;
import p000X.C48068Mt2;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class AuthenticatorErrorResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator CREATOR = NRw.A01(11);
    public int A00;
    public ErrorCode A01;
    public String A02;

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorErrorResponse)) {
            return false;
        }
        AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) obj;
        return AbstractC94814cG.A01(this.A01, authenticatorErrorResponse.A01) && AbstractC94814cG.A01(this.A02, authenticatorErrorResponse.A02) && AbstractC94814cG.A01(Integer.valueOf(this.A00), Integer.valueOf(authenticatorErrorResponse.A00));
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A01, this.A02, Integer.valueOf(this.A00));
    }

    public String toString() {
        String strA0X = AnonymousClass001.A0X(this);
        C48068Mt2 c48068Mt2 = new C48068Mt2();
        if (strA0X == null) {
            throw null;
        }
        String strValueOf = String.valueOf(this.A01.zzb);
        C46504MBj c46504MBj = new C46504MBj();
        c48068Mt2.A00 = c46504MBj;
        c46504MBj.A01 = strValueOf;
        c46504MBj.A02 = "errorCode";
        String str = this.A02;
        if (str != null) {
            C48068Mt2 c48068Mt22 = new C48068Mt2();
            c46504MBj.A00 = c48068Mt22;
            c48068Mt22.A01 = str;
            c48068Mt22.A02 = "errorMessage";
        }
        return AbstractC47422Mhs.A00(c48068Mt2, strA0X);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 2, this.A01.zzb);
        AbstractC48712Cu.A0A(parcel, this.A02, 3);
        AbstractC48712Cu.A06(parcel, 4, this.A00);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
