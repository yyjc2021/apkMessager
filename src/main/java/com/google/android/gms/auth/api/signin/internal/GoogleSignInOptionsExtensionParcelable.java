package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(57);
    public int A00;
    public int A01;
    public Bundle A02;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 1, this.A00);
        AbstractC48712Cu.A06(parcel, 2, this.A01);
        AbstractC48712Cu.A02(this.A02, parcel, 3);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
