package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.NRw;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class zzbv extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(19);
    public int A00 = 1;
    public String A01;

    public zzbv() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC44812L6r.A1K(parcel, this.A01, AbstractC44813L6s.A02(parcel, this.A00));
    }
}
