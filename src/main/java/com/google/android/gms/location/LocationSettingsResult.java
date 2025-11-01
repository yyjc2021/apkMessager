package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.C4JL;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable implements C4JL {
    public static final Parcelable.Creator CREATOR = NRw.A01(43);
    public Status A00;
    public LocationSettingsStates A01;

    @Override // p000X.C4JL
    public Status BFZ() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A09(parcel, this.A00, 1, i);
        AbstractC48712Cu.A09(parcel, this.A01, 2, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
