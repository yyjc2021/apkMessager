package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Collections;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class LocationSettingsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(42);
    public List A00;
    public boolean A01;
    public boolean A02;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        List list = this.A00;
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0C(parcel, Collections.unmodifiableList(list), 1);
        AbstractC48712Cu.A08(parcel, 2, this.A01);
        AbstractC48712Cu.A08(parcel, 3, this.A02);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
