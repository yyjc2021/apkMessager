package com.google.android.gms.internal.base;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.internal.service.zaj;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.common.moduleinstall.internal.zat;
import com.google.android.gms.signin.internal.zad;
import com.google.android.gms.signin.internal.zag;
import com.google.android.gms.signin.internal.zak;
import p000X.AbstractC44810L6p;
import p000X.AbstractC47420Mhp;
import p000X.AnonymousClass001;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.C48716NMt;

/* loaded from: classes9.dex */
public abstract class zab extends Binder implements IInterface {
    public zab(String str) {
        int iA03 = C0DX.A03(1502747780);
        attachInterface(this, str);
        C0DX.A09(1912880798, iA03);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(-75446214, C0DX.A03(-1937372195));
        return this;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:78:0x005a. Please report as an issue. */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int iA03;
        boolean z;
        int i3;
        int i4;
        int iA032;
        UnsupportedOperationException unsupportedOperationExceptionA0p;
        int i5;
        int i6;
        Parcelable.Creator creator;
        int iA033 = C0DX.A03(-187010873);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(984591939, iA033);
            return true;
        }
        if (this instanceof IStatusCallback.Stub) {
            IStatusCallback.Stub stub = (IStatusCallback.Stub) this;
            iA03 = C0DX.A03(409316828);
            z = true;
            if (i == 1) {
                Status status = (Status) C48716NMt.A00(parcel, Status.CREATOR);
                C48716NMt.A01(parcel);
                stub.CQP(status);
                i4 = -1572063994;
                C0DX.A09(i4, iA03);
            } else {
                i3 = -1889013388;
                C0DX.A09(i3, iA03);
                z = false;
            }
        } else if (this instanceof zad) {
            zad zadVar = (zad) this;
            iA03 = C0DX.A03(532833864);
            switch (i) {
                case 3:
                    C48716NMt.A00(parcel, ConnectionResult.CREATOR);
                    creator = com.google.android.gms.signin.internal.zaa.CREATOR;
                    C48716NMt.A00(parcel, creator);
                    C48716NMt.A01(parcel);
                    parcel2.writeNoException();
                    i6 = 1582938461;
                    C0DX.A09(i6, iA03);
                    z = true;
                    break;
                case 4:
                case 6:
                    creator = Status.CREATOR;
                    C48716NMt.A00(parcel, creator);
                    C48716NMt.A01(parcel);
                    parcel2.writeNoException();
                    i6 = 1582938461;
                    C0DX.A09(i6, iA03);
                    z = true;
                    break;
                case 5:
                default:
                    i3 = -1661156465;
                    C0DX.A09(i3, iA03);
                    z = false;
                    break;
                case 7:
                    C48716NMt.A00(parcel, Status.CREATOR);
                    creator = GoogleSignInAccount.CREATOR;
                    C48716NMt.A00(parcel, creator);
                    C48716NMt.A01(parcel);
                    parcel2.writeNoException();
                    i6 = 1582938461;
                    C0DX.A09(i6, iA03);
                    z = true;
                    break;
                case 8:
                    zak zakVar = (zak) C48716NMt.A00(parcel, zak.CREATOR);
                    C48716NMt.A01(parcel);
                    zadVar.DMt(zakVar);
                    parcel2.writeNoException();
                    i6 = 1582938461;
                    C0DX.A09(i6, iA03);
                    z = true;
                    break;
                case 9:
                    creator = zag.CREATOR;
                    C48716NMt.A00(parcel, creator);
                    C48716NMt.A01(parcel);
                    parcel2.writeNoException();
                    i6 = 1582938461;
                    C0DX.A09(i6, iA03);
                    z = true;
                    break;
            }
        } else {
            if (this instanceof com.google.android.gms.common.moduleinstall.internal.zad) {
                com.google.android.gms.common.moduleinstall.internal.zad zadVar2 = (com.google.android.gms.common.moduleinstall.internal.zad) this;
                iA03 = C0DX.A03(-1920903966);
                if (i == 1) {
                    C48716NMt.A00(parcel, Status.CREATOR);
                    C48716NMt.A00(parcel, ModuleAvailabilityResponse.CREATOR);
                    C48716NMt.A01(parcel);
                    iA032 = C0DX.A03(-2045881508);
                    unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                    i5 = 2010927189;
                } else if (i == 2) {
                    Status status2 = (Status) C48716NMt.A00(parcel, Status.CREATOR);
                    Parcelable parcelableA00 = C48716NMt.A00(parcel, ModuleInstallResponse.CREATOR);
                    C48716NMt.A01(parcel);
                    int iA034 = C0DX.A03(1834753401);
                    AnonymousClass415 anonymousClass415 = ((zat) zadVar2).A00;
                    if (status2.A00 <= 0) {
                        anonymousClass415.A03(parcelableA00);
                    } else {
                        anonymousClass415.A04(AbstractC47420Mhp.A00(status2));
                    }
                    C0DX.A09(-1182610203, iA034);
                    i6 = -696468476;
                    C0DX.A09(i6, iA03);
                    z = true;
                } else if (i == 3) {
                    C48716NMt.A00(parcel, Status.CREATOR);
                    C48716NMt.A00(parcel, ModuleInstallIntentResponse.CREATOR);
                    C48716NMt.A01(parcel);
                    iA032 = C0DX.A03(-2024994210);
                    unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                    i5 = 151274532;
                } else if (i != 4) {
                    i3 = -911331723;
                } else {
                    C48716NMt.A00(parcel, Status.CREATOR);
                    C48716NMt.A01(parcel);
                    iA032 = C0DX.A03(-621714488);
                    unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                    i5 = 687341644;
                }
                C0DX.A09(i5, iA032);
                throw unsupportedOperationExceptionA0p;
            }
            zaj zajVar = (zaj) this;
            iA03 = C0DX.A03(849353602);
            z = true;
            if (i == 1) {
                int i7 = parcel.readInt();
                C48716NMt.A01(parcel);
                int iA035 = C0DX.A03(-822115855);
                ((BasePendingResult) ((com.google.android.gms.common.internal.service.zad) zajVar).A00).A09(new Status(i7, null));
                C0DX.A09(1503561097, iA035);
                i4 = 696936820;
                C0DX.A09(i4, iA03);
            } else {
                i3 = -30056247;
            }
            C0DX.A09(i3, iA03);
            z = false;
        }
        C0DX.A09(714703134, iA033);
        return z;
    }
}
