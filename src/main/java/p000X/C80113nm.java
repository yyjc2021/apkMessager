package p000X;

import android.os.Looper;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3nm */
/* loaded from: classes3.dex */
public final class C80113nm extends HTN {
    public Function1 A00;
    public final long A01;
    public final C80173ns A02;
    public final AnonymousClass473 A03;
    public final String A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final Function0 A07;
    public final Function1 A08;
    public final Function1 A09;
    public final C80003nb A0A;
    public final boolean A0B;
    public volatile boolean A0C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C80113nm(C80003nb c80003nb, AnonymousClass473 anonymousClass473, String str, Function0 function0, InterfaceC44594KzE interfaceC44594KzE, boolean z) {
        super(interfaceC44594KzE);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(interfaceC44594KzE, 2);
        this.A07 = function0;
        this.A00 = new C22477AmH(18, this, interfaceC44594KzE);
        this.A08 = new C22477AmH(19, this, interfaceC44594KzE);
        this.A09 = new C22477AmH(20, this, interfaceC44594KzE);
        this.A04 = str;
        this.A03 = anonymousClass473;
        this.A0B = z;
        this.A0A = c80003nb;
        this.A06 = AnonymousClass016.A01(C80123nn.A00);
        C03b c03bA01 = AnonymousClass016.A01(C80133no.A00);
        this.A05 = c03bA01;
        this.A02 = new C80173ns(c80003nb, (Executor) c03bA01.getValue());
        this.A01 = AwakeTimeSinceBootClock.INSTANCE.now();
    }

    public final AnonymousClass473 A00() {
        AnonymousClass473 anonymousClass473 = this.A03;
        if (anonymousClass473 != null) {
            return anonymousClass473;
        }
        throw AnonymousClass001.A0P("RpStore is not initialized with a valid userSession. Ensure RpStores.getStoreForLocalCallId is called with a valid user session for first-time use of RpStore for a call.");
    }

    public final Function0 A01(Function1 function1, boolean z) {
        int iIncrementAndGet;
        Function0 c4me;
        int i;
        C02M.A05("RpStore.subscribe", -1484224524);
        try {
            C80003nb c80003nb = this.A0A;
            if (c80003nb != null) {
                iIncrementAndGet = c80003nb.A01.incrementAndGet();
                QuickPerformanceLogger quickPerformanceLogger = c80003nb.A00;
                quickPerformanceLogger.markerStart(16263703, iIncrementAndGet);
                quickPerformanceLogger.markerAnnotate(16263703, iIncrementAndGet, "is_sync", false);
                quickPerformanceLogger.markerAnnotate(16263703, iIncrementAndGet, "subscribe_from_thread", Thread.currentThread().getName());
            } else {
                iIncrementAndGet = -1;
            }
            if (A02()) {
                C78333kU.A00.A06("RpStore", "subscribe called on finalized RpStore. No updates will be provided.", null);
                if (c80003nb != null) {
                    c80003nb.A00.markerPoint(16263703, iIncrementAndGet, "subscribe_on_finalized");
                }
                if (c80003nb != null) {
                    c80003nb.A00.markerEnd(16263703, iIncrementAndGet, (short) 2);
                }
                c4me = AbstractC204609nO.A00;
                i = -439180902;
            } else {
                if (this.A0B) {
                    C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper());
                }
                final C189608wU c189608wU = new C189608wU(iIncrementAndGet);
                function1.invoke(c189608wU);
                if (z) {
                    if (c80003nb != null) {
                        c80003nb.A00.markerPoint(16263703, iIncrementAndGet, "trigger_on_subscribe_start");
                    }
                    ((Executor) this.A05.getValue()).execute(new Runnable(this) { // from class: X.8NY
                        public static final String __redex_internal_original_name = "RpStore$subscribe$1";
                        public final /* synthetic */ C80113nm A00;

                        {
                            this.A00 = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C189608wU c189608wU2 = c189608wU;
                            C80023nd c80023nd = (C80023nd) this.A00.AqB().invoke();
                            C24750yX.A0G(c80023nd, 0);
                            for (Map.Entry entry : c189608wU2.A04.entrySet()) {
                                Object key = entry.getKey();
                                C24750yX.A0C(key);
                                Class cls = (Class) key;
                                InterfaceC21885Ac4 interfaceC21885Ac4 = (InterfaceC21885Ac4) entry.getValue();
                                if (interfaceC21885Ac4 != null) {
                                    C189608wU.A00(interfaceC21885Ac4, c80023nd, c80023nd.A00(cls));
                                }
                            }
                            for (Map.Entry entry2 : c189608wU2.A03.entrySet()) {
                                Object key2 = entry2.getKey();
                                C24750yX.A0C(key2);
                                List<Function1> list = (List) entry2.getValue();
                                Object objA00 = c80023nd.A00((Class) key2);
                                if (list == null) {
                                    C24750yX.A0F(list);
                                }
                                for (Function1 function12 : list) {
                                    InterfaceC21885Ac4 interfaceC21885Ac42 = (InterfaceC21885Ac4) c189608wU2.A05.get(function12);
                                    if (interfaceC21885Ac42 != null) {
                                        C189608wU.A00(interfaceC21885Ac42, c80023nd, objA00 == null ? null : function12.invoke(objA00));
                                    }
                                }
                            }
                            C8US c8us = c189608wU2.A00;
                            if (c8us != null) {
                                c8us.BUh(c80023nd);
                            }
                        }
                    });
                    if (c80003nb != null) {
                        c80003nb.A00.markerPoint(16263703, iIncrementAndGet, "trigger_on_subscribe_end");
                    }
                }
                this.A00.invoke(new C189618wV(c189608wU));
                c4me = new C4ME(4, c189608wU, this);
                i = 1286764586;
            }
            C02M.A00(i);
            return c4me;
        } catch (Throwable th) {
            C02M.A00(-864865470);
            throw th;
        }
    }

    public final boolean A02() {
        if (equals(AbstractC79973nY.A02)) {
            return true;
        }
        return this.A0C && AbstractC79983nZ.A00().A01;
    }

    @Override // p000X.InterfaceC44594KzE
    public Function1 AkA() {
        return this.A00;
    }

    @Override // p000X.HTN, p000X.InterfaceC44594KzE
    public Function0 AqB() {
        Function0 function0 = this.A07;
        if (function0 != null) {
            return function0;
        }
        throw AnonymousClass001.A0P("IllegalState - AtomicStateOverrideForGetState is null");
    }

    @Override // p000X.InterfaceC44594KzE
    public Function1 B9u() {
        return this.A08;
    }

    @Override // p000X.InterfaceC44594KzE
    public Function1 BGd() {
        return this.A09;
    }

    @Override // p000X.InterfaceC44594KzE
    public void CyV(Function1 function1) {
        C24750yX.A0G(function1, 0);
        this.A00 = function1;
    }

    public String toString() {
        return AbstractC10760Rg.A0Z("RpStore-", this.A04);
    }
}
