package p000X;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Base64;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.manifest.ManifestDevice;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.KPo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42889KPo implements InterfaceC44500Kxh {
    public EnumC39838Ivj A00;
    public InterfaceC44399Kw2 A01;
    public final Context A02;
    public final C40526JHt A03;
    public final J70 A04;
    public final C41877Jqx A05;
    public final InterfaceC44499Kxg A06;
    public final C40530JHx A07;
    public final C40989JaJ A08;
    public final C41798Jnl A09;
    public final JPH A0A;
    public final Object A0B;
    public final List A0C;
    public final Map A0D;
    public final AbstractC63382tr A0E;
    public final AbstractC63382tr A0F;
    public final JR8 A0G;
    public final C37031HhQ A0H;
    public final C37026HhL A0I;
    public final C37027HhM A0J;
    public final C37028HhN A0K;
    public final C37025HhK A0L;
    public final Object A0M;
    public final List A0N;
    public final AtomicInteger A0O;
    public final Function1 A0P;

    public C42889KPo(Context context, C40526JHt c40526JHt, J70 j70, C41877Jqx c41877Jqx, InterfaceC44499Kxg interfaceC44499Kxg, C40530JHx c40530JHx, JR8 jr8, C40989JaJ c40989JaJ, C41798Jnl c41798Jnl, JPH jph, Function1 function1, AbstractC63382tr abstractC63382tr, AbstractC63382tr abstractC63382tr2) {
        C24750yX.A0G(c41798Jnl, 3);
        C18O.A1O(abstractC63382tr, 5, abstractC63382tr2);
        C24750yX.A0G(function1, 8);
        this.A02 = context;
        this.A04 = j70;
        this.A09 = c41798Jnl;
        this.A08 = c40989JaJ;
        this.A0E = abstractC63382tr;
        this.A0F = abstractC63382tr2;
        this.A07 = c40530JHx;
        this.A0P = function1;
        this.A06 = interfaceC44499Kxg;
        this.A03 = c40526JHt;
        this.A0G = jr8;
        this.A05 = c41877Jqx;
        this.A0A = jph;
        this.A0B = AnonymousClass001.A0S();
        this.A0M = AnonymousClass001.A0S();
        this.A0D = C18N.A10();
        this.A0C = AnonymousClass001.A0t();
        this.A00 = Build.VERSION.SDK_INT >= 29 ? EnumC39838Ivj.A07 : EnumC39838Ivj.A05;
        this.A0N = AnonymousClass001.A0t();
        C37031HhQ c37031HhQ = new C37031HhQ();
        c37031HhQ.A00 = context;
        c37031HhQ.A03 = c40989JaJ;
        c37031HhQ.A05 = function1;
        c37031HhQ.A04 = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0H = c37031HhQ;
        C37026HhL c37026HhL = new C37026HhL();
        c37026HhL.A00 = context;
        c37026HhL.A03 = c40989JaJ;
        c37026HhL.A05 = function1;
        c37026HhL.A04 = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0I = c37026HhL;
        C43768Kkq c43768Kkq = new C43768Kkq(this, 5);
        C37027HhM c37027HhM = new C37027HhM();
        c37027HhM.A00 = context;
        c37027HhM.A04 = function1;
        c37027HhM.A05 = c43768Kkq;
        c37027HhM.A03 = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0J = c37027HhM;
        C37028HhN c37028HhN = new C37028HhN();
        c37028HhN.A00 = context;
        c37028HhN.A03 = c40989JaJ;
        c37028HhN.A05 = function1;
        c37028HhN.A04 = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0K = c37028HhN;
        C37025HhK c37025HhK = new C37025HhK();
        c37025HhK.A00 = context;
        c37025HhK.A04 = function1;
        c37025HhK.A03 = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0L = c37025HhK;
        this.A0O = AbstractC36437HSs.A16();
    }

    public static final ArrayList A00(BT8 bt8, C42889KPo c42889KPo, List list) {
        C0GK c0gk = new C0GK();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ManifestDevice manifestDevice = (ManifestDevice) it.next();
            c0gk.put(manifestDevice.publicKey, manifestDevice);
        }
        C0GK c0gkA06 = c0gk.A06();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Map map = c42889KPo.A0D;
        map.forEach(new C50217OHc(new C36627Hac(39, c0gkA06, arrayListA0t), 2));
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            InterfaceC44805L6k interfaceC44805L6k = (InterfaceC44805L6k) it2.next();
            C39705ItX.A00.mo3i("LinkedAppManagerImpl", AnonymousClass001.A0Z(interfaceC44805L6k, "Removing device ", AnonymousClass001.A0k()));
            PublicKey publicKeyAjr = interfaceC44805L6k.Ajr();
            map.remove(publicKeyAjr);
            C41798Jnl c41798Jnl = c42889KPo.A09;
            synchronized (C41798Jnl.A06) {
                C41601JkH c41601JkH = c41798Jnl.A02;
                synchronized (C41601JkH.A03) {
                    ((Map) c41601JkH.A01.getValue()).remove(Base64.encodeToString(publicKeyAjr.serialize(), 2));
                    C41601JkH.A00(c41601JkH);
                }
            }
            interfaceC44805L6k.AP6(bt8);
            C41877Jqx c41877Jqx = c42889KPo.A05;
            long jCurrentTimeMillis = System.currentTimeMillis();
            IFF iffB02 = interfaceC44805L6k.B02();
            UUID uuid = (UUID) iffB02.A02;
            int i = iffB02.A00;
            Integer numValueOf = Integer.valueOf(bt8.A00);
            String str = bt8.A02;
            C24750yX.A0G(uuid, 2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C41877Jqx.A00(EnumC40071Izl.DEVICE_FORGOTTEN, c41877Jqx, numValueOf, str, uuid, i, jCurrentTimeMillis);
        }
        return arrayListA0t;
    }

    public static final void A01(C42889KPo c42889KPo, EnumC39838Ivj enumC39838Ivj) {
        synchronized (c42889KPo.A0M) {
            if (c42889KPo.A00 != enumC39838Ivj) {
                c42889KPo.A00 = enumC39838Ivj;
                JR8 jr8 = c42889KPo.A0G;
                C1P1 c1p1 = jr8.A00;
                String str = jr8.A01.format(new Date());
                C24750yX.A0C(str);
                c1p1.A04(new BTR(enumC39838Ivj, str));
                Iterator it = c42889KPo.A0N.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(c42889KPo.A00);
                }
            }
        }
    }

    public static final void A02(C42889KPo c42889KPo, List list) {
        C39705ItX c39705ItX = C39705ItX.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC36438HSt.A1X("Notifying that ", sbA0k, list);
        c39705ItX.mo3i("LinkedAppManagerImpl", AnonymousClass001.A0Z(list, " devices have been removed: ", sbA0k));
        for (Object obj : list) {
            Iterator it = c42889KPo.A0C.iterator();
            while (it.hasNext()) {
                AbstractC22354AkF.A1Y(obj, (Function2) it.next(), false);
            }
        }
    }

    public static final boolean A03(C42889KPo c42889KPo) {
        return AbstractC08530Ft.A00(c42889KPo.A02, Build.VERSION.SDK_INT >= 31 ? "android.permission.BLUETOOTH_CONNECT" : "android.permission.BLUETOOTH") == 0;
    }

    @Override // p000X.InterfaceC44500Kxh
    public C42891KPq BkX(Function2 function2) {
        C42891KPq c42891KPq;
        synchronized (this.A0B) {
            this.A0C.add(function2);
            Iterator itA12 = AnonymousClass001.A12(this.A0D);
            while (itA12.hasNext()) {
                AbstractC22354AkF.A1Y(C18P.A0g(itA12), function2, true);
            }
            c42891KPq = new C42891KPq(new HZE(11, this, function2));
        }
        return c42891KPq;
    }

    public final void finalize() {
        Looper looper;
        Looper looper2;
        Looper looper3;
        Looper looper4;
        Looper looper5;
        int iA03 = C0DX.A03(-467180920);
        C39705ItX c39705ItX = C39705ItX.A00;
        c39705ItX.mo3i("LinkedAppManagerImpl", "Garbage collecting LinkedAppManagerImpl since there is no-longer a strong reference to it");
        InterfaceC44399Kw2 interfaceC44399Kw2 = this.A01;
        if (interfaceC44399Kw2 != null) {
            interfaceC44399Kw2.AP5();
        }
        this.A01 = null;
        C37031HhQ c37031HhQ = this.A0H;
        synchronized (c37031HhQ.A04) {
            try {
                c37031HhQ.A00.unregisterReceiver(c37031HhQ);
                HandlerThread handlerThread = c37031HhQ.A02;
                if (handlerThread != null) {
                    handlerThread.interrupt();
                }
                c37031HhQ.A02 = null;
                Handler handler = c37031HhQ.A01;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                Handler handler2 = c37031HhQ.A01;
                if (handler2 != null && (looper5 = handler2.getLooper()) != null) {
                    looper5.quit();
                }
                c37031HhQ.A01 = null;
            } catch (IllegalArgumentException e) {
                c39705ItX.mo2e("BluetoothConnectivityIndicatorBroadcastReceiver", "Broadcast receiver failed to unregister", e);
            }
        }
        C37026HhL c37026HhL = this.A0I;
        synchronized (c37026HhL.A04) {
            try {
                c37026HhL.A00.unregisterReceiver(c37026HhL);
                HandlerThread handlerThread2 = c37026HhL.A02;
                if (handlerThread2 != null) {
                    handlerThread2.interrupt();
                }
                c37026HhL.A02 = null;
                Handler handler3 = c37026HhL.A01;
                if (handler3 != null) {
                    handler3.removeCallbacksAndMessages(null);
                }
                Handler handler4 = c37026HhL.A01;
                if (handler4 != null && (looper4 = handler4.getLooper()) != null) {
                    looper4.quit();
                }
                c37026HhL.A01 = null;
            } catch (IllegalArgumentException e2) {
                c39705ItX.mo2e("BluetoothGlobalSettingBrodcastReceiver", "Broadcast receiver failed to unregister", e2);
            }
        }
        C37027HhM c37027HhM = this.A0J;
        synchronized (c37027HhM.A03) {
            try {
                c37027HhM.A00.unregisterReceiver(c37027HhM);
                HandlerThread handlerThread3 = c37027HhM.A02;
                if (handlerThread3 != null) {
                    handlerThread3.interrupt();
                }
                c37027HhM.A02 = null;
                Handler handler5 = c37027HhM.A01;
                if (handler5 != null) {
                    handler5.removeCallbacksAndMessages(null);
                }
                Handler handler6 = c37027HhM.A01;
                if (handler6 != null && (looper3 = handler6.getLooper()) != null) {
                    looper3.quit();
                }
                c37027HhM.A01 = null;
            } catch (IllegalArgumentException e3) {
                c39705ItX.mo2e("DeviceBondStateBroadcastReceiver", "Broadcast receiver failed to unregister", e3);
            }
        }
        C37028HhN c37028HhN = this.A0K;
        synchronized (c37028HhN.A04) {
            try {
                c37028HhN.A00.unregisterReceiver(c37028HhN);
                HandlerThread handlerThread4 = c37028HhN.A02;
                if (handlerThread4 != null) {
                    handlerThread4.interrupt();
                }
                c37028HhN.A02 = null;
                Handler handler7 = c37028HhN.A01;
                if (handler7 != null) {
                    handler7.removeCallbacksAndMessages(null);
                }
                Handler handler8 = c37028HhN.A01;
                if (handler8 != null && (looper2 = handler8.getLooper()) != null) {
                    looper2.quit();
                }
                c37028HhN.A01 = null;
            } catch (IllegalArgumentException e4) {
                c39705ItX.mo2e("WiFiGlobalSettingBroadcastReceiver", "Broadcast receiver failed to unregister", e4);
            }
        }
        C37025HhK c37025HhK = this.A0L;
        synchronized (c37025HhK.A03) {
            try {
                c37025HhK.A00.unregisterReceiver(c37025HhK);
                HandlerThread handlerThread5 = c37025HhK.A02;
                if (handlerThread5 != null) {
                    handlerThread5.interrupt();
                }
                c37025HhK.A02 = null;
                Handler handler9 = c37025HhK.A01;
                if (handler9 != null) {
                    handler9.removeCallbacksAndMessages(null);
                }
                Handler handler10 = c37025HhK.A01;
                if (handler10 != null && (looper = handler10.getLooper()) != null) {
                    looper.quit();
                }
                c37025HhK.A01 = null;
            } catch (IllegalArgumentException e5) {
                c39705ItX.mo2e("WiredPortBroadcastReceiver", "Broadcast receiver failed to unregister", e5);
            }
        }
        C0DX.A09(2062494649, iA03);
    }

    @Override // p000X.InterfaceC44500Kxh
    public void start() {
        BluetoothManager bluetoothManager;
        BluetoothAdapter adapter;
        synchronized (this.A0B) {
            JR8 jr8 = this.A0G;
            EnumC39838Ivj enumC39838Ivj = this.A00;
            C24750yX.A0G(enumC39838Ivj, 0);
            C1P1 c1p1 = jr8.A00;
            String str = jr8.A01.format(new Date());
            C24750yX.A0C(str);
            c1p1.A04(new BTR(enumC39838Ivj, str));
            if (this.A00 == EnumC39838Ivj.A05) {
                C39705ItX.A00.mo1e("LinkedAppManagerImpl", AbstractC10760Rg.A0V("Cannot start LinkedAppManagerImpl on SDK ", Build.VERSION.SDK_INT));
            } else if (A03(this)) {
                int andSet = this.A0O.getAndSet(2);
                if (andSet != 2) {
                    this.A05.A03(new C23917BQu(System.currentTimeMillis(), 2));
                    if (andSet == 0) {
                        C39705ItX.A00.mo3i("LinkedAppManagerImpl", "Starting LinkedAppManagerImpl with Bluetooth Permission Granted");
                    } else if (andSet == 1) {
                        C39705ItX.A00.mo3i("LinkedAppManagerImpl", "Starting LinkedAppManagerImpl again with Bluetooth Permission Granted. Previously the permission was not granted.");
                        A02(this, A00(new BT8(C0RG.A00, "Bluetooth permission was just recently granted, so ACDC is recreating all devices with their bluetooth name and capabilities.", 3003), this, C17700kr.A00));
                    }
                    C37026HhL c37026HhL = this.A0I;
                    synchronized (c37026HhL.A04) {
                        Object systemService = c37026HhL.A00.getSystemService("bluetooth");
                        c37026HhL.A03.A04((!(systemService instanceof BluetoothManager) || (bluetoothManager = (BluetoothManager) systemService) == null || (adapter = bluetoothManager.getAdapter()) == null) ? false : adapter.isEnabled() ? EnumC39786Iut.A03 : EnumC39786Iut.A02);
                        HandlerThread handlerThread = (HandlerThread) c37026HhL.A05.invoke("BluetoothGlobalSettingBrodcastReceiver");
                        c37026HhL.A02 = handlerThread;
                        if (handlerThread == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (!handlerThread.isAlive()) {
                            handlerThread.start();
                        }
                        c37026HhL.A01 = AbstractC36437HSs.A0W(handlerThread);
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
                        Context context = c37026HhL.A00;
                        Handler handler = c37026HhL.A01;
                        if (handler == null) {
                            throw AnonymousClass001.A0O();
                        }
                        AbstractC08530Ft.A05(c37026HhL, context, intentFilter, handler, 2);
                    }
                    C37031HhQ c37031HhQ = this.A0H;
                    synchronized (c37031HhQ.A04) {
                        HandlerThread handlerThread2 = (HandlerThread) c37031HhQ.A05.invoke("BluetoothConnectivityIndicatorBroadcastReceiver");
                        c37031HhQ.A02 = handlerThread2;
                        if (handlerThread2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (!handlerThread2.isAlive()) {
                            handlerThread2.start();
                        }
                        c37031HhQ.A01 = AbstractC36437HSs.A0W(handlerThread2);
                        IntentFilter intentFilter2 = new IntentFilter();
                        intentFilter2.addAction("android.bluetooth.device.action.ACL_CONNECTED");
                        intentFilter2.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                        intentFilter2.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
                        intentFilter2.addAction(AbstractC165597oP.A00(145));
                        Context context2 = c37031HhQ.A00;
                        Handler handler2 = c37031HhQ.A01;
                        if (handler2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        AbstractC08530Ft.A05(c37031HhQ, context2, intentFilter2, handler2, 2);
                    }
                    C37027HhM c37027HhM = this.A0J;
                    synchronized (c37027HhM.A03) {
                        HandlerThread handlerThread3 = (HandlerThread) c37027HhM.A04.invoke("DeviceBondStateBroadcastReceiver");
                        c37027HhM.A02 = handlerThread3;
                        if (handlerThread3 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (!handlerThread3.isAlive()) {
                            handlerThread3.start();
                        }
                        c37027HhM.A01 = AbstractC36437HSs.A0W(handlerThread3);
                        IntentFilter intentFilter3 = new IntentFilter();
                        intentFilter3.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
                        Context context3 = c37027HhM.A00;
                        Handler handler3 = c37027HhM.A01;
                        if (handler3 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        AbstractC08530Ft.A05(c37027HhM, context3, intentFilter3, handler3, 2);
                    }
                    C37028HhN c37028HhN = this.A0K;
                    synchronized (c37028HhN.A04) {
                        HandlerThread handlerThread4 = (HandlerThread) c37028HhN.A05.invoke("WiFiGlobalSettingBroadcastReceiver");
                        c37028HhN.A02 = handlerThread4;
                        if (handlerThread4 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (!handlerThread4.isAlive()) {
                            handlerThread4.start();
                        }
                        c37028HhN.A01 = AbstractC36437HSs.A0W(handlerThread4);
                        IntentFilter intentFilter4 = new IntentFilter();
                        intentFilter4.addAction(AbstractC93724aA.A00(27));
                        intentFilter4.addAction(AbstractC165597oP.A00(146));
                        Context context4 = c37028HhN.A00;
                        Handler handler4 = c37028HhN.A01;
                        if (handler4 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        AbstractC08530Ft.A05(c37028HhN, context4, intentFilter4, handler4, 2);
                    }
                    C37025HhK c37025HhK = this.A0L;
                    synchronized (c37025HhK.A03) {
                        HandlerThread handlerThread5 = (HandlerThread) c37025HhK.A04.invoke("WiredPortBroadcastReceiver");
                        c37025HhK.A02 = handlerThread5;
                        if (handlerThread5 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (!handlerThread5.isAlive()) {
                            handlerThread5.start();
                        }
                        c37025HhK.A01 = AbstractC36437HSs.A0W(handlerThread5);
                        IntentFilter intentFilter5 = new IntentFilter();
                        intentFilter5.addAction("com.meta.wearable.acdc.sdk.port_changed_action");
                        Context context5 = c37025HhK.A00;
                        Handler handler5 = c37025HhK.A01;
                        if (handler5 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        AbstractC08530Ft.A05(c37025HhK, context5, intentFilter5, handler5, 2);
                    }
                    this.A01 = this.A09.A04(new C43768Kkq(this, 9));
                }
            } else if (this.A0O.getAndSet(1) == 0) {
                this.A05.A03(new C23917BQu(System.currentTimeMillis(), 2));
                C39705ItX.A00.mo3i("LinkedAppManagerImpl", "Starting LinkedAppManagerImpl with Bluetooth Permission Revoked.");
                this.A01 = this.A09.A04(new C43768Kkq(this, 10));
            }
        }
    }
}
