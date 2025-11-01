package com.google.android.play.core.review.internal;

import android.app.PendingIntent;
import android.os.BaseBundle;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.play.core.review.zza;
import com.google.android.play.core.review.zzh;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.C18N;
import p000X.MDh;
import p000X.NFT;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class zzb extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(-98202493, C0DX.A03(1002777552));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        int iA03 = C0DX.A03(-171269680);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(689531107, iA03);
            return true;
        }
        zzg zzgVar = (zzg) this;
        int iA032 = C0DX.A03(1049212340);
        if (i == 2) {
            BaseBundle baseBundle = (BaseBundle) AbstractC44813L6s.A07(parcel, Bundle.CREATOR);
            int iDataAvail = parcel.dataAvail();
            if (iDataAvail > 0) {
                throw AbstractC44812L6r.A0E(iDataAvail);
            }
            zzh zzhVar = (zzh) zzgVar;
            int iA033 = C0DX.A03(1177152271);
            int iA034 = C0DX.A03(-976474058);
            NFT nft = zzhVar.A02.A00;
            if (nft != null) {
                AnonymousClass415 anonymousClass415 = zzhVar.A00;
                Object obj = nft.A07;
                synchronized (obj) {
                    nft.A0A.remove(anonymousClass415);
                }
                synchronized (obj) {
                    AtomicInteger atomicInteger = nft.A0B;
                    if (atomicInteger.get() <= 0 || atomicInteger.decrementAndGet() <= 0) {
                        nft.A01().post(new MDh(nft));
                    } else {
                        nft.A05.A00("Leaving the connection open for other ongoing calls.", C18N.A1Z());
                    }
                }
            }
            zzhVar.A01.A00("onGetLaunchReviewFlowInfo", C18N.A1Z());
            C0DX.A09(-263498752, iA034);
            PendingIntent pendingIntent = (PendingIntent) baseBundle.get("confirmation_intent");
            boolean z2 = baseBundle.getBoolean("is_review_no_op");
            AnonymousClass415 anonymousClass4152 = zzhVar.A00;
            zza zzaVar = new zza();
            if (pendingIntent == null) {
                throw AnonymousClass001.A0R("Null pendingIntent");
            }
            zzaVar.A00 = pendingIntent;
            zzaVar.A01 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass4152.A03(zzaVar);
            C0DX.A09(39133478, iA033);
            C0DX.A09(-23023183, iA032);
            z = true;
        } else {
            C0DX.A09(128280352, iA032);
            z = false;
        }
        C0DX.A09(1923544143, iA03);
        return z;
    }
}
