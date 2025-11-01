package com.google.android.play.core.appupdate.internal;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.play.core.appupdate.zzq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.C18N;
import p000X.C47868Mpd;
import p000X.C48126MuE;
import p000X.M80;
import p000X.MVU;
import p000X.NG8;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class zzb extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(188433676, C0DX.A03(995504929));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int iA03;
        int i3;
        boolean z;
        int iA032 = C0DX.A03(-89171206);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(1702442475, iA032);
            return true;
        }
        zzg zzgVar = (zzg) this;
        int iA033 = C0DX.A03(-514105484);
        if (i == 2) {
            Bundle bundle = (Bundle) AbstractC44813L6s.A07(parcel, Bundle.CREATOR);
            int iDataAvail = parcel.dataAvail();
            if (iDataAvail > 0) {
                throw AbstractC44812L6r.A0E(iDataAvail);
            }
            zzq zzqVar = (zzq) zzgVar;
            iA03 = C0DX.A03(599897333);
            int iA034 = C0DX.A03(1851581448);
            NG8 ng8 = zzqVar.A02.A01;
            AnonymousClass415 anonymousClass415 = zzqVar.A00;
            ng8.A02(anonymousClass415);
            zzqVar.A01.A01("onRequestInfo", new Object[0]);
            C0DX.A09(2058404792, iA034);
            if (bundle.getInt("error.code", -2) != 0) {
                anonymousClass415.A04(new M80(bundle.getInt("error.code", -2)));
                i3 = 679895007;
            } else {
                C48126MuE c48126MuE = zzqVar.A03;
                bundle.getInt("version.code", -1);
                int i4 = bundle.getInt("update.availability");
                bundle.getInt("install.status", 0);
                if (bundle.getInt("client.version.staleness", -1) != -1) {
                    bundle.getInt("client.version.staleness");
                }
                bundle.getInt("in.app.update.priority", 0);
                bundle.getLong("bytes.downloaded");
                bundle.getLong("total.bytes.to.download");
                bundle.getLong("additional.size.required");
                C47868Mpd.A00(AnonymousClass001.A0F(c48126MuE.A02.A00.getFilesDir(), "assetpacks"));
                PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("blocking.intent");
                PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("nonblocking.intent");
                PendingIntent pendingIntent3 = (PendingIntent) bundle.getParcelable("blocking.destructive.intent");
                PendingIntent pendingIntent4 = (PendingIntent) bundle.getParcelable("nonblocking.destructive.intent");
                HashMap mapA0w = AnonymousClass001.A0w();
                ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("update.precondition.failures:blocking.destructive.intent");
                HashSet hashSetA0x = AnonymousClass001.A0x();
                if (integerArrayList != null) {
                    hashSetA0x.addAll(integerArrayList);
                }
                mapA0w.put("blocking.destructive.intent", hashSetA0x);
                ArrayList<Integer> integerArrayList2 = bundle.getIntegerArrayList("update.precondition.failures:nonblocking.destructive.intent");
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                if (integerArrayList2 != null) {
                    hashSetA0x2.addAll(integerArrayList2);
                }
                mapA0w.put("nonblocking.destructive.intent", hashSetA0x2);
                ArrayList<Integer> integerArrayList3 = bundle.getIntegerArrayList("update.precondition.failures:blocking.intent");
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                if (integerArrayList3 != null) {
                    hashSetA0x3.addAll(integerArrayList3);
                }
                mapA0w.put("blocking.intent", hashSetA0x3);
                ArrayList<Integer> integerArrayList4 = bundle.getIntegerArrayList("update.precondition.failures:nonblocking.intent");
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                if (integerArrayList4 != null) {
                    hashSetA0x4.addAll(integerArrayList4);
                }
                mapA0w.put("nonblocking.intent", hashSetA0x4);
                MVU mvu = new MVU();
                mvu.A06 = false;
                mvu.A00 = i4;
                mvu.A01 = pendingIntent;
                mvu.A02 = pendingIntent2;
                mvu.A03 = pendingIntent3;
                mvu.A04 = pendingIntent4;
                mvu.A05 = mapA0w;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass415.A03(mvu);
                i3 = 1129250259;
            }
        } else {
            if (i != 3) {
                C0DX.A09(-1002535477, iA033);
                z = false;
                C0DX.A09(745564069, iA032);
                return z;
            }
            Parcelable.Creator creator = Bundle.CREATOR;
            if (parcel.readInt() != 0) {
                creator.createFromParcel(parcel);
            }
            int iDataAvail2 = parcel.dataAvail();
            if (iDataAvail2 > 0) {
                throw AbstractC44812L6r.A0E(iDataAvail2);
            }
            zzq zzqVar2 = (zzq) zzgVar;
            iA03 = C0DX.A03(-1694609288);
            zzqVar2.A02.A01.A02(zzqVar2.A00);
            zzqVar2.A01.A01("onCompleteUpdate", C18N.A1Z());
            i3 = 258448820;
        }
        C0DX.A09(i3, iA03);
        C0DX.A09(1836726901, iA033);
        z = true;
        C0DX.A09(745564069, iA032);
        return z;
    }
}
