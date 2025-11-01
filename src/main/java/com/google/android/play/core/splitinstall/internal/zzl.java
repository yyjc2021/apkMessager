package com.google.android.play.core.splitinstall.internal;

import android.os.BaseBundle;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.facebook.proxygen.TraceFieldType;
import com.google.android.play.core.splitinstall.zzbh;
import java.util.ArrayList;
import p000X.AnonymousClass001;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.C18M;
import p000X.C18N;
import p000X.C48718NMv;
import p000X.C60602ow;
import p000X.C60632oz;
import p000X.M81;

/* loaded from: classes11.dex */
public abstract class zzl extends Binder implements IInterface {
    public static int A00(zzbh zzbhVar, int i) {
        int iA03 = C0DX.A03(i);
        zzbhVar.A01.A00.A02(zzbhVar.A00);
        return iA03;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(-1032421521, C0DX.A03(-1800318004));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int iA00;
        int i3;
        boolean z;
        int iA03 = C0DX.A03(1437407141);
        if (i <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(1791072272, iA03);
            return true;
        }
        zzbp zzbpVar = (zzbp) this;
        int iA032 = C0DX.A03(1924091511);
        switch (i) {
            case 2:
                int i4 = parcel.readInt();
                Bundle bundle = (Bundle) C48718NMv.A00(parcel, Bundle.CREATOR);
                C48718NMv.A01(parcel);
                zzbpVar.DOg(i4, bundle);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            case 3:
                int i5 = parcel.readInt();
                C48718NMv.A00(parcel, Bundle.CREATOR);
                C48718NMv.A01(parcel);
                iA00 = A00((zzbh) zzbpVar, 1934057034);
                C60602ow.A02.A03("onCompleteInstall(%d)", AnonymousClass001.A1Z(i5));
                i3 = 1781361505;
                C0DX.A09(i3, iA00);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            case 4:
                int i6 = parcel.readInt();
                Bundle bundle2 = (Bundle) C48718NMv.A00(parcel, Bundle.CREATOR);
                C48718NMv.A01(parcel);
                zzbpVar.DNl(i6, bundle2);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            case 5:
                int i7 = parcel.readInt();
                C48718NMv.A00(parcel, Bundle.CREATOR);
                C48718NMv.A01(parcel);
                iA00 = A00((zzbh) zzbpVar, 1182649588);
                C60602ow.A02.A03("onGetSession(%d)", AnonymousClass001.A1Z(i7));
                i3 = 2057390965;
                C0DX.A09(i3, iA00);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            case 6:
                BaseBundle baseBundle = (BaseBundle) C48718NMv.A00(parcel, Bundle.CREATOR);
                C48718NMv.A01(parcel);
                zzbh zzbhVar = (zzbh) zzbpVar;
                iA00 = C0DX.A03(-1631494501);
                C60632oz c60632oz = zzbhVar.A01.A00;
                AnonymousClass415 anonymousClass415 = zzbhVar.A00;
                c60632oz.A02(anonymousClass415);
                int i8 = baseBundle.getInt(TraceFieldType.ErrorCode);
                C60602ow.A02.A02(C18M.A00(520), AnonymousClass001.A1Z(i8));
                anonymousClass415.A04(new M81(i8));
                i3 = 883727599;
                C0DX.A09(i3, iA00);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            case 7:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                C48718NMv.A01(parcel);
                zzbpVar.DOZ(arrayListCreateTypedArrayList);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            case 8:
                Bundle bundle3 = (Bundle) C48718NMv.A00(parcel, Bundle.CREATOR);
                C48718NMv.A01(parcel);
                zzbpVar.DOS(bundle3);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            case 9:
                Bundle bundle4 = (Bundle) C48718NMv.A00(parcel, Bundle.CREATOR);
                C48718NMv.A01(parcel);
                zzbpVar.DOA(bundle4);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            case 10:
                C48718NMv.A00(parcel, Bundle.CREATOR);
                C48718NMv.A01(parcel);
                iA00 = A00((zzbh) zzbpVar, -116363309);
                C60602ow.A02.A03("onGetSplitsForAppUpdate", C18N.A1Z());
                i3 = 1512882556;
                C0DX.A09(i3, iA00);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            case 11:
                C48718NMv.A00(parcel, Bundle.CREATOR);
                C48718NMv.A01(parcel);
                iA00 = A00((zzbh) zzbpVar, 171597811);
                C60602ow.A02.A03("onCompleteInstallForAppUpdate", C18N.A1Z());
                i3 = 1551966624;
                C0DX.A09(i3, iA00);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            case 12:
                C48718NMv.A00(parcel, Bundle.CREATOR);
                C48718NMv.A01(parcel);
                iA00 = A00((zzbh) zzbpVar, 678463550);
                C60602ow.A02.A03("onDeferredLanguageInstall", C18N.A1Z());
                i3 = 653500679;
                C0DX.A09(i3, iA00);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            case 13:
                C48718NMv.A00(parcel, Bundle.CREATOR);
                C48718NMv.A01(parcel);
                iA00 = A00((zzbh) zzbpVar, -1970025888);
                C60602ow.A02.A03("onDeferredLanguageUninstall", C18N.A1Z());
                i3 = -1647322115;
                C0DX.A09(i3, iA00);
                C0DX.A09(-2010019424, iA032);
                z = true;
                break;
            default:
                C0DX.A09(-1539198318, iA032);
                z = false;
                break;
        }
        C0DX.A09(-783287010, iA03);
        return z;
    }
}
