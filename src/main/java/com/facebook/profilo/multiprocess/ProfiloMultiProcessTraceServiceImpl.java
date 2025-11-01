package com.facebook.profilo.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.facebook.profilo.ipc.IProfiloMultiProcessTraceListener;
import com.facebook.profilo.ipc.IProfiloMultiProcessTraceService;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.provider.constants.ExternalProviders;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import p000X.C055401p;
import p000X.C0DX;
import p000X.InterfaceC09580Ln;

/* loaded from: classes.dex */
public final class ProfiloMultiProcessTraceServiceImpl extends Binder implements InterfaceC09580Ln, IProfiloMultiProcessTraceService {
    public final SparseArray A00;

    public ProfiloMultiProcessTraceServiceImpl(int i) {
        int iA03 = C0DX.A03(835381719);
        attachInterface(this, "com.facebook.profilo.ipc.IProfiloMultiProcessTraceService");
        C0DX.A09(-1535492582, iA03);
    }

    private void A00(TraceContext traceContext, int i) throws Throwable {
        int i2;
        SparseArray sparseArrayClone;
        int iA03 = C0DX.A03(-1152971675);
        SparseArray sparseArray = this.A00;
        synchronized (sparseArray) {
            try {
                sparseArrayClone = sparseArray.clone();
            } catch (Throwable th) {
                th = th;
                i2 = -486387893;
            }
        }
        int size = sparseArrayClone.size();
        for (int i3 = 0; i3 < size; i3++) {
            IProfiloMultiProcessTraceListener iProfiloMultiProcessTraceListener = (IProfiloMultiProcessTraceListener) sparseArrayClone.valueAt(i3);
            if (iProfiloMultiProcessTraceListener != null) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (traceContext != null) {
                                try {
                                    iProfiloMultiProcessTraceListener.DLG(traceContext.A06);
                                } catch (RemoteException unused) {
                                    synchronized (sparseArray) {
                                        try {
                                            sparseArray.remove(sparseArrayClone.keyAt(i3));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i2 = 946254027;
                                            C0DX.A09(i2, iA03);
                                            throw th;
                                        }
                                    }
                                }
                            }
                        } else if (traceContext != null) {
                            iProfiloMultiProcessTraceListener.onTraceAbort(traceContext);
                        }
                    } else if (traceContext != null) {
                        iProfiloMultiProcessTraceListener.onTraceStop(traceContext);
                    }
                } else if (traceContext != null) {
                    iProfiloMultiProcessTraceListener.onTraceStart(traceContext);
                }
            }
        }
        C0DX.A09(-230244603, iA03);
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceService
    public void Cam(long j, int i) {
        int i2;
        int iA03 = C0DX.A03(1936890469);
        int iA032 = C0DX.A03(-1944644427);
        boolean z = true;
        if (Binder.getCallingUid() != Process.myUid()) {
            z = false;
            Log.e("ProfiloMultiProcessTraceServiceImpl", "UID of caller is different from UID of listener");
        }
        C0DX.A09(-2104514617, iA032);
        if (z) {
            int callingPid = Binder.getCallingPid();
            SparseArray sparseArray = this.A00;
            synchronized (sparseArray) {
                try {
                    if (((IProfiloMultiProcessTraceListener) sparseArray.get(callingPid)) == null) {
                        Log.e("ProfiloMultiProcessTraceServiceImpl", "Unknown listener sent trace abort in secondary");
                        i2 = -773353956;
                    } else {
                        C055401p c055401p = C055401p.A0C;
                        if (c055401p == null) {
                            i2 = 520329523;
                        } else {
                            Iterator it = c055401p.A0B().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                TraceContext traceContext = (TraceContext) it.next();
                                if (traceContext.A06 == j) {
                                    C055401p.A07(c055401p, traceContext.A0B, traceContext.A01, 0, i | Integer.MIN_VALUE, traceContext.A05);
                                    break;
                                }
                            }
                            i2 = 97671473;
                        }
                    }
                } catch (Throwable th) {
                    C0DX.A09(-1332906130, iA03);
                    throw th;
                }
            }
        } else {
            i2 = 1154176488;
        }
        C0DX.A09(i2, iA03);
    }

    @Override // p000X.InterfaceC09580Ln
    @NeverInline
    public void Cap(TraceContext traceContext) {
        int iA03 = C0DX.A03(1254792233);
        A00(traceContext, 0);
        C0DX.A09(749827866, iA03);
    }

    @Override // p000X.InterfaceC09580Ln
    @NeverInline
    public void Caq(TraceContext traceContext) {
        C0DX.A09(476565859, C0DX.A03(-1014289658));
    }

    @Override // com.facebook.profilo.ipc.IProfiloMultiProcessTraceService
    public void CmP(IProfiloMultiProcessTraceListener iProfiloMultiProcessTraceListener) throws Throwable {
        int i;
        int i2;
        int iA03 = C0DX.A03(805729410);
        int iA032 = C0DX.A03(-1944644427);
        boolean z = true;
        if (Binder.getCallingUid() != Process.myUid()) {
            z = false;
            Log.e("ProfiloMultiProcessTraceServiceImpl", "UID of caller is different from UID of listener");
        }
        C0DX.A09(-2104514617, iA032);
        if (z) {
            int callingPid = Binder.getCallingPid();
            SparseArray sparseArray = this.A00;
            synchronized (sparseArray) {
                try {
                    if (sparseArray.get(callingPid) != null) {
                        i2 = 1405122721;
                    } else {
                        sparseArray.put(callingPid, iProfiloMultiProcessTraceListener);
                        C055401p c055401p = C055401p.A0C;
                        if (c055401p == null) {
                            i2 = -1490498473;
                        } else {
                            List<TraceContext> listA0B = c055401p.A0B();
                            if (!listA0B.isEmpty()) {
                                for (TraceContext traceContext : listA0B) {
                                    if ((traceContext.A02 & ExternalProviders.A06.A01) != 0) {
                                        try {
                                            iProfiloMultiProcessTraceListener.onTraceStart(traceContext);
                                        } catch (RemoteException unused) {
                                            synchronized (sparseArray) {
                                                try {
                                                    sparseArray.remove(callingPid);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    i = -165993526;
                                                    C0DX.A09(i, iA03);
                                                    throw th;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            i2 = -1685209922;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = 1276855034;
                }
            }
        } else {
            i2 = -379711468;
        }
        C0DX.A09(i2, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1315957551, C0DX.A03(1431318740));
        return this;
    }

    @Override // p000X.InterfaceC09580Ln
    public void onTraceAbort(TraceContext traceContext) {
        int iA03 = C0DX.A03(704364162);
        A00(traceContext, 2);
        C0DX.A09(-2037965405, iA03);
    }

    @Override // p000X.InterfaceC09580Ln
    public void onTraceStop(TraceContext traceContext) {
        int size;
        int iA03 = C0DX.A03(-790101250);
        A00(traceContext, 1);
        A00(traceContext, 3);
        SparseArray sparseArray = this.A00;
        synchronized (sparseArray) {
            try {
                size = sparseArray.size();
            } catch (Throwable th) {
                C0DX.A09(-1040840966, iA03);
                throw th;
            }
        }
        Buffer buffer = traceContext.A09;
        BufferLogger.writeBytesEntry(buffer, 0, 57, BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, 8126500, 0, 0L), "num_connected_processes"), String.valueOf(size));
        C0DX.A09(-273491228, iA03);
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws Throwable {
        int i3;
        int iA03 = C0DX.A03(-1530826872);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.profilo.ipc.IProfiloMultiProcessTraceService");
                if (i == 1) {
                    CmP(ProfiloMultiProcessTraceListenerImpl.A00(parcel.readStrongBinder()));
                } else if (i == 2) {
                    Cam(parcel.readLong(), parcel.readInt());
                }
                parcel2.writeNoException();
                i3 = 1727197235;
                C0DX.A09(i3, iA03);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.facebook.profilo.ipc.IProfiloMultiProcessTraceService");
                i3 = 8790207;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(-2007215651, iA03);
        return zOnTransact;
    }

    public ProfiloMultiProcessTraceServiceImpl() {
        this(0);
        int iA03 = C0DX.A03(-285691361);
        this.A00 = new SparseArray(0);
        C0DX.A09(-1011155476, iA03);
    }
}
