package p000X;

import android.os.RemoteException;
import com.facebook.fbservice.service.ICompletionHandler;
import com.facebook.fbservice.service.OperationResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1El, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1El {
    public C30271My A00;
    public ScheduledExecutorService A01;
    public final int A03;
    public final C1MV A04;
    public final InterfaceC90234Iy A05;
    public final C1GO A06;
    public final C0NH A07;
    public final C28391En A08;
    public final EnumC275419y A09;
    public final C273618z A0A;
    public final C0Js A0B;
    public final C1Em A0C;
    public final C1Ei A0D;
    public final Class A0E;
    public final Set A0H;
    public final C30241Mt A0J;
    public final AtomicBoolean A0I = new AtomicBoolean(false);
    public boolean A02 = false;
    public final LinkedList A0F = new LinkedList();
    public final Map A0G = new HashMap();

    public C1El(C1MV c1mv, InterfaceC90234Iy interfaceC90234Iy, C1GO c1go, C0NH c0nh, C30241Mt c30241Mt, C28391En c28391En, EnumC275419y enumC275419y, C273618z c273618z, C0Js c0Js, C1Em c1Em, C1Ei c1Ei, Class cls, Set set, int i) {
        this.A0E = cls;
        this.A0C = c1Em;
        this.A0H = set;
        this.A08 = c28391En;
        this.A0D = c1Ei;
        this.A05 = interfaceC90234Iy;
        this.A07 = c0nh;
        this.A04 = c1mv;
        this.A0B = c0Js;
        this.A09 = enumC275419y;
        this.A0J = c30241Mt;
        this.A0A = c273618z;
        this.A06 = c1go;
        this.A03 = i;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r14v0 X.1El) */
    public static synchronized void A00(C30271My c30271My, C1El c1El, OperationResult operationResult) {
        synchronized (c1El) {
            C02M.A05("BlueServiceQueue.operationDone", 491031813);
            if (operationResult == null) {
                C18960nH.A0P("BlueServiceQueue", "Null result not allowed! Operation type: %s", c30271My.A08.A05);
            }
            try {
                c30271My.A03 = operationResult;
                c30271My.A00 = c1El.A0B.now();
                C63082tI c63082tIA02 = C1MV.A02(c1El.A04, C0RG.A00, null, "blue_service_execution", false);
                if (c63082tIA02.A0F()) {
                    c63082tIA02.A0D("op_type", c30271My.A08.A05);
                    c63082tIA02.A0B("success", Boolean.valueOf(c30271My.A03.success));
                    c63082tIA02.A0D("error_desc", c30271My.A03.errorDescription);
                    c63082tIA02.A0C("time_ms", Long.valueOf(c30271My.A00 - c30271My.A01));
                    c63082tIA02.A0B("app_backgrounded", Boolean.valueOf(c1El.A06.A0I()));
                    c63082tIA02.A0D("queue_name", c1El.A0E.getSimpleName());
                    EnumC275419y enumC275419y = c1El.A09;
                    c63082tIA02.A0D("thread_pri", enumC275419y.toString());
                    c63082tIA02.A0C("android_thread_pri", Integer.valueOf(enumC275419y.androidThreadPriority));
                    c63082tIA02.A09();
                }
                Map map = c1El.A0G;
                C30251Mw c30251Mw = c30271My.A08;
                map.remove(c30251Mw.A04);
                if (c1El.A00 == c30271My) {
                    c1El.A00 = null;
                }
                Iterator it = c30271My.A05.iterator();
                while (it.hasNext()) {
                    try {
                        ((ICompletionHandler) it.next()).CIW(c30271My.A03);
                    } catch (RemoteException unused) {
                    }
                }
                Iterator it2 = c1El.A0H.iterator();
                while (it2.hasNext()) {
                    ((C4E3) it2.next()).CIX(c30251Mw, c30271My.A04, c1El.A0E, c30271My.A07, c30271My.A01, c30271My.A00);
                }
                c30271My.A05 = null;
                C02M.A00(1703615009);
            } catch (Throwable th) {
                C02M.A00(-1506870666);
                throw th;
            }
        }
    }

    public void A01() {
        if (this.A0I.getAndSet(true)) {
            return;
        }
        this.A01.execute(new Runnable() { // from class: X.5Fo
            public static final String __redex_internal_original_name = "BlueServiceQueue$1";

            @Override // java.lang.Runnable
            public void run() {
                C1El c1El = this.A00;
                ScheduledExecutorService scheduledExecutorService = c1El.A01;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdown();
                }
                C1Ei c1Ei = c1El.A0D;
                synchronized (c1Ei) {
                    if (!C1Ei.A00(c1El)) {
                        if (!c1Ei.A04.remove(c1El)) {
                            C18960nH.A0P("BlueServiceQueueManager", "Unknown queue [%s]", c1El.A0E);
                        }
                        c1Ei.notifyAll();
                    }
                }
            }
        });
    }
}
