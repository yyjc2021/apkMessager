package com.google.android.gms.internal.wearable;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.internal.zzas;
import com.google.android.gms.wearable.internal.zzbj;
import com.google.android.gms.wearable.internal.zzcj;
import com.google.android.gms.wearable.internal.zzcl;
import com.google.android.gms.wearable.internal.zzfn;
import com.google.android.gms.wearable.internal.zzgp;
import com.google.android.gms.wearable.internal.zzhf;
import com.google.android.gms.wearable.internal.zzhg;
import com.google.android.gms.wearable.internal.zzhu;
import com.google.android.gms.wearable.internal.zzk;
import com.google.android.gms.wearable.internal.zzn;
import com.google.android.gms.wearable.zzag;
import java.util.ArrayList;
import p000X.AbstractC44810L6p;
import p000X.C0DX;
import p000X.C48717NMu;
import p000X.RunnableC49966O6d;
import p000X.RunnableC49971O6i;
import p000X.RunnableC50090OCc;
import p000X.RunnableC50091OCd;
import p000X.RunnableC50092OCe;
import p000X.RunnableC50093OCf;
import p000X.RunnableC50094OCg;
import p000X.RunnableC50095OCh;
import p000X.RunnableC50096OCi;
import p000X.RunnableC50097OCj;
import p000X.RunnableC50098OCk;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class zzb extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(8162667, C0DX.A03(64711269));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Parcelable.Creator creator;
        int iA03;
        int i3;
        zzfn zzfnVar;
        int iA032;
        int i4;
        boolean z;
        int iA033 = C0DX.A03(589056034);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(-1878509287, iA033);
            return true;
        }
        zzag zzagVar = (zzag) this;
        int iA034 = C0DX.A03(-348426435);
        switch (i) {
            case 1:
                DataHolder dataHolder = (DataHolder) C48717NMu.A00(parcel, DataHolder.CREATOR);
                C48717NMu.A01(parcel);
                iA032 = C0DX.A03(1812322548);
                RunnableC50095OCh runnableC50095OCh = new RunnableC50095OCh(dataHolder, zzagVar);
                try {
                    String.valueOf(dataHolder);
                    if (zzag.A00(zzagVar, runnableC50095OCh)) {
                        i4 = -816918113;
                    } else {
                        dataHolder.close();
                        i4 = 1589278158;
                    }
                    C0DX.A09(i4, iA032);
                    C0DX.A09(1351597170, iA034);
                    z = true;
                    C0DX.A09(941248919, iA033);
                    return z;
                } catch (Throwable th) {
                    dataHolder.close();
                    C0DX.A09(1145681955, iA032);
                    throw th;
                }
            case 2:
                zzgp zzgpVar = (zzgp) C48717NMu.A00(parcel, zzgp.CREATOR);
                C48717NMu.A01(parcel);
                iA032 = C0DX.A03(-373220625);
                zzag.A00(zzagVar, new RunnableC50096OCi(zzgpVar, zzagVar));
                i4 = 360371095;
                C0DX.A09(i4, iA032);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 3:
                zzhg zzhgVar = (zzhg) C48717NMu.A00(parcel, zzhg.CREATOR);
                C48717NMu.A01(parcel);
                iA032 = C0DX.A03(-2052926344);
                zzag.A00(zzagVar, new RunnableC50097OCj(zzhgVar, zzagVar));
                i4 = 1738658839;
                C0DX.A09(i4, iA032);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 4:
                zzhg zzhgVar2 = (zzhg) C48717NMu.A00(parcel, zzhg.CREATOR);
                C48717NMu.A01(parcel);
                iA032 = C0DX.A03(1310746887);
                zzag.A00(zzagVar, new RunnableC50098OCk(zzhgVar2, zzagVar));
                i4 = -782614330;
                C0DX.A09(i4, iA032);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzhg.CREATOR);
                C48717NMu.A01(parcel);
                iA032 = C0DX.A03(830502122);
                zzag.A00(zzagVar, new RunnableC50090OCc(zzagVar, arrayListCreateTypedArrayList));
                i4 = 752137825;
                C0DX.A09(i4, iA032);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 6:
                zzn zznVar = (zzn) C48717NMu.A00(parcel, zzn.CREATOR);
                C48717NMu.A01(parcel);
                iA032 = C0DX.A03(204549670);
                zzag.A00(zzagVar, new RunnableC50092OCe(zznVar, zzagVar));
                i4 = -1904730170;
                C0DX.A09(i4, iA032);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 7:
                zzbj zzbjVar = (zzbj) C48717NMu.A00(parcel, zzbj.CREATOR);
                C48717NMu.A01(parcel);
                iA032 = C0DX.A03(-886170467);
                zzag.A00(zzagVar, new RunnableC50094OCg(zzbjVar, zzagVar));
                i4 = -399229646;
                C0DX.A09(i4, iA032);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 8:
                zzas zzasVar = (zzas) C48717NMu.A00(parcel, zzas.CREATOR);
                C48717NMu.A01(parcel);
                iA032 = C0DX.A03(-1587546902);
                zzag.A00(zzagVar, new RunnableC50091OCd(zzasVar, zzagVar));
                i4 = 1881802868;
                C0DX.A09(i4, iA032);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 9:
                zzk zzkVar = (zzk) C48717NMu.A00(parcel, zzk.CREATOR);
                C48717NMu.A01(parcel);
                iA032 = C0DX.A03(-71720752);
                zzag.A00(zzagVar, new RunnableC50093OCf(zzkVar, zzagVar));
                i4 = -1794785700;
                C0DX.A09(i4, iA032);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 10:
            case 11:
            case 12:
            default:
                C0DX.A09(208494202, iA034);
                z = false;
                C0DX.A09(941248919, iA033);
                return z;
            case 13:
                zzgp zzgpVar2 = (zzgp) C48717NMu.A00(parcel, zzgp.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzfnVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                    if (iInterfaceQueryLocalInterface instanceof zzfn) {
                        zzfnVar = (zzfn) iInterfaceQueryLocalInterface;
                    } else {
                        zzfnVar = new zzfn();
                        int iA035 = C0DX.A03(-1105228816);
                        zzfnVar.A00 = strongBinder;
                        zzfnVar.A01 = "com.google.android.gms.wearable.internal.IRpcResponseCallback";
                        C0DX.A09(-2047489573, iA035);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C0DX.A09(-1279445918, C0DX.A03(-810904493));
                    }
                }
                C48717NMu.A01(parcel);
                iA03 = C0DX.A03(-1173511864);
                RunnableC49971O6i runnableC49971O6i = new RunnableC49971O6i();
                runnableC49971O6i.A02 = zzagVar;
                runnableC49971O6i.A01 = zzgpVar2;
                runnableC49971O6i.A00 = zzfnVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                zzag.A00(zzagVar, runnableC49971O6i);
                i3 = -874054457;
                C0DX.A09(i3, iA03);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 14:
                creator = zzcl.CREATOR;
                C48717NMu.A00(parcel, creator);
                C48717NMu.A01(parcel);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 15:
                creator = zzcj.CREATOR;
                C48717NMu.A00(parcel, creator);
                C48717NMu.A01(parcel);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 16:
                zzhf zzhfVar = (zzhf) C48717NMu.A00(parcel, zzhf.CREATOR);
                C48717NMu.A01(parcel);
                iA03 = C0DX.A03(1836571491);
                RunnableC49966O6d runnableC49966O6d = new RunnableC49966O6d();
                runnableC49966O6d.A01 = zzagVar;
                runnableC49966O6d.A00 = zzhfVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                DataHolder dataHolder2 = zzhfVar.A00;
                if (zzag.A00(zzagVar, runnableC49966O6d)) {
                    i3 = 172541255;
                } else {
                    dataHolder2.close();
                    i3 = 905626531;
                }
                C0DX.A09(i3, iA03);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
            case 17:
                creator = zzhu.CREATOR;
                C48717NMu.A00(parcel, creator);
                C48717NMu.A01(parcel);
                C0DX.A09(1351597170, iA034);
                z = true;
                C0DX.A09(941248919, iA033);
                return z;
        }
    }
}
