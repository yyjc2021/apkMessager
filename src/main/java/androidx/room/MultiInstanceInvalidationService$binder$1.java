package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.Map;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class MultiInstanceInvalidationService$binder$1 extends Binder implements IMultiInstanceInvalidationService {
    public final /* synthetic */ MultiInstanceInvalidationService A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiInstanceInvalidationService$binder$1(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this();
        this.A00 = multiInstanceInvalidationService;
        C0DX.A09(90552005, C0DX.A03(-1697554461));
    }

    @Override // androidx.room.IMultiInstanceInvalidationService
    public void ACL(int i, String[] strArr) {
        int i2;
        int iA03 = C0DX.A03(-140073984);
        C24750yX.A0G(strArr, 1);
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.A00;
        RemoteCallbackList remoteCallbackList = multiInstanceInvalidationService.A01;
        synchronized (remoteCallbackList) {
            try {
                Map map = multiInstanceInvalidationService.A02;
                String str = (String) AbstractC93744aC.A0h(map, i);
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    i2 = -1045868061;
                } else {
                    int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                    for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                        try {
                            Object broadcastCookie = remoteCallbackList.getBroadcastCookie(i3);
                            C24750yX.A0K(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String strA0c = AnonymousClass001.A0c(num, map);
                            if (i != iIntValue && str.equals(strA0c)) {
                                try {
                                    ((IMultiInstanceInvalidationCallback) remoteCallbackList.getBroadcastItem(i3)).CA2(strArr);
                                } catch (RemoteException e) {
                                    Log.w("ROOM", "Error invoking a remote callback", e);
                                }
                            }
                        } catch (Throwable th) {
                            remoteCallbackList.finishBroadcast();
                            C0DX.A09(396209090, iA03);
                            throw th;
                        }
                    }
                    remoteCallbackList.finishBroadcast();
                    i2 = 236870985;
                }
            } catch (Throwable th2) {
                C0DX.A09(1899608479, iA03);
                throw th2;
            }
        }
        C0DX.A09(i2, iA03);
    }

    @Override // androidx.room.IMultiInstanceInvalidationService
    public int CmA(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str) {
        int iA03 = C0DX.A03(1756970826);
        C24750yX.A0G(iMultiInstanceInvalidationCallback, 0);
        int i = 0;
        if (str == null) {
            C0DX.A09(557018806, iA03);
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.A00;
        RemoteCallbackList remoteCallbackList = multiInstanceInvalidationService.A01;
        synchronized (remoteCallbackList) {
            try {
                int i2 = multiInstanceInvalidationService.A00 + 1;
                multiInstanceInvalidationService.A00 = i2;
                Integer numValueOf = Integer.valueOf(i2);
                if (remoteCallbackList.register(iMultiInstanceInvalidationCallback, numValueOf)) {
                    multiInstanceInvalidationService.A02.put(numValueOf, str);
                    i = i2;
                } else {
                    multiInstanceInvalidationService.A00--;
                }
            } catch (Throwable th) {
                C0DX.A09(935918832, iA03);
                throw th;
            }
        }
        C0DX.A09(37833664, iA03);
        return i;
    }

    @Override // androidx.room.IMultiInstanceInvalidationService
    public void DGp(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int i) {
        int iA0B = AbstractC36440HSv.A0B(iMultiInstanceInvalidationCallback, 685382538);
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.A00;
        RemoteCallbackList remoteCallbackList = multiInstanceInvalidationService.A01;
        synchronized (remoteCallbackList) {
            try {
                remoteCallbackList.unregister(iMultiInstanceInvalidationCallback);
                multiInstanceInvalidationService.A02.remove(Integer.valueOf(i));
            } catch (Throwable th) {
                C0DX.A09(273753889, iA0B);
                throw th;
            }
        }
        C0DX.A09(1519209530, iA0B);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1698239304, C0DX.A03(-1788130953));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(1241636157);
        String str = IMultiInstanceInvalidationService.A00;
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface(str);
                if (i == 1) {
                    int iCmA = CmA(MultiInstanceInvalidationClient$invalidationCallback$1.A00(parcel.readStrongBinder()), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iCmA);
                } else if (i == 2) {
                    DGp(MultiInstanceInvalidationClient$invalidationCallback$1.A00(parcel.readStrongBinder()), parcel.readInt());
                    parcel2.writeNoException();
                } else if (i == 3) {
                    ACL(parcel.readInt(), parcel.createStringArray());
                }
                i3 = 1261623556;
                C0DX.A09(i3, iA03);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                i3 = -238232284;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(-1270099336, iA03);
        return zOnTransact;
    }

    public MultiInstanceInvalidationService$binder$1() {
        int iA03 = C0DX.A03(-534289645);
        attachInterface(this, IMultiInstanceInvalidationService.A00);
        C0DX.A09(-2061017608, iA03);
    }
}
