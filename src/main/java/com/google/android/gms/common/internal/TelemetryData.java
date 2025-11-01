package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC48712Cu;
import p000X.C48761NRv;

/* loaded from: classes2.dex */
public final class TelemetryData extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new C48761NRv(70);
    public List A00;
    public final int A01;

    @NeverInline
    public TelemetryData(List list, int i) {
        this.A01 = i;
        this.A00 = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA01 = AbstractC48712Cu.A01(parcel, 20293);
        AbstractC48712Cu.A06(parcel, 1, this.A01);
        AbstractC48712Cu.A0C(parcel, this.A00, 2);
        AbstractC48712Cu.A05(parcel, iA01);
    }
}
