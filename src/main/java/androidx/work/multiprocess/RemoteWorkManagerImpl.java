package androidx.work.multiprocess;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.work.OperationKt;
import androidx.work.impl.WorkDatabase;
import androidx.work.multiprocess.parcelable.ParcelableForegroundRequestInfo;
import androidx.work.multiprocess.parcelable.ParcelableUpdateRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkContinuationImpl;
import androidx.work.multiprocess.parcelable.ParcelableWorkQuery;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequests;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import p000X.AbstractC102974rb;
import p000X.AbstractC10760Rg;
import p000X.AbstractC118475hm;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C101914pP;
import p000X.C102044pc;
import p000X.C103024rg;
import p000X.C123865sL;
import p000X.C22410AlA;
import p000X.C24750yX;
import p000X.C45056LMx;
import p000X.C48079MtG;
import p000X.C48080MtH;
import p000X.C4rV;
import p000X.C4rX;
import p000X.C56252Rz4;
import p000X.C5KJ;
import p000X.C5KX;
import p000X.C5KY;
import p000X.C79V;
import p000X.ExecutorC102054pd;
import p000X.InterfaceC161317gv;
import p000X.InterfaceC161337gx;
import p000X.L73;
import p000X.N4E;
import p000X.OGK;
import p000X.U3P;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class RemoteWorkManagerImpl extends Binder implements IWorkManagerImpl {
    public static byte[] A01 = new byte[0];
    public C101914pP A00;

    public RemoteWorkManagerImpl() {
        int iA03 = C0DX.A03(-380799638);
        attachInterface(this, IWorkManagerImpl.A00);
        C0DX.A09(-292431358, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(IWorkManagerImplCallback iWorkManagerImplCallback, RemoteWorkManagerImpl remoteWorkManagerImpl, ListenableFuture listenableFuture, Executor executor, int i) {
        new C45056LMx(iWorkManagerImplCallback, remoteWorkManagerImpl, listenableFuture, executor, i).A00();
    }

    @Override // androidx.work.multiprocess.IWorkManagerImpl
    public void ARi(IWorkManagerImplCallback iWorkManagerImplCallback, byte[] bArr) {
        List list;
        C101914pP c101914pP;
        int iA03 = C0DX.A03(-1283788850);
        try {
            list = ((ParcelableWorkRequests) N4E.A00(ParcelableWorkRequests.CREATOR, bArr)).A00;
            c101914pP = this.A00;
        } catch (Throwable th) {
            OGK.A00(iWorkManagerImplCallback, th);
        }
        if (list.isEmpty()) {
            throw AnonymousClass001.A0L("enqueue needs at least one WorkRequest.");
        }
        C4rX c4rXA02 = new C5KJ(c101914pP, C0RG.A01, null, list, null).A02();
        A00(iWorkManagerImplCallback, this, ((C103024rg) c4rXA02).A00, ((C102044pc) c101914pP.A06).A01, 1);
        C0DX.A09(-913617087, iA03);
    }

    @Override // androidx.work.multiprocess.IWorkManagerImpl
    public void CzH(IWorkManagerImplCallback iWorkManagerImplCallback, byte[] bArr) {
        int iA03 = C0DX.A03(59257112);
        try {
            ParcelableForegroundRequestInfo parcelableForegroundRequestInfo = (ParcelableForegroundRequestInfo) N4E.A00(ParcelableForegroundRequestInfo.CREATOR, bArr);
            C101914pP c101914pP = this.A00;
            InterfaceC161337gx interfaceC161337gx = c101914pP.A06;
            A00(iWorkManagerImplCallback, this, new C5KY(c101914pP.A04, c101914pP.A03, interfaceC161337gx).CzG(c101914pP.A01, parcelableForegroundRequestInfo.A00, UUID.fromString(parcelableForegroundRequestInfo.A01)), ((C102044pc) interfaceC161337gx).A01, 9);
        } catch (Throwable th) {
            OGK.A00(iWorkManagerImplCallback, th);
        }
        C0DX.A09(-1821671022, iA03);
    }

    @Override // androidx.work.multiprocess.IWorkManagerImpl
    public void D3c(IWorkManagerImplCallback iWorkManagerImplCallback, byte[] bArr) {
        int iA03 = C0DX.A03(-985354320);
        try {
            ParcelableUpdateRequest parcelableUpdateRequest = (ParcelableUpdateRequest) N4E.A00(ParcelableUpdateRequest.CREATOR, bArr);
            C101914pP c101914pP = this.A00;
            Context context = c101914pP.A01;
            InterfaceC161337gx interfaceC161337gx = c101914pP.A06;
            A00(iWorkManagerImplCallback, this, new C5KX(c101914pP.A04, interfaceC161337gx).DIt(context, parcelableUpdateRequest.A00.A00, UUID.fromString(parcelableUpdateRequest.A01)), ((C102044pc) interfaceC161337gx).A01, 8);
        } catch (Throwable th) {
            OGK.A00(iWorkManagerImplCallback, th);
        }
        C0DX.A09(-736267194, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-1226538504, C0DX.A03(-262247747));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
        int i;
        int iA03;
        int i2;
        int iA032 = C0DX.A03(572054545);
        String str = IWorkManagerImpl.A00;
        if (code >= 1) {
            if (code <= 16777215) {
                data.enforceInterface(str);
                switch (code) {
                    case 1:
                        ARi(RemoteExecuteKt$execute$3$1.A01(data), data.createByteArray());
                        i = 907321468;
                        C0DX.A09(i, iA032);
                        return true;
                    case 2:
                        String string = data.readString();
                        byte[] bArrCreateByteArray = data.createByteArray();
                        IWorkManagerImplCallback iWorkManagerImplCallbackA01 = RemoteExecuteKt$execute$3$1.A01(data);
                        iA03 = C0DX.A03(-1192952002);
                        try {
                            C79V c79v = ((ParcelableWorkRequest) N4E.A00(ParcelableWorkRequest.CREATOR, bArrCreateByteArray)).A00;
                            C101914pP c101914pP = this.A00;
                            C103024rg c103024rgA00 = C4rV.A00(c79v, c101914pP, string);
                            A00(iWorkManagerImplCallbackA01, this, c103024rgA00.A00, ((C102044pc) c101914pP.A06).A01, 0);
                        } catch (Throwable th) {
                            OGK.A00(iWorkManagerImplCallbackA01, th);
                        }
                        i2 = -2095991627;
                        C0DX.A09(i2, iA03);
                        i = 907321468;
                        C0DX.A09(i, iA032);
                        return true;
                    case 3:
                        byte[] bArrCreateByteArray2 = data.createByteArray();
                        IWorkManagerImplCallback iWorkManagerImplCallbackA012 = RemoteExecuteKt$execute$3$1.A01(data);
                        iA03 = C0DX.A03(-1663680490);
                        try {
                            ParcelableWorkContinuationImpl parcelableWorkContinuationImpl = (ParcelableWorkContinuationImpl) N4E.A00(ParcelableWorkContinuationImpl.CREATOR, bArrCreateByteArray2);
                            C101914pP c101914pP2 = this.A00;
                            C48080MtH c48080MtH = parcelableWorkContinuationImpl.A00;
                            C4rX c4rXA02 = new C5KJ(c101914pP2, c48080MtH.A00, c48080MtH.A01, c48080MtH.A03, C48080MtH.A00(c101914pP2, c48080MtH.A02)).A02();
                            A00(iWorkManagerImplCallbackA012, this, ((C103024rg) c4rXA02).A00, ((C102044pc) c101914pP2.A06).A01, 2);
                        } catch (Throwable th2) {
                            OGK.A00(iWorkManagerImplCallbackA012, th2);
                        }
                        i2 = 1702885766;
                        C0DX.A09(i2, iA03);
                        i = 907321468;
                        C0DX.A09(i, iA032);
                        return true;
                    case 4:
                        String string2 = data.readString();
                        IWorkManagerImplCallback iWorkManagerImplCallbackA013 = RemoteExecuteKt$execute$3$1.A01(data);
                        iA03 = C0DX.A03(809952806);
                        try {
                            C101914pP c101914pP3 = this.A00;
                            C103024rg c103024rgA002 = AbstractC118475hm.A00(c101914pP3, UUID.fromString(string2));
                            A00(iWorkManagerImplCallbackA013, this, c103024rgA002.A00, ((C102044pc) c101914pP3.A06).A01, 3);
                        } catch (Throwable th3) {
                            OGK.A00(iWorkManagerImplCallbackA013, th3);
                        }
                        i2 = -603946782;
                        C0DX.A09(i2, iA03);
                        i = 907321468;
                        C0DX.A09(i, iA032);
                        return true;
                    case 5:
                        String string3 = data.readString();
                        IWorkManagerImplCallback iWorkManagerImplCallbackA014 = RemoteExecuteKt$execute$3$1.A01(data);
                        iA03 = C0DX.A03(-588027378);
                        try {
                            C101914pP c101914pP4 = this.A00;
                            C24750yX.A0G(string3, 0);
                            InterfaceC161317gv interfaceC161317gv = c101914pP4.A02.A04;
                            String strA0Z = AbstractC10760Rg.A0Z("CancelWorkByTag_", string3);
                            ExecutorC102054pd executorC102054pd = ((C102044pc) c101914pP4.A06).A01;
                            C24750yX.A0C(executorC102054pd);
                            A00(iWorkManagerImplCallbackA014, this, OperationKt.A00(interfaceC161317gv, strA0Z, executorC102054pd, new C22410AlA(string3, c101914pP4, 1)).A00, executorC102054pd, 4);
                        } catch (Throwable th4) {
                            OGK.A00(iWorkManagerImplCallbackA014, th4);
                        }
                        i2 = 1489095335;
                        C0DX.A09(i2, iA03);
                        i = 907321468;
                        C0DX.A09(i, iA032);
                        return true;
                    case 6:
                        String string4 = data.readString();
                        IWorkManagerImplCallback iWorkManagerImplCallbackA015 = RemoteExecuteKt$execute$3$1.A01(data);
                        iA03 = C0DX.A03(1165872815);
                        try {
                            C101914pP c101914pP5 = this.A00;
                            C103024rg c103024rgA05 = c101914pP5.A05(string4);
                            A00(iWorkManagerImplCallbackA015, this, c103024rgA05.A00, ((C102044pc) c101914pP5.A06).A01, 5);
                        } catch (Throwable th5) {
                            OGK.A00(iWorkManagerImplCallbackA015, th5);
                        }
                        i2 = -1230561332;
                        C0DX.A09(i2, iA03);
                        i = 907321468;
                        C0DX.A09(i, iA032);
                        return true;
                    case 7:
                        IWorkManagerImplCallback iWorkManagerImplCallbackA016 = RemoteExecuteKt$execute$3$1.A01(data);
                        iA03 = C0DX.A03(1923938867);
                        try {
                            C101914pP c101914pP6 = this.A00;
                            InterfaceC161317gv interfaceC161317gv2 = c101914pP6.A02.A04;
                            ExecutorC102054pd executorC102054pd2 = ((C102044pc) c101914pP6.A06).A01;
                            C24750yX.A0C(executorC102054pd2);
                            C103024rg c103024rgA003 = OperationKt.A00(interfaceC161317gv2, "CancelAllWork", executorC102054pd2, new C56252Rz4(c101914pP6, 32));
                            A00(iWorkManagerImplCallbackA016, this, c103024rgA003.A00, ((C102044pc) c101914pP6.A06).A01, 6);
                        } catch (Throwable th6) {
                            OGK.A00(iWorkManagerImplCallbackA016, th6);
                        }
                        i2 = -1294887380;
                        C0DX.A09(i2, iA03);
                        i = 907321468;
                        C0DX.A09(i, iA032);
                        return true;
                    case 8:
                        byte[] bArrCreateByteArray3 = data.createByteArray();
                        IWorkManagerImplCallback iWorkManagerImplCallbackA017 = RemoteExecuteKt$execute$3$1.A01(data);
                        iA03 = C0DX.A03(2047636478);
                        try {
                            ParcelableWorkQuery parcelableWorkQuery = (ParcelableWorkQuery) N4E.A00(ParcelableWorkQuery.CREATOR, bArrCreateByteArray3);
                            C101914pP c101914pP7 = this.A00;
                            InterfaceC161337gx interfaceC161337gx = c101914pP7.A06;
                            ExecutorC102054pd executorC102054pd3 = ((C102044pc) interfaceC161337gx).A01;
                            C48079MtG c48079MtG = parcelableWorkQuery.A00;
                            WorkDatabase workDatabase = c101914pP7.A04;
                            C24750yX.A0G(workDatabase, 0);
                            C24750yX.A0H(interfaceC161337gx, 1, c48079MtG);
                            U3P u3p = new U3P(c48079MtG, 48);
                            ExecutorC102054pd executorC102054pd4 = ((C102044pc) interfaceC161337gx).A01;
                            C24750yX.A0C(executorC102054pd4);
                            A00(iWorkManagerImplCallbackA017, this, AbstractC102974rb.A00(new C123865sL(AbstractC93724aA.A00(1283), executorC102054pd4, new L73(13, workDatabase, u3p))), executorC102054pd3, 7);
                        } catch (Throwable th7) {
                            OGK.A00(iWorkManagerImplCallbackA017, th7);
                        }
                        i2 = 971786478;
                        C0DX.A09(i2, iA03);
                        i = 907321468;
                        C0DX.A09(i, iA032);
                        return true;
                    case 9:
                        D3c(RemoteExecuteKt$execute$3$1.A01(data), data.createByteArray());
                        i = 907321468;
                        C0DX.A09(i, iA032);
                        return true;
                    case 10:
                        CzH(RemoteExecuteKt$execute$3$1.A01(data), data.createByteArray());
                        i = 907321468;
                        C0DX.A09(i, iA032);
                        return true;
                }
            }
            if (code == 1598968902) {
                reply.writeString(str);
                i = -365631064;
                C0DX.A09(i, iA032);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(code, data, reply, flags);
        C0DX.A09(-934836754, iA032);
        return zOnTransact;
    }
}
