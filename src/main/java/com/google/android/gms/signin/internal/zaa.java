package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44813L6s;
import p000X.AbstractC48712Cu;
import p000X.C4JL;
import p000X.NRw;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class zaa extends AbstractSafeParcelable implements C4JL {
    public static final Parcelable.Creator CREATOR = NRw.A01(51);
    public int A00 = 2;
    public int A01 = 0;
    public Intent A02 = null;

    public zaa() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C4JL
    public final Status BFZ() {
        return this.A01 == 0 ? Status.A08 : Status.A04;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA02 = AbstractC44813L6s.A02(parcel, this.A00);
        AbstractC48712Cu.A06(parcel, 2, this.A01);
        AbstractC48712Cu.A09(parcel, this.A02, 3, i);
        AbstractC48712Cu.A05(parcel, iA02);
    }
}
