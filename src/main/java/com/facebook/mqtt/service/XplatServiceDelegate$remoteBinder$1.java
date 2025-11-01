package com.facebook.mqtt.service;

import android.os.Binder;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.mqtt.service.XplatServiceDelegate$remoteBinder$1;
import com.facebook.mqtt.service.ipc.IMqttPublishExtListener;
import com.facebook.mqtt.service.ipc.IMqttPublishExtListener$Stub$Proxy;
import com.facebook.mqtt.service.ipc.IMqttPublishListener;
import com.facebook.mqtt.service.ipc.IMqttSubscribeListener$Stub$Proxy;
import com.facebook.mqtt.service.ipc.IMqttXplatService;
import com.facebook.mqtt.service.ipc.SubscriptionParcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC165597oP;
import p000X.AbstractC84113vX;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2NU;
import p000X.C2NV;
import p000X.C3SW;
import p000X.C5FY;
import p000X.EnumC58082it;
import p000X.EnumC58182j6;
import p000X.InterfaceC76563fY;

/* loaded from: classes2.dex */
public final class XplatServiceDelegate$remoteBinder$1 extends Binder implements IMqttXplatService {
    public XplatServiceDelegate$remoteBinder$1(int i) {
        int iA03 = C0DX.A03(74830910);
        attachInterface(this, "com.facebook.mqtt.service.ipc.IMqttXplatService");
        C0DX.A09(230065811, iA03);
    }

    public static final void A00(Function0 function0) {
        int iA03 = C0DX.A03(1830953771);
        try {
            function0.invoke();
        } catch (DeadObjectException e) {
            C18960nH.A0Q("MqttXplatService", e, "System is dead");
        } catch (RuntimeException e2) {
            int iA032 = C0DX.A03(297603381);
            if (!(e2.getCause() instanceof DeadObjectException)) {
                C0DX.A09(282582318, iA032);
                throw e2;
            }
            C18960nH.A0Q("MqttXplatService", e2, "System is dead");
            C0DX.A09(1544414200, iA032);
        }
        C0DX.A09(1375900965, iA03);
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public boolean AHm(long j) {
        boolean zIsConnected;
        int iA03 = C0DX.A03(-807587919);
        ReentrantLock reentrantLock = XplatServiceDelegate.A07;
        reentrantLock.lock();
        try {
            InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
            if (interfaceC76563fY == null || !interfaceC76563fY.isConnected()) {
                XplatServiceDelegate.A06.await(j, TimeUnit.MILLISECONDS);
                InterfaceC76563fY interfaceC76563fY2 = XplatServiceDelegate.A08;
                zIsConnected = interfaceC76563fY2 != null ? interfaceC76563fY2.isConnected() : false;
            } else {
                zIsConnected = true;
            }
            reentrantLock.unlock();
            C0DX.A09(-1853054012, iA03);
            return zIsConnected;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public int Ag2() {
        EnumC58082it connectionState;
        int iA03 = C0DX.A03(1775941479);
        InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
        if (interfaceC76563fY == null || (connectionState = interfaceC76563fY.getConnectionState()) == null) {
            connectionState = EnumC58082it.A05;
        }
        int i = connectionState.value;
        C0DX.A09(-934702364, iA03);
        return i;
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public int Cjm(final IMqttPublishListener iMqttPublishListener, String str, byte[] bArr, int i) {
        int iA03 = C0DX.A03(158535386);
        C24750yX.A0G(str, 0);
        C24750yX.A0G(bArr, 1);
        EnumC58182j6 enumC58182j6A00 = AbstractC84113vX.A00(i);
        C2NU c2nu = XplatServiceDelegate.A04;
        MqttPublishListener mqttPublishListener = new MqttPublishListener() { // from class: X.3vY
            @Override // com.facebook.mqtt.service.MqttPublishListener
            public void onFailure(int i2, int i3) {
                XplatServiceDelegate$remoteBinder$1.A00(new C64192vW(iMqttPublishListener, i2, i3, 2));
            }

            @Override // com.facebook.mqtt.service.MqttPublishListener
            public void onSuccess(int i2) {
                XplatServiceDelegate$remoteBinder$1.A00(new C84133vZ(iMqttPublishListener, i2));
            }

            @Override // com.facebook.mqtt.service.MqttPublishListener
            public void onTimeout(int i2, boolean z) {
                XplatServiceDelegate$remoteBinder$1.A00(new C43373KeL(iMqttPublishListener, i2, 0, z));
            }
        };
        C24750yX.A0G(enumC58182j6A00, 2);
        int iA00 = XplatServiceDelegate.A02.A00(mqttPublishListener, enumC58182j6A00, str, null, bArr);
        C0DX.A09(313622749, iA03);
        return iA00;
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public int Cjn(String str, byte[] bArr, int i, long j) throws InterruptedException {
        int iA03 = C0DX.A03(1982983064);
        boolean zA0V = C24750yX.A0V(str, bArr);
        EnumC58182j6 enumC58182j6A00 = AbstractC84113vX.A00(i);
        C2NU c2nu = XplatServiceDelegate.A04;
        C24750yX.A0G(enumC58182j6A00, 2);
        C2NV c2nv = XplatServiceDelegate.A02;
        if (C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            C18960nH.A0E("MqttXplatPublisher", "Publish and wait is a blocking operation that cannot be executed on main thread");
        }
        CountDownLatch countDownLatch = new CountDownLatch(zA0V ? 1 : 0);
        C3SW c3sw = new C3SW(countDownLatch);
        int i2 = -1;
        if (c2nv.A00(c3sw, enumC58182j6A00, str, null, bArr) != -1) {
            countDownLatch.await(j, TimeUnit.MILLISECONDS);
            i2 = c3sw.A00;
        }
        C0DX.A09(-1138544035, iA03);
        return i2;
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public int Cjo(final IMqttPublishExtListener iMqttPublishExtListener, String str, byte[] bArr, int i) {
        int iA03 = C0DX.A03(-1837823101);
        C24750yX.A0G(str, 0);
        C24750yX.A0G(bArr, 1);
        C24750yX.A0G(iMqttPublishExtListener, 3);
        EnumC58182j6 enumC58182j6A00 = AbstractC84113vX.A00(i);
        C2NU c2nu = XplatServiceDelegate.A04;
        MqttPublishExtListener mqttPublishExtListener = new MqttPublishExtListener() { // from class: X.2xu
            @Override // com.facebook.mqtt.service.MqttPublishExtListener
            public void onPublishAttempt(int i2, int i3, int i4, int i5, int i6) {
                XplatServiceDelegate$remoteBinder$1.A00(new C65562xz(iMqttPublishExtListener, i2, i3, i4, i5, i6));
            }

            @Override // com.facebook.mqtt.service.MqttPublishExtListener
            public void onPublishCompleted(int i2, int i3, int i4, int i5, int i6, boolean z, int i7) {
                XplatServiceDelegate$remoteBinder$1.A00(new C65502xt(iMqttPublishExtListener, i2, i3, i4, i5, i6, i7, z));
            }
        };
        C24750yX.A0G(enumC58182j6A00, 2);
        InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
        int iPublishExt = interfaceC76563fY != null ? interfaceC76563fY.publishExt(str, bArr, enumC58182j6A00, mqttPublishExtListener) : -1;
        C0DX.A09(-844308772, iA03);
        return iPublishExt;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-1259846668, C0DX.A03(-741844994));
        return this;
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public boolean isConnected() {
        int iA03 = C0DX.A03(-1398792591);
        InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
        boolean zIsConnected = interfaceC76563fY != null ? interfaceC76563fY.isConnected() : false;
        C0DX.A09(297928286, iA03);
        return zIsConnected;
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public boolean isConnectedOrConnecting() {
        int iA03 = C0DX.A03(396619170);
        InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
        boolean zIsConnectedOrConnecting = interfaceC76563fY != null ? interfaceC76563fY.isConnectedOrConnecting() : false;
        C0DX.A09(-1451956824, iA03);
        return zIsConnectedOrConnecting;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x001f  */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws InterruptedException, RemoteException {
        int i3;
        String mqttHealthStats;
        final IMqttSubscribeListener$Stub$Proxy iMqttSubscribeListener$Stub$Proxy;
        IMqttPublishExtListener iMqttPublishExtListener;
        int iIsConnectedOrConnecting;
        int iA03 = C0DX.A03(461320248);
        boolean zOnTransact = true;
        if (i < 1) {
            zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            i3 = -1682996297;
        } else if (i <= 16777215) {
            parcel.enforceInterface("com.facebook.mqtt.service.ipc.IMqttXplatService");
            switch (i) {
                case 1:
                    iIsConnectedOrConnecting = isConnectedOrConnecting();
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsConnectedOrConnecting);
                    i3 = 88450693;
                    break;
                case 2:
                    iIsConnectedOrConnecting = isConnected();
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsConnectedOrConnecting);
                    i3 = 88450693;
                    break;
                case 3:
                    iIsConnectedOrConnecting = AHm(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsConnectedOrConnecting);
                    i3 = 88450693;
                    break;
                case 4:
                    ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(SubscriptionParcelable.CREATOR);
                    parcel.readInt();
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder == null) {
                        iMqttSubscribeListener$Stub$Proxy = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.facebook.mqtt.service.ipc.IMqttSubscribeListener");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMqttSubscribeListener$Stub$Proxy)) {
                            iMqttSubscribeListener$Stub$Proxy = new IMqttSubscribeListener$Stub$Proxy();
                            int iA032 = C0DX.A03(2146958578);
                            iMqttSubscribeListener$Stub$Proxy.A00 = strongBinder;
                            C0DX.A09(-368193218, iA032);
                        } else {
                            iMqttSubscribeListener$Stub$Proxy = (IMqttSubscribeListener$Stub$Proxy) iInterfaceQueryLocalInterface;
                        }
                    }
                    int iA033 = C0DX.A03(1039423493);
                    C24750yX.A0H(arrayListCreateTypedArrayList, 0, iMqttSubscribeListener$Stub$Proxy);
                    MqttSubscribeListener mqttSubscribeListener = new MqttSubscribeListener() { // from class: X.3Sa
                        @Override // com.facebook.mqtt.service.MqttSubscribeListener
                        public void onData(String str, byte[] bArr, long j) {
                            XplatServiceDelegate$remoteBinder$1.A00(new C55264ReG(iMqttSubscribeListener$Stub$Proxy, bArr, str, C24750yX.A0U(str, bArr) ? 1 : 0, j));
                        }

                        @Override // com.facebook.mqtt.service.MqttSubscribeListener
                        public void onSubscriptionResponse(String str, boolean z, int i4) {
                            C24750yX.A0G(str, 0);
                            XplatServiceDelegate$remoteBinder$1.A00(new C65482xp(iMqttSubscribeListener$Stub$Proxy, str, i4, 1, z));
                        }
                    };
                    ArrayList<C5FY> arrayListA0u = AnonymousClass001.A0u(arrayListCreateTypedArrayList.size());
                    Iterator it = arrayListCreateTypedArrayList.iterator();
                    while (it.hasNext()) {
                        SubscriptionParcelable subscriptionParcelable = (SubscriptionParcelable) it.next();
                        arrayListA0u.add(new C5FY(mqttSubscribeListener, AbstractC84113vX.A00(subscriptionParcelable.A00), subscriptionParcelable.A01));
                    }
                    C2NU c2nu = XplatServiceDelegate.A04;
                    while (true) {
                        int i4 = 1;
                        for (C5FY c5fy : arrayListA0u) {
                            if (i4 != 0) {
                                C24750yX.A0G(c5fy, 0);
                                if (XplatServiceDelegate.A03.A02(c5fy)) {
                                    break;
                                }
                            }
                            i4 = 0;
                        }
                        C0DX.A09(-37357977, iA033);
                        iIsConnectedOrConnecting = i4;
                        parcel2.writeNoException();
                        parcel2.writeInt(iIsConnectedOrConnecting);
                        i3 = 88450693;
                        break;
                    }
                case 5:
                    ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                    int iA034 = C0DX.A03(-230268307);
                    C24750yX.A0G(arrayListCreateStringArrayList, 0);
                    boolean zA03 = XplatServiceDelegate.A03.A03(arrayListCreateStringArrayList);
                    C0DX.A09(-1893732906, iA034);
                    iIsConnectedOrConnecting = zA03;
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsConnectedOrConnecting);
                    i3 = 88450693;
                    break;
                case 6:
                    iIsConnectedOrConnecting = Cjm(IMqttPublishListener.Stub.A00(parcel.readStrongBinder()), parcel.readString(), parcel.createByteArray(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsConnectedOrConnecting);
                    i3 = 88450693;
                    break;
                case 7:
                    String string = parcel.readString();
                    byte[] bArrCreateByteArray = parcel.createByteArray();
                    int i5 = parcel.readInt();
                    String string2 = parcel.readString();
                    final IMqttPublishListener iMqttPublishListenerA00 = IMqttPublishListener.Stub.A00(parcel.readStrongBinder());
                    int iA035 = C0DX.A03(1778891607);
                    C24750yX.A0G(string, 0);
                    C18O.A1L(bArrCreateByteArray, 1, string2);
                    EnumC58182j6 enumC58182j6A00 = AbstractC84113vX.A00(i5);
                    C2NU c2nu2 = XplatServiceDelegate.A04;
                    MqttPublishListener mqttPublishListener = new MqttPublishListener() { // from class: X.3SX
                        @Override // com.facebook.mqtt.service.MqttPublishListener
                        public void onFailure(int i6, int i7) {
                            XplatServiceDelegate$remoteBinder$1.A00(new C64192vW(iMqttPublishListenerA00, i6, i7, 3));
                        }

                        @Override // com.facebook.mqtt.service.MqttPublishListener
                        public void onSuccess(int i6) {
                            XplatServiceDelegate$remoteBinder$1.A00(new C22457Alx(i6, 19, iMqttPublishListenerA00));
                        }

                        @Override // com.facebook.mqtt.service.MqttPublishListener
                        public void onTimeout(int i6, boolean z) {
                            XplatServiceDelegate$remoteBinder$1.A00(new C43373KeL(iMqttPublishListenerA00, i6, 1, z));
                        }
                    };
                    C24750yX.A0G(enumC58182j6A00, 2);
                    int iA00 = XplatServiceDelegate.A02.A00(mqttPublishListener, enumC58182j6A00, string, string2, bArrCreateByteArray);
                    C0DX.A09(-1539404458, iA035);
                    iIsConnectedOrConnecting = iA00;
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsConnectedOrConnecting);
                    i3 = 88450693;
                    break;
                case 8:
                    String string3 = parcel.readString();
                    byte[] bArrCreateByteArray2 = parcel.createByteArray();
                    int i6 = parcel.readInt();
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 == null) {
                        iMqttPublishExtListener = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(AbstractC165597oP.A00(95));
                        if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof IMqttPublishExtListener)) {
                            IMqttPublishExtListener$Stub$Proxy iMqttPublishExtListener$Stub$Proxy = new IMqttPublishExtListener$Stub$Proxy();
                            int iA036 = C0DX.A03(-1947178561);
                            iMqttPublishExtListener$Stub$Proxy.A00 = strongBinder2;
                            C0DX.A09(-42119513, iA036);
                            iMqttPublishExtListener = iMqttPublishExtListener$Stub$Proxy;
                        } else {
                            iMqttPublishExtListener = (IMqttPublishExtListener) iInterfaceQueryLocalInterface2;
                        }
                    }
                    iIsConnectedOrConnecting = Cjo(iMqttPublishExtListener, string3, bArrCreateByteArray2, i6);
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsConnectedOrConnecting);
                    i3 = 88450693;
                    break;
                case 9:
                    iIsConnectedOrConnecting = Cjn(parcel.readString(), parcel.createByteArray(), parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsConnectedOrConnecting);
                    i3 = 88450693;
                    break;
                case 10:
                    iIsConnectedOrConnecting = Ag2();
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsConnectedOrConnecting);
                    i3 = 88450693;
                    break;
                case 11:
                    int iA037 = C0DX.A03(2031103937);
                    InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
                    if (interfaceC76563fY == null || (mqttHealthStats = interfaceC76563fY.getMqttHealthStats()) == null) {
                        mqttHealthStats = "";
                    }
                    C0DX.A09(-912299906, iA037);
                    parcel2.writeNoException();
                    parcel2.writeString(mqttHealthStats);
                    i3 = 88450693;
                    break;
                case 12:
                    iIsConnectedOrConnecting = verifyAuthToken(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsConnectedOrConnecting);
                    i3 = 88450693;
                    break;
            }
        } else if (i == 1598968902) {
            parcel2.writeString("com.facebook.mqtt.service.ipc.IMqttXplatService");
            i3 = 1207490643;
        }
        C0DX.A09(i3, iA03);
        return zOnTransact;
    }

    @Override // com.facebook.mqtt.service.ipc.IMqttXplatService
    public boolean verifyAuthToken(String str) {
        int iA03 = C0DX.A03(2027126081);
        C24750yX.A0G(str, 0);
        InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
        boolean zVerifyAuthToken = interfaceC76563fY != null ? interfaceC76563fY.verifyAuthToken(str) : false;
        C0DX.A09(1285993002, iA03);
        return zVerifyAuthToken;
    }

    public XplatServiceDelegate$remoteBinder$1() {
        this(0);
        C0DX.A09(-157484549, C0DX.A03(1945355825));
    }
}
