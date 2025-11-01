package com.facebook.profilo.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener;
import com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener$Stub$Proxy;
import com.facebook.profilo.ipc.IProfiloMultiProcessTraceService;
import com.facebook.profilo.ipc.IProfiloMultiProcessTraceService$Stub$Proxy;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.mmapbuf.core.Buffer;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C055401p;
import p000X.C0DX;
import p000X.C0Mj;
import p000X.C0NV;
import p000X.C24770yZ;

/* loaded from: classes.dex */
public final class ProfiloMultiProcessTraceListenerImpl extends Binder implements C0NV, IProfiloMultiProcessTraceListener {
    public IProfiloMultiProcessTraceService A00;
    public final HashMap A01;

    private synchronized void A01() {
        int iA03 = C0DX.A03(69579572);
        this.A00 = null;
        C0DX.A09(-235434113, iA03);
    }

    public static IProfiloMultiProcessTraceListener A00(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IProfiloMultiProcessTraceListener)) {
            return (IProfiloMultiProcessTraceListener) iInterfaceQueryLocalInterface;
        }
        IProfiloMultiProcessTraceListener$Stub$Proxy iProfiloMultiProcessTraceListener$Stub$Proxy = new IProfiloMultiProcessTraceListener$Stub$Proxy();
        int iA03 = C0DX.A03(-1543957421);
        iProfiloMultiProcessTraceListener$Stub$Proxy.A00 = iBinder;
        C0DX.A09(-1889045360, iA03);
        return iProfiloMultiProcessTraceListener$Stub$Proxy;
    }

    public ProfiloMultiProcessTraceListenerImpl(int i) {
        int iA03 = C0DX.A03(-1700600152);
        attachInterface(this, "com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener");
        C0DX.A09(752003360, iA03);
    }

    private boolean A02() {
        int iA03 = C0DX.A03(1197914342);
        boolean z = true;
        if (Binder.getCallingUid() != Process.myUid()) {
            z = false;
            Log.e("ProfiloMultiProcessTraceListenerImpl", "UID of caller is different from UID of listener");
        }
        C0DX.A09(-547652694, iA03);
        return z;
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener
    public void COA(IProfiloMultiProcessTraceService iProfiloMultiProcessTraceService) {
        int i;
        int iA03 = C0DX.A03(-992970326);
        if (A02()) {
            synchronized (this) {
                try {
                    this.A00 = iProfiloMultiProcessTraceService;
                } catch (Throwable th) {
                    C0DX.A09(-1188091436, iA03);
                    throw th;
                }
            }
            try {
                synchronized (this) {
                    try {
                        this.A00.CmP(this);
                    } finally {
                    }
                }
            } catch (RemoteException unused) {
                A01();
            }
            i = -1144711224;
        } else {
            i = -414715261;
        }
        C0DX.A09(i, iA03);
    }

    @Override // p000X.C0NV
    public void Cat(TraceContext traceContext, int i) {
        int i2;
        int iA03 = C0DX.A03(339504157);
        HashMap map = this.A01;
        synchronized (map) {
            try {
                CountDownLatch countDownLatch = (CountDownLatch) map.get(Long.valueOf(traceContext.A06));
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    map.remove(Long.valueOf(traceContext.A06));
                }
            } catch (Throwable th) {
                C0DX.A09(154389192, iA03);
                throw th;
            }
        }
        try {
        } catch (RemoteException unused) {
            A01();
        }
        synchronized (this) {
            try {
                IProfiloMultiProcessTraceService iProfiloMultiProcessTraceService = this.A00;
                if (iProfiloMultiProcessTraceService == null) {
                    i2 = -2110295355;
                } else {
                    iProfiloMultiProcessTraceService.Cam(traceContext.A06, i);
                    i2 = 119649642;
                }
            } catch (Throwable th2) {
                C0DX.A09(-1800080562, iA03);
                throw th2;
            }
        }
        C0DX.A09(i2, iA03);
    }

    @Override // p000X.C0NV
    public void Cau(TraceContext traceContext) {
        CountDownLatch countDownLatch;
        int i;
        int iA03 = C0DX.A03(936142770);
        long j = traceContext.A06;
        int iA032 = C0DX.A03(-2121771009);
        HashMap map = this.A01;
        synchronized (map) {
            try {
                countDownLatch = (CountDownLatch) map.get(Long.valueOf(j));
            } catch (Throwable th) {
                C0DX.A09(-1039508583, iA032);
                throw th;
            }
        }
        if (countDownLatch == null) {
            i = 1957562891;
        } else {
            countDownLatch.countDown();
            i = 795111174;
        }
        C0DX.A09(i, iA032);
        C0DX.A09(-1763976283, iA03);
    }

    @Override // p000X.C0NV
    public void Cav(TraceContext traceContext, Throwable th) {
        int iA03 = C0DX.A03(1252042321);
        Cat(traceContext, 8);
        C0DX.A09(1764261891, iA03);
    }

    @Override // p000X.C0NV
    public void Caw(TraceContext traceContext) {
        C0DX.A09(217330980, C0DX.A03(-851942497));
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener
    public void DLG(long j) throws Throwable {
        int i;
        Long lValueOf;
        CountDownLatch countDownLatch;
        int i2;
        int iA03 = C0DX.A03(1290806219);
        if (A02()) {
            HashMap map = this.A01;
            synchronized (map) {
                try {
                    lValueOf = Long.valueOf(j);
                    countDownLatch = (CountDownLatch) map.get(lValueOf);
                } catch (Throwable th) {
                    th = th;
                    i = -303834439;
                }
            }
            if (countDownLatch == null) {
                i2 = -1786122101;
            } else {
                try {
                    countDownLatch.await(5L, TimeUnit.MINUTES);
                } catch (Exception unused) {
                }
                synchronized (map) {
                    try {
                        map.remove(lValueOf);
                    } catch (Throwable th2) {
                        th = th2;
                        i = 402003534;
                        C0DX.A09(i, iA03);
                        throw th;
                    }
                }
                i2 = 1508858733;
            }
        } else {
            i2 = 1930330186;
        }
        C0DX.A09(i2, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(2043779956, C0DX.A03(-2001458459));
        return this;
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener
    public void onTraceAbort(TraceContext traceContext) {
        int i;
        int iA03 = C0DX.A03(-1487147206);
        if (A02()) {
            C055401p c055401p = C055401p.A0C;
            if (c055401p == null) {
                i = -181490466;
            } else {
                C055401p.A07(c055401p, Long.valueOf(traceContext.A06), C24770yZ.A00, 0, 2, traceContext.A05);
                HashMap map = this.A01;
                synchronized (map) {
                    try {
                        map.remove(Long.valueOf(traceContext.A06));
                    } catch (Throwable th) {
                        C0DX.A09(-1050354720, iA03);
                        throw th;
                    }
                }
                i = 1140658230;
            }
        } else {
            i = -1773653082;
        }
        C0DX.A09(i, iA03);
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener
    public void onTraceStart(TraceContext traceContext) {
        int i;
        int iA03 = C0DX.A03(96175303);
        if (A02()) {
            C055401p c055401p = C055401p.A0C;
            if (c055401p == null) {
                i = -1199604506;
            } else {
                HashMap map = this.A01;
                synchronized (map) {
                    try {
                        Long lValueOf = Long.valueOf(traceContext.A06);
                        traceContext.A0B = lValueOf;
                        if (map.containsKey(lValueOf)) {
                            i = -1630590431;
                        } else {
                            int i2 = C24770yZ.A00;
                            int i3 = traceContext.A03;
                            Object obj = c055401p.A01.get(i2);
                            if (obj == null) {
                                throw AbstractC10760Rg.A03("Unregistered controller for id = ", i2);
                            }
                            C0Mj c0Mj = (C0Mj) c055401p.A04.get();
                            if (c0Mj == null) {
                                throw AnonymousClass001.A0L("No config available");
                            }
                            Buffer[] bufferArrA08 = C055401p.A08(c0Mj, c055401p, traceContext.A08);
                            long j = traceContext.A06;
                            String str = traceContext.A0D;
                            Object obj2 = traceContext.A0B;
                            long j2 = traceContext.A05;
                            if (C055401p.A06(c055401p, new TraceContext(c0Mj, traceContext.A08, bufferArrA08[0], c055401p.A0A(str), obj, obj2, str, c055401p.A02, bufferArrA08, i2, traceContext.A02, traceContext.A03, traceContext.A00, traceContext.A04, j, j2), i3)) {
                                map.put(Long.valueOf(traceContext.A06), new CountDownLatch(1));
                                i = -1630590431;
                            } else {
                                i = -2115359557;
                            }
                        }
                    } catch (Throwable th) {
                        C0DX.A09(502393630, iA03);
                        throw th;
                    }
                }
            }
        } else {
            i = -1228103772;
        }
        C0DX.A09(i, iA03);
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener
    public void onTraceStop(TraceContext traceContext) {
        int i;
        int iA03 = C0DX.A03(-1949919233);
        if (A02()) {
            C055401p c055401p = C055401p.A0C;
            if (c055401p == null) {
                i = 2030762139;
            } else {
                if (!c055401p.A0F(Long.valueOf(traceContext.A06), C24770yZ.A00, traceContext.A05)) {
                    HashMap map = this.A01;
                    synchronized (map) {
                        try {
                            map.remove(Long.valueOf(traceContext.A06));
                        } catch (Throwable th) {
                            C0DX.A09(1197349285, iA03);
                            throw th;
                        }
                    }
                }
                i = 2128687375;
            }
        } else {
            i = 1377863948;
        }
        C0DX.A09(i, iA03);
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws Throwable {
        int i3;
        IProfiloMultiProcessTraceService iProfiloMultiProcessTraceService;
        int iA03 = C0DX.A03(-1498424839);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener");
                if (i == 1) {
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder == null) {
                        iProfiloMultiProcessTraceService = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.facebook.profilo.ipc.IProfiloMultiProcessTraceService");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IProfiloMultiProcessTraceService)) {
                            IProfiloMultiProcessTraceService$Stub$Proxy iProfiloMultiProcessTraceService$Stub$Proxy = new IProfiloMultiProcessTraceService$Stub$Proxy();
                            int iA032 = C0DX.A03(-1878909366);
                            iProfiloMultiProcessTraceService$Stub$Proxy.A00 = strongBinder;
                            C0DX.A09(2058609843, iA032);
                            iProfiloMultiProcessTraceService = iProfiloMultiProcessTraceService$Stub$Proxy;
                        } else {
                            iProfiloMultiProcessTraceService = (IProfiloMultiProcessTraceService) iInterfaceQueryLocalInterface;
                        }
                    }
                    COA(iProfiloMultiProcessTraceService);
                } else if (i == 2) {
                    onTraceStart((TraceContext) AnonymousClass002.A07(parcel, TraceContext.CREATOR));
                } else if (i == 3) {
                    onTraceStop((TraceContext) AnonymousClass002.A07(parcel, TraceContext.CREATOR));
                } else if (i == 4) {
                    onTraceAbort((TraceContext) AnonymousClass002.A07(parcel, TraceContext.CREATOR));
                } else if (i == 5) {
                    DLG(parcel.readLong());
                }
                parcel2.writeNoException();
                i3 = 1294838050;
                C0DX.A09(i3, iA03);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener");
                i3 = -436317488;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(1964285259, iA03);
        return zOnTransact;
    }

    public ProfiloMultiProcessTraceListenerImpl() {
        this(0);
        int iA03 = C0DX.A03(-1288247727);
        this.A01 = AnonymousClass001.A0w();
        C0DX.A09(1858616048, iA03);
    }
}
