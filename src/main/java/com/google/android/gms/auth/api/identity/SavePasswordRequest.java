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
public final class SavePasswordRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(53);
    public final int A00;
    public final SignInPassword A01;
    public final String A02;

    public SavePasswordRequest(SignInPassword signInPassword, String str, int i) {
        C1ZW.A02(signInPassword);
        this.A01 = signInPassword;
        this.A02 = str;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SavePasswordRequest)) {
            return false;
        }
        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) obj;
        return AbstractC94814cG.A01(this.A01, savePasswordRequest.A01) && AbstractC94814cG.A01(this.A02, savePasswordRequest.A02) && this.A00 == savePasswordRequest.A00;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A09(parcel, this.A01, 1, i);
        AbstractC48712Cu.A0A(parcel, this.A02, 2);
        AbstractC48712Cu.A06(parcel, 3, this.A00);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
