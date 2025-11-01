package com.google.android.gms.internal.auth;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.C0DX;
import p000X.M8D;

/* loaded from: classes9.dex */
public abstract class zzb extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(-321684353, C0DX.A03(178570651));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        int iA03 = C0DX.A03(-2033467173);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(75942226, iA03);
            return true;
        }
        zzw zzwVar = (zzw) this;
        int iA032 = C0DX.A03(-2081466325);
        if (i == 2) {
            Status status = (Status) AbstractC44813L6s.A07(parcel, Status.CREATOR);
            Object objCreateFromParcel = parcel.readInt() == 0 ? null : Bundle.CREATOR.createFromParcel(parcel);
            int iDataAvail = parcel.dataAvail();
            if (iDataAvail > 0) {
                throw AbstractC44812L6r.A0E(iDataAvail);
            }
            int iA033 = C0DX.A03(826791745);
            M8D.A02(status, zzwVar.A00, objCreateFromParcel);
            C0DX.A09(2120761652, iA033);
            C0DX.A09(1991893942, iA032);
            z = true;
        } else {
            C0DX.A09(1803982827, iA032);
            z = false;
        }
        C0DX.A09(-41829849, iA03);
        return z;
    }
}
