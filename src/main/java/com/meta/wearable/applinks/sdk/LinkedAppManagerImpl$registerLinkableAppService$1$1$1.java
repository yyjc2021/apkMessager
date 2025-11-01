package com.meta.wearable.applinks.sdk;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.facebook.wearable.applinks.AppLinkRegisterRequest;
import com.facebook.wearable.applinks.AppLinkRegisterResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC42681u7;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC50867Og2;
import p000X.AbstractC51209Omj;
import p000X.AnonymousClass001;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0DX;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C43328KdV;
import p000X.C51173OlY;
import p000X.C51175Ola;
import p000X.C51239Oo3;
import p000X.C51251OoY;
import p000X.C51331Oqq;
import p000X.C52558PpR;
import p000X.C52722PsF;
import p000X.C53275QAb;
import p000X.C53495QKe;
import p000X.C55042RYf;
import p000X.C55046RYj;
import p000X.C59840TyW;
import p000X.QHL;
import p000X.RSR;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class LinkedAppManagerImpl$registerLinkableAppService$1$1$1 extends Binder implements IInterface {
    public final /* synthetic */ AppLinkRegisterRequest A00;
    public final /* synthetic */ C51251OoY A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkedAppManagerImpl$registerLinkableAppService$1$1$1(AppLinkRegisterRequest appLinkRegisterRequest, C51251OoY c51251OoY) {
        this();
        this.A01 = c51251OoY;
        this.A00 = appLinkRegisterRequest;
        C0DX.A09(-612154138, C0DX.A03(1905491399));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1061403271, C0DX.A03(-787759897));
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x014b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [X.PsF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws Throwable {
        int i3;
        int iA03;
        int i4;
        String str;
        Throwable timeoutException;
        int iA032 = C0DX.A03(-1860125273);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.wearable.applinks.IAppLinkRegisterResponseCallback");
                if (i == 2) {
                    ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(AppLinkRegisterResponse.CREATOR);
                    iA03 = C0DX.A03(2035344841);
                    C24750yX.A0G(arrayListCreateTypedArrayList, 0);
                    if (arrayListCreateTypedArrayList.isEmpty()) {
                        C18960nH.A0H("lam:LinkedAppManager", "registerLinkableAppService: No devices to connect", null);
                        C51251OoY c51251OoY = this.A01;
                        c51251OoY.A0C = new C51175Ola(this.A00, c51251OoY, 4);
                        AbstractC51209Omj.A00("lam:LinkedAppManager", "listenToDeviceConnectionState:");
                        if (c51251OoY.A0M) {
                            AbstractC42681u7.A02(null, null, new C43328KdV(c51251OoY, null, 21), c51251OoY.A0L, 3);
                        }
                        i4 = 1640920331;
                    } else {
                        C51251OoY c51251OoY2 = this.A01;
                        c51251OoY2.A0C = null;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = arrayListCreateTypedArrayList.iterator();
                        while (it.hasNext()) {
                            byte[] bArr = ((AppLinkRegisterResponse) it.next()).serviceUUID;
                            C24750yX.A0B(bArr);
                            UUID uuidA0n = AbstractC50867Og2.A0n(bArr);
                            arrayListA0t.add(uuidA0n);
                            Function1 function1 = c51251OoY2.A0E;
                            if (function1 != null) {
                                function1.invoke(uuidA0n);
                            }
                            AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(uuidA0n, "serviceUUID=", AnonymousClass001.A0k()));
                        }
                        AbstractC51209Omj.A00("lam:LinkedAppManager", "listenToDeviceConnectionState:");
                        if (c51251OoY2.A0M) {
                            AbstractC42681u7.A02(null, null, new C43328KdV(c51251OoY2, null, 21), c51251OoY2.A0L, 3);
                        }
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        Iterator it2 = arrayListA0t.iterator();
                        while (it2.hasNext()) {
                            UUID uuid = (UUID) it2.next();
                            QHL qhl = new QHL();
                            C51251OoY.A05(c51251OoY2, uuid, new C55046RYj(qhl, 17), new C59840TyW(qhl, c51251OoY2, 3));
                            Object obj = null;
                            try {
                            } catch (Error e) {
                                e = e;
                                str = "prepareDeviceConfig: error getting UUID!";
                                C18960nH.A0H("lam:LinkedAppManager", str, e);
                                AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(obj, "deviceConfig=", AnonymousClass001.A0k()));
                                if (obj != null) {
                                }
                            } catch (TimeoutException e2) {
                                e = e2;
                                str = "prepareDeviceConfig: timed out getting UUID!";
                                C18960nH.A0H("lam:LinkedAppManager", str, e);
                                AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(obj, "deviceConfig=", AnonymousClass001.A0k()));
                                if (obj != null) {
                                }
                            }
                            if (qhl.A01.block(10000L)) {
                                C0AW c0aw = qhl.A00;
                                if (c0aw != null) {
                                    Object obj2 = c0aw.value;
                                    C0AX.A01(obj2);
                                    obj = obj2;
                                    AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(obj, "deviceConfig=", AnonymousClass001.A0k()));
                                    if (obj != null) {
                                        arrayListA0t2.add(obj);
                                    }
                                } else {
                                    timeoutException = AnonymousClass001.A0P("Result not assigned but condition variable opened");
                                }
                            } else {
                                timeoutException = new TimeoutException("Timed out waiting for result");
                            }
                            throw timeoutException;
                        }
                        C18960nH.A0I("lam:LinkedAppManager", AnonymousClass001.A0Z(arrayListA0t2, "calling onDeviceConfig ", AnonymousClass001.A0k()), null);
                        Iterator it3 = arrayListA0t.iterator();
                        while (it3.hasNext()) {
                            UUID uuid2 = (UUID) it3.next();
                            ConcurrentHashMap concurrentHashMap = c51251OoY2.A0A;
                            Object c52722PsF = concurrentHashMap.get(uuid2);
                            if (c52722PsF == 0) {
                                AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(uuid2, "Adding linkedDeviceManager for uuid=", AnonymousClass001.A0k()));
                                Context context = c51251OoY2.A02;
                                BluetoothManager bluetoothManager = c51251OoY2.A01;
                                Executor executor = c51251OoY2.A0B;
                                C51173OlY c51173OlY = new C51173OlY(c51251OoY2, 11);
                                C51173OlY c51173OlY2 = new C51173OlY(c51251OoY2, 12);
                                C51239Oo3 c51239Oo3 = new C51239Oo3(c51251OoY2, 3);
                                C53275QAb c53275QAb = c51251OoY2.A04;
                                C24750yX.A0G(context, 1);
                                C24750yX.A0G(bluetoothManager, 2);
                                C18O.A1M(executor, 3, uuid2);
                                C24750yX.A0G(c53275QAb, 8);
                                c52722PsF = new C52722PsF();
                                c52722PsF.A01 = context;
                                c52722PsF.A00 = bluetoothManager;
                                c52722PsF.A09 = executor;
                                c52722PsF.A08 = uuid2;
                                c52722PsF.A0A = c51173OlY;
                                c52722PsF.A0B = c51173OlY2;
                                c52722PsF.A0C = c51239Oo3;
                                c52722PsF.A02 = c53275QAb;
                                C52558PpR c52558PpR = new C52558PpR();
                                c52558PpR.A01 = "lam:LinkedDeviceManager/l2cap";
                                c52558PpR.A00 = bluetoothManager;
                                c52558PpR.A02 = executor;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c52722PsF.A06 = c52558PpR;
                                C53495QKe c53495QKe = new C53495QKe();
                                c53495QKe.A03 = "lam:LinkedDeviceManager/gatt";
                                c53495QKe.A01 = context;
                                c53495QKe.A00 = bluetoothManager;
                                c53495QKe.A05 = executor;
                                c53495QKe.A04 = AbstractC165607oQ.A1B();
                                c53495QKe.A06 = new byte[2];
                                c53495QKe.A02 = new C51331Oqq(c53495QKe);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c52722PsF.A05 = c53495QKe;
                                c52722PsF.A07 = AbstractC50863Ofy.A11();
                                c52722PsF.A04 = new RSR(c52722PsF, uuid2);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Object objPutIfAbsent = concurrentHashMap.putIfAbsent(uuid2, c52722PsF);
                                if (objPutIfAbsent != null) {
                                    c52722PsF = objPutIfAbsent;
                                }
                            }
                            c51251OoY2.A07.add(new C55042RYf(2, uuid2, c51251OoY2, c52722PsF));
                        }
                        Function1 function12 = c51251OoY2.A0H;
                        if (function12 != null) {
                            function12.invoke(arrayListA0t2);
                        }
                        i4 = -1631975969;
                    }
                } else if (i == 3) {
                    int i5 = parcel.readInt();
                    String string = parcel.readString();
                    iA03 = C0DX.A03(472400441);
                    C24750yX.A0G(string, 1);
                    AbstractC50864Ofz.A1Q(AbstractC10760Rg.A0F(i5, "onError: error=", " message=", string));
                    i4 = 778069926;
                }
                C0DX.A09(i4, iA03);
                i3 = 432087996;
                C0DX.A09(i3, iA032);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.facebook.wearable.applinks.IAppLinkRegisterResponseCallback");
                i3 = -1839113575;
                C0DX.A09(i3, iA032);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(-604124759, iA032);
        return zOnTransact;
    }

    public LinkedAppManagerImpl$registerLinkableAppService$1$1$1() {
        int iA03 = C0DX.A03(1231225173);
        attachInterface(this, "com.facebook.wearable.applinks.IAppLinkRegisterResponseCallback");
        C0DX.A09(860472203, iA03);
    }
}
