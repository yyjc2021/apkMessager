package com.google.android.gms.internal.play_billing;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.AbstractC44810L6p;
import p000X.C0DX;

/* loaded from: classes9.dex */
public abstract class zzw extends Binder implements IInterface {
    public zzw() {
        int iA03 = C0DX.A03(-1878992013);
        attachInterface(this, "com.android.vending.billing.IInAppBillingGetBillingConfigCallback");
        C0DX.A09(2116274854, iA03);
    }

    public abstract boolean A01(Parcel parcel, Parcel parcel2, int i);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(-353987177, C0DX.A03(2033887352));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int iA03 = C0DX.A03(2032785617);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(410209832, iA03);
            return true;
        }
        boolean zA01 = A01(parcel, parcel2, i);
        C0DX.A09(60047049, iA03);
        return zA01;
    }
}
