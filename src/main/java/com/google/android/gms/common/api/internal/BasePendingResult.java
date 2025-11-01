package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.location.LocationSettingsResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC36435HSq;
import p000X.AbstractC49887O2o;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1ZW;
import p000X.C47864MpZ;
import p000X.C48295Myn;
import p000X.C4JL;
import p000X.C50281OKc;
import p000X.L7H;
import p000X.M8L;
import p000X.M8N;
import p000X.M8O;
import p000X.M8P;
import p000X.MBW;
import p000X.MDK;
import p000X.MYS;
import p000X.O3K;
import p000X.OSJ;
import p000X.OVG;
import p000X.OVH;
import redex.C$StoreFenceHelper;

@KeepName
/* loaded from: classes9.dex */
public abstract class BasePendingResult extends MYS {
    public static final ThreadLocal A0D = new C50281OKc();
    public C4JL A00;
    public OVH A01;
    public Status A02;
    public boolean A03;
    public boolean A05;
    public final MBW A06;
    public final WeakReference A08;
    public volatile boolean A0C;

    @KeepName
    public C48295Myn resultGuardian;
    public final Object A07 = AnonymousClass001.A0S();
    public final CountDownLatch A0A = new CountDownLatch(1);
    public final ArrayList A09 = AnonymousClass001.A0t();
    public final AtomicReference A0B = new AtomicReference();
    public boolean A04 = false;

    public BasePendingResult(L7H l7h) {
        this.A06 = new MBW(l7h != null ? l7h.A03() : Looper.getMainLooper());
        this.A08 = AbstractC93734aB.A1C(l7h);
    }

    public static final C4JL A00(BasePendingResult basePendingResult) {
        C4JL c4jl;
        synchronized (basePendingResult.A07) {
            C1ZW.A09(!basePendingResult.A0C, "Result has already been consumed.");
            C1ZW.A09(A03(basePendingResult), "Result is not ready.");
            c4jl = basePendingResult.A00;
            basePendingResult.A00 = null;
            basePendingResult.A01 = null;
            basePendingResult.A0C = true;
        }
        C47864MpZ c47864MpZ = (C47864MpZ) basePendingResult.A0B.getAndSet(null);
        if (c47864MpZ != null) {
            c47864MpZ.A00.A01.remove(basePendingResult);
        }
        C1ZW.A02(c4jl);
        return c4jl;
    }

    public static void A01(C4JL c4jl) {
        if (c4jl instanceof OSJ) {
            try {
                DataHolder dataHolder = ((AbstractC49887O2o) ((OSJ) c4jl)).A00;
                if (dataHolder != null) {
                    dataHolder.close();
                }
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(String.valueOf(c4jl))), e);
            }
        }
    }

    private final void A02(C4JL c4jl) {
        this.A00 = c4jl;
        this.A02 = c4jl.BFZ();
        this.A0A.countDown();
        if (this.A03) {
            this.A01 = null;
        } else {
            OVH ovh = this.A01;
            if (ovh != null) {
                MBW mbw = this.A06;
                mbw.removeMessages(2);
                C18N.A1C(mbw, AbstractC36435HSq.A0e(ovh, A00(this)), 1);
            } else if (this.A00 instanceof OSJ) {
                this.resultGuardian = new C48295Myn(this);
            }
        }
        ArrayList arrayList = this.A09;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((OVG) arrayList.get(i)).BwQ(this.A02);
        }
        arrayList.clear();
    }

    public static final boolean A03(BasePendingResult basePendingResult) {
        return basePendingResult.A0A.getCount() == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4JL A06(Status status) {
        LocationSettingsResult locationSettingsResult;
        if (this instanceof M8P) {
            return ((M8P) this).A00;
        }
        if (!(this instanceof M8O)) {
            if (this instanceof MDK) {
                O3K o3k = new O3K();
                o3k.A00 = status;
                o3k.A01 = null;
                locationSettingsResult = o3k;
            } else if (this instanceof M8N) {
                LocationSettingsResult locationSettingsResult2 = new LocationSettingsResult();
                locationSettingsResult2.A00 = status;
                locationSettingsResult2.A01 = null;
                locationSettingsResult = locationSettingsResult2;
            } else {
                boolean z = this instanceof M8L;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return locationSettingsResult;
        }
        return status;
    }

    public void A07() {
        synchronized (this.A07) {
            if (!this.A03 && !this.A0C) {
                A01(this.A00);
                this.A03 = true;
                A02(A06(Status.A04));
            }
        }
    }

    public final void A08() {
        boolean z = true;
        if (!this.A04 && !AnonymousClass001.A1U(A0D.get())) {
            z = false;
        }
        this.A04 = z;
    }

    public final void A09(C4JL c4jl) {
        synchronized (this.A07) {
            if (this.A05 || this.A03) {
                A01(c4jl);
            } else {
                A03(this);
                C1ZW.A09(!A03(this), "Results have already been set");
                C1ZW.A09(!this.A0C, "Result has already been consumed");
                A02(c4jl);
            }
        }
    }

    @Deprecated
    public final void A0A(Status status) {
        synchronized (this.A07) {
            if (!A03(this)) {
                A09(A06(status));
                this.A05 = true;
            }
        }
    }
}
