package com.facebook.common.connectionstatus;

import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC112905Ra;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CI;
import p000X.C1CO;
import p000X.C1Dq;
import p000X.C1GO;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C27801Bb;
import p000X.C28051Cd;
import p000X.C45R;
import p000X.C48c;
import p000X.C49Y;
import p000X.C4C5;
import p000X.C4DX;
import p000X.C4JC;
import p000X.C4M0;
import p000X.C57662i9;
import p000X.C57672iA;
import p000X.C62222rs;
import p000X.C99604kz;
import p000X.EnumC57652i8;
import p000X.InterfaceC09450Kv;
import p000X.InterfaceC90234Iy;
import p000X.RunnableC57642i7;

/* loaded from: classes2.dex */
public final class FbDataConnectionManager implements C4C5, C4M0 {
    public long A00;
    public Context A01;
    public final RunnableC57642i7 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07 = new C271818c(65824);
    public final C0M4 A08;
    public final C0M4 A09;
    public final InterfaceC09450Kv A0A;
    public final AtomicReference A0B;
    public final AtomicReference A0C;
    public final C0M4 A0D;
    public volatile NetworkInfo A0E;
    public volatile boolean A0F;

    public FbDataConnectionManager() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = contextA00;
        this.A04 = new C27801Bb(contextA00, 65619);
        this.A08 = new C271818c(16429);
        this.A05 = new C271818c(16832);
        this.A09 = new C271818c(65827);
        this.A06 = new C271818c(66437);
        this.A0D = new C271818c(16424);
        this.A03 = new C271818c(65725);
        this.A02 = new Runnable() { // from class: X.2i7
            public static final String __redex_internal_original_name = "FbDataConnectionManager$ConnectionQualityResetRunnable";

            public RunnableC57642i7() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FbDataConnectionManager fbDataConnectionManager = this.A00;
                if (((C1GO) fbDataConnectionManager.A03.get()).A0I()) {
                    AtomicReference atomicReference = fbDataConnectionManager.A0B;
                    EnumC57652i8 enumC57652i8 = EnumC57652i8.A07;
                    atomicReference.set(enumC57652i8);
                    fbDataConnectionManager.A0C.set(enumC57652i8);
                    C57672iA c57672iA = (C57672iA) fbDataConnectionManager.A09.get();
                    synchronized (c57672iA) {
                        C45R c45r = c57672iA.A00;
                        if (c45r != null) {
                            c45r.reset();
                        }
                        c57672iA.A05.set(enumC57652i8);
                    }
                    C57662i9 c57662i9 = (C57662i9) fbDataConnectionManager.A05.get();
                    C45R c45r2 = c57662i9.A00;
                    if (c45r2 != null) {
                        c45r2.reset();
                    }
                    c57662i9.A05.set(enumC57652i8);
                    FbDataConnectionManager.A01(fbDataConnectionManager);
                }
            }
        };
        EnumC57652i8 enumC57652i8 = EnumC57652i8.A07;
        this.A0B = new AtomicReference(enumC57652i8);
        this.A0C = new AtomicReference(enumC57652i8);
        this.A0F = false;
        this.A0E = null;
        this.A00 = -1L;
        this.A0A = new C62222rs(this, 0);
    }

    private NetworkInfo A00() {
        if (this.A0E == null) {
            this.A0E = ((FbNetworkManager) this.A07.get()).A0A();
        }
        return this.A0E;
    }

    public static void A01(FbDataConnectionManager fbDataConnectionManager) {
        C0M4 c0m4 = fbDataConnectionManager.A04;
        if (c0m4.get() != null) {
            Intent intent = new Intent();
            intent.setAction("com.facebook.common.connectionstatus.FbDataConnectionManager.DATA_CONNECTION_STATE_CHANGE").putExtra("com.facebook.common.connectionstatus.FbDataConnectionManager.BANDWIDTH_STATE", (Serializable) fbDataConnectionManager.A0B.get()).putExtra("com.facebook.common.connectionstatus.FbDataConnectionManager.LATENCY_STATE", (Serializable) fbDataConnectionManager.A0C.get()).putExtra("com.facebook.common.connectionstatus.FbDataConnectionManager.CONNECTION_STATE", ((FbNetworkManager) fbDataConnectionManager.A07.get()).A0R());
            ((C49Y) c0m4.get()).Cur(intent);
        }
        C99604kz c99604kz = (C99604kz) fbDataConnectionManager.A06.get();
        String strA07 = fbDataConnectionManager.A07();
        Object obj = fbDataConnectionManager.A0B.get();
        EnumC57652i8 enumC57652i8 = (EnumC57652i8) fbDataConnectionManager.A0C.get();
        ((FbNetworkManager) fbDataConnectionManager.A07.get()).A0R();
        ((C1GO) fbDataConnectionManager.A03.get()).A0I();
        C24750yX.A0G(obj, 1);
        C24750yX.A0G(enumC57652i8, 2);
        EnumC57652i8 enumC57652i82 = EnumC57652i8.A07;
        if (!obj.equals(enumC57652i82)) {
            ConcurrentMap concurrentMap = c99604kz.A02;
            if (!obj.equals(concurrentMap.get(strA07))) {
                concurrentMap.put(strA07, obj);
                C4JC c4jcA06 = C99604kz.A03.A06(strA07);
                C24750yX.A0C(c4jcA06);
                C48c c48cEdit = ((FbSharedPreferences) c99604kz.A00.A00.get()).edit();
                c48cEdit.CkF((C28051Cd) c4jcA06, obj.toString());
                c48cEdit.commit();
            }
        }
        if (enumC57652i8 != enumC57652i82) {
            ConcurrentMap concurrentMap2 = c99604kz.A01;
            if (enumC57652i8 != concurrentMap2.get(strA07)) {
                concurrentMap2.put(strA07, enumC57652i8);
                C4JC c4jcA062 = C99604kz.A04.A06(strA07);
                C24750yX.A0C(c4jcA062);
                C48c c48cEdit2 = ((FbSharedPreferences) c99604kz.A00.A00.get()).edit();
                c48cEdit2.CkF((C28051Cd) c4jcA062, enumC57652i8.name());
                c48cEdit2.commit();
            }
        }
    }

    @NeverInline
    public double A02() {
        double dAal;
        C57662i9 c57662i9 = (C57662i9) this.A05.get();
        synchronized (c57662i9) {
            C45R c45r = c57662i9.A00;
            dAal = c45r == null ? -1.0d : c45r.Aal();
        }
        return dAal;
    }

    @NeverInline
    public double A03() {
        C45R c45r = ((C57672iA) this.A09.get()).A00;
        if (c45r != null) {
            return c45r.Aal();
        }
        return -1.0d;
    }

    public EnumC57652i8 A04() {
        A08();
        return (EnumC57652i8) this.A0B.get();
    }

    public EnumC57652i8 A05() {
        A08();
        return (EnumC57652i8) this.A0C.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0074 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC57652i8 A06() {
        NetworkInfo networkInfoA00;
        A08();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (jElapsedRealtime - this.A00 <= 10000) {
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310345011429645L) && (networkInfoA00 = A00()) != null) {
                networkInfoA00.getType();
            }
            return EnumC57652i8.A03;
        }
        A08();
        EnumC57652i8 enumC57652i8A04 = A04();
        EnumC57652i8 enumC57652i8 = EnumC57652i8.A07;
        if (enumC57652i8A04 != enumC57652i8) {
            if (enumC57652i8A04 != enumC57652i8) {
                return enumC57652i8A04;
            }
        } else if (A00() != null) {
            C99604kz c99604kz = (C99604kz) this.A06.get();
            String strA07 = A07();
            ConcurrentMap concurrentMap = c99604kz.A02;
            if (concurrentMap.containsKey(strA07)) {
                Object obj = concurrentMap.get(strA07);
                C24750yX.A0F(obj);
                enumC57652i8A04 = (EnumC57652i8) obj;
            } else {
                C4JC c4jcA06 = C99604kz.A03.A06(strA07);
                C24750yX.A0C(c4jcA06);
                String strBGH = ((FbSharedPreferences) c99604kz.A00.A00.get()).BGH((C28051Cd) c4jcA06);
                if (strBGH == null) {
                    strBGH = "";
                }
                enumC57652i8A04 = enumC57652i8;
                if (strBGH.length() != 0) {
                    try {
                        enumC57652i8A04 = EnumC57652i8.valueOf(strBGH);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                concurrentMap.put(strA07, enumC57652i8A04);
            }
            if (enumC57652i8A04 != enumC57652i8) {
            }
        }
        A08();
        NetworkInfo networkInfoA002 = A00();
        return networkInfoA002 != null ? AbstractC112905Ra.A01(networkInfoA002.getType(), networkInfoA002.getSubtype()) ? EnumC57652i8.A06 : EnumC57652i8.A04 : enumC57652i8;
    }

    public String A07() {
        NetworkInfo networkInfoA00 = A00();
        if (networkInfoA00 == null) {
            return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        int type = networkInfoA00.getType();
        return type != 0 ? type == 1 ? ((FbNetworkManager) this.A07.get()).A0Q() ? "HOTSPOT" : "WIFI" : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : AbstractC112905Ra.A00(networkInfoA00.getSubtype());
    }

    public void A08() {
        if (this.A0F || ((C1CI) this.A0D.get()).A0A()) {
            return;
        }
        synchronized (this) {
            if (!this.A0F) {
                ((C19p) C272118f.A01(66011)).A02();
                AtomicReference atomicReference = this.A0B;
                C57662i9 c57662i9 = (C57662i9) this.A05.get();
                List list = c57662i9.A04;
                synchronized (list) {
                    list.add(this);
                }
                atomicReference.set((EnumC57652i8) c57662i9.A05.get());
                AtomicReference atomicReference2 = this.A0C;
                C57672iA c57672iA = (C57672iA) this.A09.get();
                c57672iA.A04.add(this);
                Object obj = c57672iA.A05.get();
                C24750yX.A0C(obj);
                atomicReference2.set((EnumC57652i8) obj);
                C0M4 c0m4 = this.A04;
                if (c0m4.get() != null) {
                    this.A00 = SystemClock.elapsedRealtime();
                    C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) c0m4.get()));
                    c1Dq.A05(this.A0A, "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                    c1Dq.A02().Cm1();
                }
                this.A0F = true;
            }
        }
    }

    @Override // p000X.C4M0
    public void Br4(EnumC57652i8 enumC57652i8) {
        this.A0B.set(enumC57652i8);
        A01(this);
    }

    @Override // p000X.C4C5
    public void CBP(EnumC57652i8 enumC57652i8) {
        this.A0C.set(enumC57652i8);
        A01(this);
    }
}
