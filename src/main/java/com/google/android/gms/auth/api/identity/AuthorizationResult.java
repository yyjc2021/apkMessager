package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class AuthorizationResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(45);
    public PendingIntent A00;
    public GoogleSignInAccount A01;
    public String A02;
    public String A03;
    public String A04;
    public List A05;

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationResult)) {
            return false;
        }
        AuthorizationResult authorizationResult = (AuthorizationResult) obj;
        return AbstractC94814cG.A01(this.A02, authorizationResult.A02) && AbstractC94814cG.A01(this.A03, authorizationResult.A03) && AbstractC94814cG.A01(this.A04, authorizationResult.A04) && AbstractC94814cG.A01(this.A05, authorizationResult.A05) && AbstractC94814cG.A01(this.A00, authorizationResult.A00) && AbstractC94814cG.A01(this.A01, authorizationResult.A01);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A03, this.A04, this.A05, this.A00, this.A01});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A02, 1);
        AbstractC48712Cu.A0A(parcel, this.A03, 2);
        AbstractC48712Cu.A0A(parcel, this.A04, 3);
        AbstractC48712Cu.A0B(parcel, this.A05, 4);
        AbstractC48712Cu.A09(parcel, this.A01, 5, i);
        AbstractC48712Cu.A09(parcel, this.A00, 6, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
