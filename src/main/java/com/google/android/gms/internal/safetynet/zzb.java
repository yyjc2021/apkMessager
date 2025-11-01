package com.google.android.gms.internal.safetynet;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.safetynet.SafeBrowsingData;
import com.google.android.gms.safetynet.zzd;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.MDK;
import p000X.NKJ;
import p000X.O3K;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class zzb extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(1162498016, C0DX.A03(1315444279));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        int iA03;
        UnsupportedOperationException unsupportedOperationExceptionA0p;
        int i3;
        int iA032 = C0DX.A03(-1670519701);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(-1419468264, iA032);
            return true;
        }
        zzf zzfVar = (zzf) this;
        int iA033 = C0DX.A03(-1414082887);
        if (i != 1) {
            if (i == 2) {
                parcel.readString();
                iA03 = C0DX.A03(784132286);
                unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                i3 = 1177571774;
            } else if (i == 3) {
                NKJ.A00(parcel, Status.CREATOR);
                NKJ.A00(parcel, SafeBrowsingData.CREATOR);
                iA03 = C0DX.A03(998954512);
                unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                i3 = -629055936;
            } else if (i == 4) {
                NKJ.A00(parcel, Status.CREATOR);
                parcel.readInt();
                iA03 = C0DX.A03(488935740);
                unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                i3 = 1277995848;
            } else if (i == 6) {
                NKJ.A00(parcel, Status.CREATOR);
                NKJ.A00(parcel, com.google.android.gms.safetynet.zzf.CREATOR);
                iA03 = C0DX.A03(-32933277);
                unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                i3 = -1132134290;
            } else if (i == 8) {
                NKJ.A00(parcel, Status.CREATOR);
                NKJ.A00(parcel, zzd.CREATOR);
                iA03 = C0DX.A03(1389259766);
                unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                i3 = 1164167506;
            } else if (i == 10) {
                NKJ.A00(parcel, Status.CREATOR);
                parcel.readInt();
                iA03 = C0DX.A03(860640149);
                unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                i3 = -1884897559;
            } else if (i == 11) {
                NKJ.A00(parcel, Status.CREATOR);
                iA03 = C0DX.A03(-1500241512);
                unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                i3 = -1681969096;
            } else if (i == 15) {
                NKJ.A00(parcel, Status.CREATOR);
                NKJ.A00(parcel, com.google.android.gms.safetynet.zzh.CREATOR);
                iA03 = C0DX.A03(1674339895);
                unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                i3 = 534553381;
            } else if (i != 16) {
                C0DX.A09(1072922903, iA033);
                z = false;
            } else {
                NKJ.A00(parcel, Status.CREATOR);
                parcel.readString();
                parcel.readInt();
                iA03 = C0DX.A03(-1528552181);
                unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                i3 = 1380881947;
            }
            C0DX.A09(i3, iA03);
            throw unsupportedOperationExceptionA0p;
        }
        Status status = (Status) NKJ.A00(parcel, Status.CREATOR);
        com.google.android.gms.safetynet.zza zzaVar = (com.google.android.gms.safetynet.zza) NKJ.A00(parcel, com.google.android.gms.safetynet.zza.CREATOR);
        int iA034 = C0DX.A03(943210117);
        MDK mdk = ((zzq) zzfVar).A00;
        O3K o3k = new O3K();
        o3k.A00 = status;
        o3k.A01 = zzaVar;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mdk.A09(o3k);
        C0DX.A09(-2072520226, iA034);
        C0DX.A09(-2035562430, iA033);
        z = true;
        C0DX.A09(-283988315, iA032);
        return z;
    }
}
