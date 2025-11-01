package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47422Mhs;
import p000X.AbstractC48239Mxg;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C48068Mt2;
import p000X.NRw;
import p000X.RKU;

/* loaded from: classes9.dex */
public final class AuthenticatorAssertionResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator CREATOR = NRw.A01(9);
    public RKU A00;
    public RKU A01;
    public RKU A02;
    public RKU A03;
    public RKU A04;

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAssertionResponse)) {
            return false;
        }
        AuthenticatorAssertionResponse authenticatorAssertionResponse = (AuthenticatorAssertionResponse) obj;
        return AbstractC94814cG.A01(this.A00, authenticatorAssertionResponse.A00) && AbstractC94814cG.A01(this.A01, authenticatorAssertionResponse.A01) && AbstractC94814cG.A01(this.A02, authenticatorAssertionResponse.A02) && AbstractC94814cG.A01(this.A03, authenticatorAssertionResponse.A03) && AbstractC94814cG.A01(this.A04, authenticatorAssertionResponse.A04);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(AbstractC44811L6q.A01(this.A00)), Integer.valueOf(AbstractC44811L6q.A01(this.A01)), Integer.valueOf(AbstractC44811L6q.A01(this.A02)), Integer.valueOf(AbstractC44811L6q.A01(this.A03)), Integer.valueOf(AbstractC44811L6q.A01(this.A04))});
    }

    public String toString() {
        String strA0X = AnonymousClass001.A0X(this);
        C48068Mt2 c48068Mt2 = new C48068Mt2();
        if (strA0X == null) {
            throw null;
        }
        AbstractC48239Mxg abstractC48239Mxg = AbstractC48239Mxg.A00;
        C48068Mt2 c48068Mt2A00 = AuthenticatorResponse.A00(AuthenticatorResponse.A00(AuthenticatorResponse.A00(AuthenticatorResponse.A00(c48068Mt2, AbstractC44814L6t.A0o(abstractC48239Mxg, this.A00), "keyHandle"), AbstractC44814L6t.A0o(abstractC48239Mxg, this.A01), "clientDataJSON"), AbstractC44814L6t.A0o(abstractC48239Mxg, this.A02), "authenticatorData"), AbstractC44814L6t.A0o(abstractC48239Mxg, this.A03), "signature");
        RKU rku = this.A04;
        if (rku != null) {
            String strA0o = AbstractC44814L6t.A0o(abstractC48239Mxg, rku);
            C48068Mt2 c48068Mt22 = new C48068Mt2();
            c48068Mt2A00.A00 = c48068Mt22;
            c48068Mt22.A01 = strA0o;
            c48068Mt22.A02 = "userHandle";
        }
        return AbstractC47422Mhs.A00(c48068Mt2, strA0X);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0D(parcel, this.A00.A05(), 2);
        AbstractC48712Cu.A0D(parcel, this.A01.A05(), 3);
        AbstractC48712Cu.A0D(parcel, this.A02.A05(), 4);
        AbstractC48712Cu.A0D(parcel, this.A03.A05(), 5);
        AbstractC48712Cu.A0D(parcel, AbstractC44814L6t.A1Z(this.A04), 6);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
