package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.C4JL;
import p000X.NRw;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class zzl extends AbstractSafeParcelable implements C4JL {
    public static final zzl A01;
    public static final Parcelable.Creator CREATOR;
    public Status A00;

    static {
        Status status = Status.A08;
        zzl zzlVar = new zzl();
        zzlVar.A00 = status;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = zzlVar;
        CREATOR = NRw.A01(25);
    }

    @Override // p000X.C4JL
    public final Status BFZ() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A09(parcel, this.A00, 1, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
