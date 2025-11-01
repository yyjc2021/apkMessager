package p000X;

import android.content.Context;
import android.location.LocationManager;
import android.os.Handler;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.2lr */
/* loaded from: classes2.dex */
public final class C59202lr {
    public static final ImmutableSet A0M = ImmutableSet.A03("gps", "network");
    public long A00 = Long.MIN_VALUE;
    public Context A01;
    public PhoneStateListener A02;
    public SignalStrength A03;
    public final Context A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final ArrayList A09;
    public final Map A0A;
    public final Set A0B;
    public final AtomicReference A0C;
    public volatile int A0D;
    public volatile String A0E;
    public volatile String A0F;
    public volatile String A0G;
    public volatile String A0H;
    public volatile String A0I;
    public volatile String A0J;
    public volatile String A0K;
    public volatile boolean A0L;

    public C59202lr() {
        this.A04 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A07 = new C271918d(16418);
        this.A08 = new C271818c(131193);
        this.A05 = new C271818c(65750);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = contextA00;
        this.A06 = new C27801Bb(contextA00, 131202);
        this.A0L = false;
        this.A0A = Collections.synchronizedMap(new C06A(1));
        this.A0B = new CopyOnWriteArraySet();
        this.A09 = new ArrayList();
        this.A0C = new AtomicReference();
    }

    public static void A00(FbUserSession fbUserSession, C59202lr c59202lr) {
        if (c59202lr.A0L) {
            return;
        }
        synchronized (c59202lr) {
            if (!c59202lr.A0L) {
                A02(c59202lr);
                ((Handler) c59202lr.A07.get()).post(C0w1.A01(new Runnable() { // from class: X.2mp
                    public static final String __redex_internal_original_name = "CarrierMonitor$$ExternalSyntheticLambda0";
                    public final /* synthetic */ FbUserSession A00;
                    public final /* synthetic */ C59202lr A01;

                    public /* synthetic */ RunnableC59492mp(FbUserSession fbUserSession2, C59202lr c59202lr2) {
                        c59202lr = c59202lr2;
                        fbUserSession = fbUserSession2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C59202lr c59202lr2 = c59202lr;
                        FbUserSession fbUserSession2 = fbUserSession;
                        try {
                            if (c59202lr2.A04.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                                C59202lr.A01(fbUserSession2, c59202lr2, 17);
                            } else {
                                C59202lr.A01(fbUserSession2, c59202lr2, 1);
                            }
                        } catch (RuntimeException unused) {
                            C59202lr.A01(fbUserSession2, c59202lr2, 1);
                        }
                    }
                }, "CarrierMonitor", 0));
                c59202lr2.A0L = true;
            }
        }
    }

    public static void A01(FbUserSession fbUserSession, C59202lr c59202lr, int i) {
        ((C56952gp) c59202lr.A08.get()).A09(new C2mw(fbUserSession, c59202lr, C1CO.A08()), i);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.2lr) */
    public static synchronized void A02(C59202lr c59202lr) {
        synchronized (c59202lr) {
            C0M4 c0m4 = c59202lr.A08;
            String networkOperator = ((C56952gp) c0m4.get()).A00.getNetworkOperator();
            if (networkOperator == null) {
                networkOperator = "";
            }
            c59202lr.A0J = networkOperator;
            String simOperator = ((C56952gp) c0m4.get()).A00.getSimOperator();
            if (simOperator == null) {
                simOperator = "";
            }
            c59202lr.A0K = simOperator;
            c59202lr.A0I = "";
            c59202lr.A0H = "";
            c59202lr.A0E = "";
            c59202lr.A0G = "";
            c59202lr.A0F = "";
            c59202lr.A0D = 0;
            ReqContext reqContextA04 = C03H.A04("CarrierMonitor", 0);
            try {
                ((Handler) c59202lr.A07.get()).post(C0w1.A01(new Runnable() { // from class: X.2mo
                    public static final String __redex_internal_original_name = "CarrierMonitor$$ExternalSyntheticLambda2";

                    public /* synthetic */ RunnableC59482mo() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicReference atomicReference;
                        C59202lr c59202lr2 = this.A00;
                        ImmutableSet immutableSet = C59202lr.A0M;
                        synchronized (c59202lr2) {
                            atomicReference = c59202lr2.A0C;
                            atomicReference.set(null);
                            ArrayList arrayList = c59202lr2.A09;
                            arrayList.clear();
                            try {
                                try {
                                    Context context = c59202lr2.A04;
                                    if (context.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0 || context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                                        C4GG it = C59202lr.A0M.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            if (((LocationManager) c59202lr2.A06.get()).isProviderEnabled(AnonymousClass001.A0h(it))) {
                                                atomicReference.set(((C56952gp) c59202lr2.A08.get()).A07("CarrierMonitor"));
                                                break;
                                            }
                                        }
                                    }
                                } catch (RuntimeException unused) {
                                }
                                C1BN.A0B();
                                C56952gp c56952gp = (C56952gp) c59202lr2.A08.get();
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                List<CellInfo> listA08 = c56952gp.A08("CarrierMonitor");
                                if (listA08 != null) {
                                    for (CellInfo cellInfo : listA08) {
                                        if (cellInfo.isRegistered()) {
                                            arrayListA0t.add(cellInfo);
                                        }
                                    }
                                }
                                arrayList.addAll(arrayListA0t);
                            } catch (SecurityException unused2) {
                            }
                        }
                        CellLocation cellLocation = (CellLocation) atomicReference.get();
                        if (cellLocation != null) {
                            if (!(cellLocation instanceof CdmaCellLocation)) {
                                if (cellLocation instanceof GsmCellLocation) {
                                    GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                                    c59202lr2.A0D = 1;
                                    String string = Integer.toString(gsmCellLocation.getLac());
                                    if (string == null) {
                                        string = "";
                                    }
                                    c59202lr2.A0G = string;
                                    String string2 = Integer.toString(gsmCellLocation.getCid());
                                    if (string2 == null) {
                                        string2 = "";
                                    }
                                    c59202lr2.A0F = string2;
                                    return;
                                }
                                return;
                            }
                            CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                            c59202lr2.A0D = 2;
                            String string3 = Integer.toString(cdmaCellLocation.getSystemId());
                            if (string3 == null) {
                                string3 = "";
                            }
                            c59202lr2.A0I = string3;
                            String string4 = Integer.toString(cdmaCellLocation.getNetworkId());
                            if (string4 == null) {
                                string4 = "";
                            }
                            c59202lr2.A0H = string4;
                            String string5 = Integer.toString(cdmaCellLocation.getBaseStationId());
                            if (string5 == null) {
                                string5 = "";
                            }
                            c59202lr2.A0E = string5;
                        }
                    }
                }, "CarrierMonitor", 0));
                if (reqContextA04 != null) {
                    reqContextA04.close();
                }
            } finally {
            }
        }
    }

    public String A03() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A00(C1BN.A06(interfaceC90234Iy), this);
        return this.A0J;
    }

    public String A04() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A00(C1BN.A06(interfaceC90234Iy), this);
        return this.A0I;
    }

    public String A05() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A00(C1BN.A06(interfaceC90234Iy), this);
        return this.A0K;
    }

    public void A06() {
        Set set = this.A0B;
        synchronized (set) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((InterfaceC879947z) it.next()).Btu();
            }
        }
    }
}
