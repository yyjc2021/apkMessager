package com.google.android.play.integrity.internal;

import android.os.BaseBundle;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.play.core.integrity.BinderC0393s;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.C18N;
import p000X.C46522MDd;
import p000X.M82;
import p000X.MDo;
import p000X.NFU;
import redex.C$StoreFenceHelper;

/* renamed from: com.google.android.play.integrity.internal.b */
/* loaded from: classes9.dex */
public abstract class AbstractBinderC0394b extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(-1313686943, C0DX.A03(163954456));
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        int i3;
        int iA03 = C0DX.A03(277221383);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(487345273, iA03);
            return true;
        }
        BinderC0393s binderC0393s = (BinderC0393s) this;
        int iA032 = C0DX.A03(1735054892);
        if (i == 2) {
            BaseBundle baseBundle = (BaseBundle) AbstractC44813L6s.A07(parcel, Bundle.CREATOR);
            int iDataAvail = parcel.dataAvail();
            if (iDataAvail > 0) {
                throw AbstractC44812L6r.A0E(iDataAvail);
            }
            int iA033 = C0DX.A03(-1001810849);
            NFU nfu = binderC0393s.A02.A01;
            AnonymousClass415 anonymousClass415 = binderC0393s.A00;
            Object obj = nfu.A07;
            synchronized (obj) {
                nfu.A0A.remove(anonymousClass415);
            }
            synchronized (obj) {
                AtomicInteger atomicInteger = nfu.A0B;
                if (atomicInteger.get() <= 0 || atomicInteger.decrementAndGet() <= 0) {
                    nfu.A01().post(new MDo(nfu));
                } else {
                    nfu.A06.A00("Leaving the connection open for other ongoing calls.", C18N.A1Z());
                }
            }
            binderC0393s.A01.A00("onRequestIntegrityToken", C18N.A1Z());
            int i4 = baseBundle.getInt("error");
            if (i4 != 0) {
                anonymousClass415.A04(new M82(i4, null));
                i3 = -1670897561;
            } else {
                String string = baseBundle.getString("token");
                if (string == null) {
                    anonymousClass415.A04(new M82(-100, null));
                    i3 = 360108791;
                } else {
                    C46522MDd c46522MDd = new C46522MDd();
                    c46522MDd.A00 = string;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass415.A03(c46522MDd);
                    i3 = 1453337108;
                }
            }
            C0DX.A09(i3, iA033);
            C0DX.A09(-2013443003, iA032);
            z = true;
        } else {
            C0DX.A09(-1004332104, iA032);
            z = false;
        }
        C0DX.A09(1606579641, iA03);
        return z;
    }
}
