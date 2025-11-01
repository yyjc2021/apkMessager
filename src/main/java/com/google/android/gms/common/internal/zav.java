package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(73);
    public int A00;
    public IBinder A01;
    public ConnectionResult A02;
    public boolean A03;
    public boolean A04;

    public final boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof zav) {
                    zav zavVar = (zav) obj;
                    if (this.A02.equals(zavVar.A02)) {
                        IBinder iBinder = this.A01;
                        IAccountAccessor iAccountAccessorA00 = iBinder == null ? null : AccountAccessor.A00(iBinder);
                        IBinder iBinder2 = zavVar.A01;
                        if (AbstractC94814cG.A01(iAccountAccessorA00, iBinder2 == null ? null : AccountAccessor.A00(iBinder2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 1, this.A00);
        AbstractC48712Cu.A03(this.A01, parcel, 2);
        AbstractC48712Cu.A09(parcel, this.A02, 3, i);
        AbstractC48712Cu.A08(parcel, 4, this.A03);
        AbstractC48712Cu.A08(parcel, 5, this.A04);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
