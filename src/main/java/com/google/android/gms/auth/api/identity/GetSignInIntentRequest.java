package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C48761NRv;

@Deprecated
/* loaded from: classes9.dex */
public final class GetSignInIntentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(48);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (!(obj instanceof GetSignInIntentRequest)) {
            return false;
        }
        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) obj;
        return AbstractC94814cG.A01(this.A01, getSignInIntentRequest.A01) && AbstractC94814cG.A01(this.A04, getSignInIntentRequest.A04) && AbstractC94814cG.A01(this.A02, getSignInIntentRequest.A02) && AbstractC94814cG.A01(Boolean.valueOf(this.A05), Boolean.valueOf(getSignInIntentRequest.A05)) && this.A00 == getSignInIntentRequest.A00;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A02, this.A04, Boolean.valueOf(this.A05), Integer.valueOf(this.A00)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A01, 1);
        AbstractC48712Cu.A0A(parcel, this.A02, 2);
        AbstractC48712Cu.A0A(parcel, this.A03, 3);
        AbstractC48712Cu.A0A(parcel, this.A04, 4);
        AbstractC48712Cu.A08(parcel, 5, this.A05);
        AbstractC48712Cu.A06(parcel, 6, this.A00);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
