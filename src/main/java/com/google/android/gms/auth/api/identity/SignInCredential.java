package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import java.util.Arrays;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C48761NRv;

@Deprecated
/* loaded from: classes9.dex */
public final class SignInCredential extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(55);
    public Uri A00;
    public PublicKeyCredential A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInCredential)) {
            return false;
        }
        SignInCredential signInCredential = (SignInCredential) obj;
        return AbstractC94814cG.A01(this.A02, signInCredential.A02) && AbstractC94814cG.A01(this.A03, signInCredential.A03) && AbstractC94814cG.A01(this.A04, signInCredential.A04) && AbstractC94814cG.A01(this.A05, signInCredential.A05) && AbstractC94814cG.A01(this.A00, signInCredential.A00) && AbstractC94814cG.A01(this.A06, signInCredential.A06) && AbstractC94814cG.A01(this.A07, signInCredential.A07) && AbstractC94814cG.A01(this.A08, signInCredential.A08) && AbstractC94814cG.A01(this.A01, signInCredential.A01);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A03, this.A04, this.A05, this.A00, this.A06, this.A07, this.A08, this.A01});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A02, 1);
        AbstractC48712Cu.A0A(parcel, this.A03, 2);
        AbstractC48712Cu.A0A(parcel, this.A04, 3);
        AbstractC48712Cu.A0A(parcel, this.A05, 4);
        AbstractC48712Cu.A09(parcel, this.A00, 5, i);
        AbstractC48712Cu.A0A(parcel, this.A06, 6);
        AbstractC48712Cu.A0A(parcel, this.A07, 7);
        AbstractC48712Cu.A0A(parcel, this.A08, 8);
        AbstractC48712Cu.A09(parcel, this.A01, 9, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
