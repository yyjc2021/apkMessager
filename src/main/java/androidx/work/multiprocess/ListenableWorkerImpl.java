package androidx.work.multiprocess;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.work.WorkerParameters;
import androidx.work.multiprocess.IWorkManagerImplCallback;
import androidx.work.multiprocess.ListenableWorkerImpl;
import androidx.work.multiprocess.parcelable.ParcelableInterruptRequest;
import androidx.work.multiprocess.parcelable.ParcelableRemoteWorkRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkerParameters;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p000X.AbstractC102594qe;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.C0AQ;
import p000X.C0DX;
import p000X.C101804pE;
import p000X.C101854pJ;
import p000X.C101944pS;
import p000X.C102044pc;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C28929Dj5;
import p000X.C29050DmC;
import p000X.C2tq;
import p000X.C5KP;
import p000X.D2R;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC161337gx;
import p000X.InterfaceC50426OSe;
import p000X.InterfaceC50427OSf;
import p000X.InterfaceC880948m;
import p000X.L7v;
import p000X.N4E;
import p000X.OEO;
import p000X.OGK;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ListenableWorkerImpl extends Binder implements IListenableWorkerImpl {
    public static byte[] A06;
    public static final Object A07;
    public Context A00;
    public C101944pS A01;
    public InterfaceC50426OSe A02;
    public InterfaceC50427OSf A03;
    public InterfaceC161337gx A04;
    public Map A05;

    static {
        C101804pE.A00("WM-RemoteWorker ListenableWorkerImpl");
        A06 = new byte[0];
        A07 = AnonymousClass001.A0S();
    }

    public ListenableWorkerImpl() {
        int iA03 = C0DX.A03(-11090423);
        attachInterface(this, IListenableWorkerImpl.A00);
        C0DX.A09(-1523677328, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // androidx.work.multiprocess.IListenableWorkerImpl
    public void BUT(final IWorkManagerImplCallback iWorkManagerImplCallback, byte[] bArr) {
        final InterfaceC880948m interfaceC880948m;
        int iA03 = C0DX.A03(1868950466);
        try {
            ParcelableInterruptRequest parcelableInterruptRequest = (ParcelableInterruptRequest) N4E.A00(ParcelableInterruptRequest.CREATOR, bArr);
            String str = parcelableInterruptRequest.A01;
            final int i = parcelableInterruptRequest.A00;
            C101804pE.A01();
            synchronized (A07) {
                try {
                    interfaceC880948m = (InterfaceC880948m) this.A05.remove(str);
                } catch (Throwable th) {
                    C0DX.A09(831088484, iA03);
                    throw th;
                }
            }
            if (interfaceC880948m != null) {
                ((C102044pc) this.A04).A01.execute(new Runnable() { // from class: X.OCs
                    public static final String __redex_internal_original_name = "ListenableWorkerImpl$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC880948m interfaceC880948m2 = interfaceC880948m;
                        int i2 = i;
                        IWorkManagerImplCallback iWorkManagerImplCallback2 = iWorkManagerImplCallback;
                        interfaceC880948m2.ADv(new AnonymousClass460(i2));
                        OGK.A01(iWorkManagerImplCallback2, ListenableWorkerImpl.A06);
                    }
                });
            } else {
                OGK.A01(iWorkManagerImplCallback, A06);
            }
        } catch (Throwable th2) {
            OGK.A00(iWorkManagerImplCallback, th2);
        }
        C0DX.A09(1471530592, iA03);
    }

    @Override // androidx.work.multiprocess.IListenableWorkerImpl
    public void DD2(IWorkManagerImplCallback iWorkManagerImplCallback, byte[] bArr) {
        int iA03 = C0DX.A03(-1755017080);
        try {
            ParcelableRemoteWorkRequest parcelableRemoteWorkRequest = (ParcelableRemoteWorkRequest) N4E.A00(ParcelableRemoteWorkRequest.CREATOR, bArr);
            ParcelableWorkerParameters parcelableWorkerParameters = parcelableRemoteWorkRequest.A00;
            C101944pS c101944pS = this.A01;
            InterfaceC161337gx interfaceC161337gx = this.A04;
            InterfaceC50427OSf interfaceC50427OSf = this.A03;
            InterfaceC50426OSe interfaceC50426OSe = this.A02;
            UUID uuid = parcelableWorkerParameters.A05;
            C101854pJ c101854pJ = parcelableWorkerParameters.A02;
            Set set = parcelableWorkerParameters.A04;
            C5KP c5kp = parcelableWorkerParameters.A03;
            int i = parcelableWorkerParameters.A01;
            int i2 = parcelableWorkerParameters.A00;
            Executor executor = c101944pS.A07;
            InterfaceC09530Lf interfaceC09530Lf = c101944pS.A09;
            L7v l7v = c101944pS.A05;
            WorkerParameters workerParameters = new WorkerParameters();
            workerParameters.A09 = uuid;
            workerParameters.A02 = c101854pJ;
            workerParameters.A08 = C18N.A0y(set);
            workerParameters.A06 = c5kp;
            workerParameters.A01 = i;
            workerParameters.A00 = i2;
            workerParameters.A0A = executor;
            workerParameters.A0B = interfaceC09530Lf;
            workerParameters.A07 = interfaceC161337gx;
            workerParameters.A05 = l7v;
            workerParameters.A04 = interfaceC50427OSf;
            workerParameters.A03 = interfaceC50426OSe;
            String string = workerParameters.A09.toString();
            String str = parcelableRemoteWorkRequest.A01;
            C101804pE.A01();
            int iA032 = C0DX.A03(337897770);
            C2tq c2tq = new C2tq(null);
            synchronized (A07) {
                try {
                    this.A05.put(string, c2tq);
                } catch (Throwable th) {
                    C0DX.A09(1701600975, iA032);
                    throw th;
                }
            }
            Context context = this.A00;
            C101944pS c101944pS2 = this.A01;
            InterfaceC161337gx interfaceC161337gx2 = this.A04;
            C24750yX.A0G(context, 0);
            C18P.A1I(c101944pS2, str);
            C24750yX.A0G(interfaceC161337gx2, 5);
            Executor executor2 = ((C102044pc) interfaceC161337gx2).A02;
            C24750yX.A0C(executor2);
            AbstractC63382tr abstractC63382trA00 = AbstractC102594qe.A00(executor2);
            AbstractC63382tr abstractC63382tr = D2R.A00;
            C28929Dj5 c28929Dj5A00 = D2R.A00(C0AQ.A02(abstractC63382trA00, c2tq), new C29050DmC(c101944pS2, context, interfaceC161337gx2, workerParameters, str, null, 0), false);
            C0DX.A09(339534567, iA032);
            c28929Dj5A00.addListener(new OEO(iWorkManagerImplCallback, this, c28929Dj5A00, string), ((C102044pc) interfaceC161337gx).A01);
        } catch (Throwable th2) {
            OGK.A00(iWorkManagerImplCallback, th2);
        }
        C0DX.A09(-693993270, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1651783307, C0DX.A03(-2054242654));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
        int i;
        int iA03 = C0DX.A03(280652047);
        String str = IListenableWorkerImpl.A00;
        if (code >= 1) {
            if (code <= 16777215) {
                data.enforceInterface(str);
                if (code == 1) {
                    DD2(RemoteExecuteKt$execute$3$1.A01(data), data.createByteArray());
                } else if (code == 2) {
                    BUT(RemoteExecuteKt$execute$3$1.A01(data), data.createByteArray());
                } else if (code == 3) {
                    data.createByteArray();
                    RemoteExecuteKt$execute$3$1.A00(data.readStrongBinder());
                    ApQ();
                    throw null;
                }
                i = -1482498243;
                C0DX.A09(i, iA03);
                return true;
            }
            if (code == 1598968902) {
                reply.writeString(str);
                i = -749961473;
                C0DX.A09(i, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(code, data, reply, flags);
        C0DX.A09(-1470443649, iA03);
        return zOnTransact;
    }
}
