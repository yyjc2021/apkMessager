package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationSettingsResult;
import p000X.AbstractC44810L6p;
import p000X.C0DX;
import p000X.LGJ;
import p000X.MTA;
import p000X.NNv;
import p000X.O2P;
import p000X.O3C;
import p000X.RunnableC49965O6c;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class zzb extends Binder implements IInterface {
    public zzb(String str) {
        int iA03 = C0DX.A03(-856748819);
        attachInterface(this, str);
        C0DX.A09(-1701483193, iA03);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(440586488, C0DX.A03(-856015257));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int iA03;
        boolean z;
        int i3;
        int i4;
        MTA mta;
        int i5;
        int iA032 = C0DX.A03(1075657402);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(665394251, iA032);
            return true;
        }
        if (this instanceof zzq) {
            zzq zzqVar = (zzq) this;
            iA03 = C0DX.A03(-1102018180);
            if (i == 1) {
                zzl zzlVar = (zzl) NNv.A00(parcel, zzl.CREATOR);
                NNv.A01(parcel);
                zzqVar.DO3(zzlVar);
            } else if (i != 2) {
                i3 = -406377070;
                C0DX.A09(i3, iA03);
                z = false;
            } else {
                zzqVar.DO9();
            }
            i5 = -279971773;
            C0DX.A09(i5, iA03);
            z = true;
        } else {
            if (this instanceof zzdy) {
                zzdy zzdyVar = (zzdy) this;
                iA03 = C0DX.A03(1248197811);
                if (i == 1) {
                    Location location = (Location) NNv.A00(parcel, Location.CREATOR);
                    NNv.A01(parcel);
                    int iA033 = C0DX.A03(-1651044818);
                    O3C o3c = (O3C) zzdyVar.A00;
                    synchronized (o3c) {
                        mta = o3c.A00;
                    }
                    O2P o2p = new O2P(location);
                    RunnableC49965O6c runnableC49965O6c = new RunnableC49965O6c();
                    runnableC49965O6c.A01 = mta;
                    runnableC49965O6c.A00 = o2p;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    mta.A00.execute(runnableC49965O6c);
                    C0DX.A09(1151697038, iA033);
                } else if (i != 2) {
                    i3 = -201437755;
                } else {
                    zzdyVar.DO9();
                }
                i5 = -24248327;
                C0DX.A09(i5, iA03);
                z = true;
            } else if (this instanceof zzdk) {
                zzdk zzdkVar = (zzdk) this;
                iA03 = C0DX.A03(1582385790);
                z = true;
                if (i == 1) {
                    Status status = (Status) NNv.A00(parcel, Status.CREATOR);
                    Parcelable parcelableA00 = NNv.A00(parcel, Location.CREATOR);
                    NNv.A01(parcel);
                    int iA034 = C0DX.A03(-202091875);
                    LGJ.A00(status, zzdkVar.A00, parcelableA00);
                    C0DX.A09(-339381023, iA034);
                    i4 = 1516076498;
                    C0DX.A09(i4, iA03);
                } else {
                    i3 = 1711477913;
                }
            } else {
                zzaa zzaaVar = (zzaa) this;
                iA03 = C0DX.A03(-149146988);
                z = true;
                if (i == 1) {
                    LocationSettingsResult locationSettingsResult = (LocationSettingsResult) NNv.A00(parcel, LocationSettingsResult.CREATOR);
                    NNv.A01(parcel);
                    zzaaVar.DNp(locationSettingsResult);
                    i4 = -1344813364;
                    C0DX.A09(i4, iA03);
                } else {
                    i3 = 1813032206;
                }
            }
            C0DX.A09(i3, iA03);
            z = false;
        }
        C0DX.A09(19837141, iA032);
        return z;
    }
}
