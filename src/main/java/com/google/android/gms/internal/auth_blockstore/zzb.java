package com.google.android.gms.internal.auth_blockstore;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.auth.blockstore.RetrieveBytesResponse;
import com.google.android.gms.common.api.Status;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18P;
import p000X.LGJ;

/* loaded from: classes9.dex */
public abstract class zzb extends Binder implements IInterface {
    public zzb(String str) {
        int iA03 = C0DX.A03(-709917162);
        attachInterface(this, str);
        C0DX.A09(5853961, iA03);
    }

    private void A00(Parcel parcel) {
        int iA03 = C0DX.A03(1591546161);
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail <= 0) {
            C0DX.A09(-1819514404, iA03);
        } else {
            BadParcelableException badParcelableExceptionA0E = AbstractC44812L6r.A0E(iDataAvail);
            C0DX.A09(1218123184, iA03);
            throw badParcelableExceptionA0E;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-1811953677, C0DX.A03(-2026300582));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int iA03;
        boolean z;
        int i3;
        int i4;
        int iA032 = C0DX.A03(-36567356);
        int iA033 = C0DX.A03(884191494);
        if (i > 16777215) {
            boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            C0DX.A09(1245829162, iA033);
            if (zOnTransact) {
                C0DX.A09(-1201329244, iA032);
                return true;
            }
        } else {
            AbstractC44810L6p.A16(this, parcel);
            C0DX.A09(1262693160, iA033);
        }
        if (this instanceof zzl) {
            zzl zzlVar = (zzl) this;
            iA03 = C0DX.A03(1306013398);
            if (i == 1) {
                Parcelable.Creator creator = Status.CREATOR;
                if (parcel.readInt() != 0) {
                    creator.createFromParcel(parcel);
                }
                parcel.createByteArray();
                zzlVar.A00(parcel);
                int iA034 = C0DX.A03(-918914402);
                UnsupportedOperationException unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                C0DX.A09(363789928, iA034);
                throw unsupportedOperationExceptionA0p;
            }
            if (i != 2) {
                i3 = 307530846;
                C0DX.A09(i3, iA03);
                z = false;
            } else {
                Status status = (Status) AbstractC44813L6s.A07(parcel, Status.CREATOR);
                Object objCreateFromParcel = parcel.readInt() == 0 ? null : RetrieveBytesResponse.CREATOR.createFromParcel(parcel);
                zzlVar.A00(parcel);
                int iA035 = C0DX.A03(-1216928516);
                LGJ.A00(status, ((zzw) zzlVar).A00, objCreateFromParcel);
                C0DX.A09(1413025516, iA035);
                C0DX.A09(-163480717, iA03);
                z = true;
            }
        } else if (this instanceof zzz) {
            zzz zzzVar = (zzz) this;
            iA03 = C0DX.A03(-1183626396);
            z = true;
            if (i == 1) {
                Status status2 = (Status) AbstractC44813L6s.A07(parcel, Status.CREATOR);
                boolean zA1S = C18P.A1S(parcel);
                zzzVar.A00(parcel);
                int iA036 = C0DX.A03(-1285299642);
                LGJ.A00(status2, zzzVar.A00, Boolean.valueOf(zA1S));
                C0DX.A09(-1553440239, iA036);
                i4 = 512255173;
                C0DX.A09(i4, iA03);
            } else {
                i3 = 2009983971;
                C0DX.A09(i3, iA03);
                z = false;
            }
        } else {
            zzv zzvVar = (zzv) this;
            iA03 = C0DX.A03(-2040995063);
            z = true;
            if (i == 1) {
                Status status3 = (Status) AbstractC44813L6s.A07(parcel, Status.CREATOR);
                int i5 = parcel.readInt();
                zzvVar.A00(parcel);
                int iA037 = C0DX.A03(-521190724);
                LGJ.A00(status3, zzvVar.A00, Integer.valueOf(i5));
                C0DX.A09(-861949138, iA037);
                i4 = -1390629615;
                C0DX.A09(i4, iA03);
            } else {
                i3 = 1108843867;
                C0DX.A09(i3, iA03);
                z = false;
            }
        }
        C0DX.A09(1450982289, iA032);
        return z;
    }
}
