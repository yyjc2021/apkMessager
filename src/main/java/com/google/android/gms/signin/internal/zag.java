package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.C4JL;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zag extends AbstractSafeParcelable implements C4JL {
    public static final Parcelable.Creator CREATOR = NRw.A01(52);
    public String A00;
    public List A01;

    @Override // p000X.C4JL
    public final Status BFZ() {
        return this.A00 != null ? Status.A08 : Status.A04;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.A01;
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0B(parcel, list, 1);
        AbstractC48712Cu.A0A(parcel, this.A00, 2);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
