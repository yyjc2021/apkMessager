package com.meta.wearable.warp.core.api.transport.acdc;

import android.content.Context;
import android.os.Build;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksDevice;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.datax.LocalChannel;
import com.meta.wearable.warp.core.intf.transport.IJavaTransport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC08530Ft;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC42681u7;
import p000X.AbstractC43451vZ;
import p000X.AbstractC63382tr;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C08Q;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0CN;
import p000X.C0DX;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0LZ;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C17K;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C28997Dkn;
import p000X.C36627Hac;
import p000X.C42811uK;
import p000X.C42886KPl;
import p000X.C42911uX;
import p000X.C43304Kcm;
import p000X.C43328KdV;
import p000X.C43336Kdd;
import p000X.C43346Kdu;
import p000X.C46119Lqo;
import p000X.C48M;
import p000X.C4D0;
import p000X.C79433mZ;
import p000X.E9A;
import p000X.ECE;
import p000X.EnumC39789Iuw;
import p000X.EnumC39954Ixb;
import p000X.HVe;
import p000X.HZH;
import p000X.IF0;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44399Kw2;
import p000X.InterfaceC44401Kw4;
import p000X.InterfaceC44402Kw5;
import p000X.InterfaceC44500Kxh;
import p000X.InterfaceC44618Kzc;
import p000X.J1K;
import p000X.JUa;

/* loaded from: classes8.dex */
public final class Transport implements E9A, IJavaTransport {
    public InterfaceC44402Kw5 A00;
    public Function3 A01;
    public boolean A02;
    public InterfaceC44399Kw2 A03;
    public boolean A04;
    public final IF0 A05;
    public final Map A06;
    public final Map A07;
    public final Map A08;
    public final Set A09;
    public final AtomicBoolean A0A;
    public final AtomicBoolean A0B;
    public final AtomicInteger A0C;
    public final AtomicInteger A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final C4D0 A0G;
    public final C48M A0H = new C42911uX();
    public final List A0I;
    public volatile String A0J;

    public Transport(IF0 if0) {
        this.A05 = if0;
        this.A0G = if0.A06;
        Integer num = C0RG.A0C;
        this.A0F = AnonymousClass016.A00(num, new HZH(this, 24));
        this.A0E = AnonymousClass016.A00(num, new HZH(this, 23));
        this.A09 = AbstractC165607oQ.A1B();
        this.A07 = C18N.A10();
        this.A08 = C18N.A10();
        this.A06 = C18N.A10();
        this.A0C = new AtomicInteger(0);
        this.A0D = new AtomicInteger(0);
        this.A0A = AbstractC36435HSq.A1K(false);
        this.A0I = AnonymousClass001.A0t();
        this.A0B = AbstractC36435HSq.A1K(false);
        this.A0J = "Pending Initialization";
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010a A[Catch: all -> 0x0148, TryCatch #0 {all -> 0x0148, blocks: (B:53:0x0101, B:54:0x0104, B:56:0x010a, B:57:0x0116, B:58:0x0119), top: B:66:0x0101 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0119 A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #0 {all -> 0x0148, blocks: (B:53:0x0101, B:54:0x0104, B:56:0x010a, B:57:0x0116, B:58:0x0119), top: B:66:0x0101 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Transport transport, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        C48M c48m;
        String str;
        if (C28997Dkn.A00(47, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(transport, interfaceC09350Kg, 47);
            }
        }
        Object objA03 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA03);
                c48m = transport.A0H;
                AbstractC36439HSu.A1V(transport, c48m, c28997Dkn, 1);
                if (c48m.Bej(c28997Dkn) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    c48m = (C48M) c28997Dkn.A02;
                    transport = (Transport) c28997Dkn.A01;
                    try {
                        C0AX.A01(objA03);
                        if (AnonymousClass001.A1U(objA03)) {
                            WarpLog.Companion.m481e("WARP.ACDCTransport", "Start failed: ACDC registration failed", new String[0]);
                        } else {
                            A05(transport, "Awaiting device discovery...");
                            C0K4 c0k4 = transport.A0E;
                            transport.A03 = ((InterfaceC44500Kxh) c0k4.getValue()).BkX(new C43346Kdu(transport, 26));
                            ((InterfaceC44500Kxh) c0k4.getValue()).start();
                            A06(transport, "ACDC transport started");
                            transport.A04 = true;
                        }
                        C0Es c0Es = C0Es.A00;
                        c48m.DGa(null);
                        return c0Es;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                c48m = (C48M) c28997Dkn.A02;
                transport = (Transport) c28997Dkn.A01;
                C0AX.A01(objA03);
            }
            if (!transport.A0B.get()) {
                A06(transport, "Start skipped: ACDC transport is not started");
            } else if (transport.A04) {
                A06(transport, "Start skipped: ACDC transport is active");
            } else {
                IF0 if0 = transport.A05;
                Context context = if0.A01;
                boolean z = false;
                ArrayList arrayListA0v = AbstractC22355AkG.A0v(context, 0);
                int i3 = Build.VERSION.SDK_INT;
                if (29 <= i3) {
                    if (i3 >= 31) {
                        str = i3 < 10001 ? "android.permission.BLUETOOTH_CONNECT" : "android.permission.BLUETOOTH";
                    }
                    arrayListA0v.add(str);
                    if (i3 == 34) {
                        arrayListA0v.add(ECE.A00(428));
                    }
                }
                String[] strArr = (String[]) arrayListA0v.toArray(new String[0]);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (String str2 : strArr) {
                    if (AbstractC08530Ft.A00(context, str2) != 0) {
                        arrayListA0t.add(str2);
                    }
                }
                if (arrayListA0t.isEmpty()) {
                    WarpLog.Companion.m478d(ECE.A00(406), "all required bluetooth permissions are granted");
                    z = true;
                }
                if (z) {
                    String strA03 = C24750yX.A03(UUID.randomUUID());
                    A06(transport, AbstractC10760Rg.A0Z("ACDC AppSessionID: ", strA03));
                    InterfaceC44618Kzc interfaceC44618Kzc = if0.A02;
                    if (interfaceC44618Kzc != null) {
                        interfaceC44618Kzc.Cbh(C0RG.A0C, strA03);
                    }
                    AbstractC36439HSu.A1V(transport, c48m, c28997Dkn, 2);
                    objA03 = A03(transport, c28997Dkn);
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                    if (AnonymousClass001.A1U(objA03)) {
                    }
                } else {
                    A05(transport, "No BT Permission");
                    A07(transport, "Not starting ACDC: no BT Permission", null);
                }
            }
            C0Es c0Es2 = C0Es.A00;
            c48m.DGa(null);
            return c0Es2;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Transport transport, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        C48M c48m;
        if (C28997Dkn.A00(48, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(transport, interfaceC09350Kg, 48);
            }
        }
        Object obj = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c48m = transport.A0H;
            AbstractC36439HSu.A1V(transport, c48m, c28997Dkn, 1);
            if (c48m.Bej(c28997Dkn) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c48m = (C48M) c28997Dkn.A02;
            transport = (Transport) c28997Dkn.A01;
            C0AX.A01(obj);
        }
        try {
            if (transport.A0B.get()) {
                A06(transport, "Stop skipped: ACDC transport is started");
            } else {
                A06(transport, "Stopping ACDC transport");
                transport.A04 = false;
                transport.A0A.set(false);
                InterfaceC44399Kw2 interfaceC44399Kw2 = transport.A03;
                if (interfaceC44399Kw2 != null) {
                    interfaceC44399Kw2.AP5();
                }
                transport.A03 = null;
                Map map = transport.A08;
                synchronized (map) {
                    Iterator itA0v = C18O.A0v(map);
                    while (itA0v.hasNext()) {
                        int iA08 = C18P.A08(itA0v);
                        A06(transport, AbstractC10760Rg.A0i("Remote availability changed: remoteNodeId=", ", available=false", iA08));
                        Function3 function3 = transport.A01;
                        if (function3 == null) {
                            C24750yX.A0O("onRemoteAvailability");
                            throw C0RU.createAndThrow();
                        }
                        function3.invoke(AbstractC22352AkD.A0k(iA08), false, EnumC39789Iuw.A03);
                    }
                    map.clear();
                }
                Map map2 = transport.A07;
                synchronized (map2) {
                    Iterator itA0u = C18O.A0u(map2);
                    while (itA0u.hasNext()) {
                        C43328KdV.A01((Device) itA0u.next(), transport.A0G, 27);
                    }
                    map2.clear();
                }
                Map map3 = transport.A06;
                synchronized (map3) {
                    map3.clear();
                }
                transport.A0D.set(0);
                transport.A0C.set(0);
                A06(transport, "ACDC transport stopped");
                InterfaceC44618Kzc interfaceC44618Kzc = transport.A05.A02;
                if (interfaceC44618Kzc != null) {
                    interfaceC44618Kzc.Cbi();
                }
            }
            c48m.DGa(null);
            return C0Es.A00;
        } catch (Throwable th) {
            c48m.DGa(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(Transport transport, InterfaceC09350Kg interfaceC09350Kg) {
        C43304Kcm c43304Kcm;
        C0CN c0cn;
        InterfaceC44399Kw2 interfaceC44399Kw2BkX;
        if (C43304Kcm.A00(0, interfaceC09350Kg)) {
            c43304Kcm = (C43304Kcm) interfaceC09350Kg;
            int i = c43304Kcm.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43304Kcm.A00 = i - Integer.MIN_VALUE;
            } else {
                c43304Kcm = new C43304Kcm(transport, interfaceC09350Kg, 0);
            }
        }
        Object obj = c43304Kcm.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c43304Kcm.A00;
        String strA00 = AbstractC22351AkC.A00(563);
        if (i2 == 0) {
            C0AX.A01(obj);
            IF0 if0 = transport.A05;
            if (if0.A07) {
                InterfaceC44618Kzc interfaceC44618Kzc = if0.A02;
                if (interfaceC44618Kzc != null) {
                    interfaceC44618Kzc.AAa(strA00);
                }
                A06(transport, "Starting one time device discovery to cache devices");
                C0K4 c0k4 = transport.A0E;
                ((InterfaceC44500Kxh) c0k4.getValue()).start();
                c0cn = new C0CN();
                interfaceC44399Kw2BkX = ((InterfaceC44500Kxh) c0k4.getValue()).BkX(new C36627Hac(41, c0cn, transport));
                c43304Kcm.A01 = transport;
                c43304Kcm.A02 = c0cn;
                c43304Kcm.A03 = interfaceC44399Kw2BkX;
                c43304Kcm.A00 = 1;
                if (AbstractC43451vZ.A01(c43304Kcm, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        interfaceC44399Kw2BkX = (InterfaceC44399Kw2) c43304Kcm.A03;
        c0cn = (C0CN) c43304Kcm.A02;
        transport = (Transport) c43304Kcm.A01;
        C0AX.A01(obj);
        WarpLog.Companion.m478d("WARP.ACDCTransport", AbstractC10760Rg.A0V("Stopping one time device discovery. Cached devices count: ", c0cn.element));
        interfaceC44399Kw2BkX.AP5();
        InterfaceC44618Kzc interfaceC44618Kzc2 = transport.A05.A02;
        if (interfaceC44618Kzc2 != null) {
            interfaceC44618Kzc2.AO7(strA00);
        }
        return C0Es.A00;
    }

    public static final Object A03(Transport transport, InterfaceC09350Kg interfaceC09350Kg) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        if (transport.A02) {
            c42811uK.resumeWith(true);
        } else {
            C42886KPl c42886KPl = new C42886KPl(transport.A05.A01);
            A05(transport, "Registering ACDC...");
            c42886KPl.CmO(new HVe(6, c42811uK, transport));
        }
        return c42811uK.A0F();
    }

    public static final void A04(C46119Lqo c46119Lqo, Transport transport, J1K j1k) {
        List list = transport.A0I;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC44401Kw4) it.next()).invoke(c46119Lqo, j1k);
            }
        }
    }

    @NeverInline
    public static void A05(Transport transport, String str) {
        WarpLog.Companion.m478d("WARP.ACDCTransport", AbstractC10760Rg.A0Z("[DebugStats] ", str));
        transport.A0J = str;
    }

    public static final void A06(Transport transport, String str) {
        WarpLog.Companion.m483i("WARP.ACDCTransport", str);
        InterfaceC44618Kzc interfaceC44618Kzc = transport.A05.A02;
        if (interfaceC44618Kzc != null) {
            interfaceC44618Kzc.Cbj(str);
        }
    }

    @NeverInline
    public static final void A07(Transport transport, String str, String str2) {
        String strA0Z;
        WarpLog.Companion companion = WarpLog.Companion;
        if (str2 == null || (strA0Z = AbstractC10760Rg.A0Z(" - ", str2)) == null) {
            strA0Z = "";
        }
        companion.m481e("WARP.ACDCTransport", AbstractC10760Rg.A0k("Error: ", str, strA0Z), new String[0]);
        InterfaceC44618Kzc interfaceC44618Kzc = transport.A05.A02;
        if (interfaceC44618Kzc != null) {
            interfaceC44618Kzc.Cbg(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A08(InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        C48M c48m;
        Transport transport;
        if (C28997Dkn.A00(49, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 49);
            }
        }
        Object objA03 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA03);
                c48m = this.A0H;
                AbstractC36439HSu.A1V(this, c48m, c28997Dkn, 1);
                if (c48m.Bej(c28997Dkn) == c0ay) {
                    return c0ay;
                }
                transport = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    c48m = (C48M) c28997Dkn.A01;
                    try {
                        C0AX.A01(objA03);
                        Boolean bool = (Boolean) objA03;
                        c48m.DGa(null);
                        return bool;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                c48m = (C48M) c28997Dkn.A02;
                transport = (Transport) c28997Dkn.A01;
                C0AX.A01(objA03);
            }
            AbstractC36439HSu.A1V(c48m, null, c28997Dkn, 2);
            objA03 = A03(transport, c28997Dkn);
            if (objA03 == c0ay) {
                return c0ay;
            }
            Boolean bool2 = (Boolean) objA03;
            c48m.DGa(null);
            return bool2;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }

    public void A09() {
        Object next;
        Device device;
        this.A0A.set(true);
        Map map = this.A07;
        synchronized (map) {
            Iterator itA0u = C18O.A0u(map);
            while (true) {
                if (!itA0u.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = itA0u.next();
                    if (((EnumC39954Ixb) ((Device) next).A00.A00).peerVideoSupported) {
                        break;
                    }
                }
            }
            device = (Device) next;
        }
        if (device == null) {
            WarpLog.Companion.m481e("WARP.ACDCTransport", "High Bandwith request ignored: No linked device with peer video support found", new String[0]);
        } else {
            device.A0J();
        }
    }

    @Override // p000X.E9A
    public void addOnDeviceStateChangedListener(InterfaceC44401Kw4 interfaceC44401Kw4) {
        C24750yX.A0G(interfaceC44401Kw4, 0);
        List list = this.A0I;
        synchronized (list) {
            list.add(interfaceC44401Kw4);
        }
        Map map = this.A07;
        synchronized (map) {
            Iterator itA0u = C18O.A0u(map);
            while (itA0u.hasNext()) {
                Device device = (Device) itA0u.next();
                interfaceC44401Kw4.invoke(device.A00, device.A06);
            }
        }
    }

    public final void finalize() {
        int iA03 = C0DX.A03(1596777797);
        WarpLog.Companion.m478d("WARP.ACDCTransport", "Garbage collected");
        C0DX.A09(514046937, iA03);
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public int getMtu() {
        return AppLinksTransportProvider.DATAX_INCOMING_MTU;
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public void init(InterfaceC44402Kw5 interfaceC44402Kw5, Function3 function3) {
        C24750yX.A0I(interfaceC44402Kw5, function3);
        this.A00 = interfaceC44402Kw5;
        this.A01 = function3;
        C0LZ c0lz = this.A05.A06.getCoroutineContext().get(C17K.A00);
        if (!(c0lz instanceof AbstractC63382tr)) {
            c0lz = null;
        }
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        if (C24750yX.areEqual(c0lz, AbstractC42631u1.A00)) {
            throw AnonymousClass001.A0P("AppLinksTransportProvider must not run on Main thread");
        }
        A05(this, "Initializing...");
        AbstractC42681u7.A02(null, null, new C43336Kdd(this, null, 43), this.A0G, 3);
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public boolean start() {
        A05(this, "Starting...");
        if (this.A00 == null) {
            throw C18N.A0k();
        }
        if (this.A0B.getAndSet(true)) {
            WarpLog.Companion.m486w("WARP.ACDCTransport", "Already started.", (Throwable) null);
            return true;
        }
        C43328KdV.A01(this, this.A0G, 29);
        return true;
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public void stop() {
        WarpLog.Companion companion = WarpLog.Companion;
        companion.m478d("WARP.ACDCTransport", "Stopping ACDC transport");
        if (!this.A0B.getAndSet(false)) {
            companion.m486w("WARP.ACDCTransport", "Already stopped.", (Throwable) null);
        } else {
            A05(this, "Stopping...");
            C43328KdV.A01(this, this.A0G, 30);
        }
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public void write(int i, int i2, ByteBuffer byteBuffer, int i3) {
        StringBuilder sbA0k;
        String str;
        C24750yX.A0G(byteBuffer, 2);
        Map map = this.A08;
        synchronized (map) {
            Device device = (Device) AbstractC93744aC.A0h(map, i3);
            if (device == null) {
                WarpLog.Companion companion = WarpLog.Companion;
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Message with type ");
                sbA0k2.append(i);
                sbA0k2.append(" and size ");
                sbA0k2.append(i2);
                sbA0k2.append(" dropped: No linked device found for node ");
                sbA0k2.append(i3);
                companion.m481e("WARP.ACDCTransport", AnonymousClass001.A0g(sbA0k2, '.'), new String[0]);
                return;
            }
            JUa jUa = device.A03;
            if (jUa == null) {
                String strA0q = AbstractC10760Rg.A0q("Message with type ", " and size ", " dropped: No DataX connection.", i, i2);
                if (device.A0N.get()) {
                    Device.A0D(device, AppLinksDevice.ERROR_MESSAGE_DATAX_SEND_ERROR, strA0q);
                    return;
                } else {
                    WarpLog.Companion.m486w("WARP.ACDCDevice", AbstractC10760Rg.A0q("Message with type ", " and size ", " dropped: Device not started.", i, i2), (Throwable) null);
                    return;
                }
            }
            LocalChannel localChannel = jUa.A03;
            if (localChannel == null) {
                sbA0k = AnonymousClass001.A0k();
                C18P.A1M("Message with type ", " and size ", sbA0k, i, i2);
                str = " dropped: No channel found.";
            } else {
                if (byteBuffer.remaining() <= jUa.A01) {
                    try {
                        AbstractC36440HSv.A19(localChannel, 0, byteBuffer);
                        return;
                    } catch (C79433mZ e) {
                        String strA1C = AbstractC10760Rg.A1C("DataX Send Error: ", e);
                        String message = e.getMessage();
                        C08Q c08q = jUa.A09;
                        if (c08q != null) {
                            c08q.invoke(AppLinksDevice.ERROR_MESSAGE_DATAX_SEND_ERROR, message, AnonymousClass001.A0K(), strA1C);
                            return;
                        }
                        return;
                    }
                }
                sbA0k = AnonymousClass001.A0k();
                C18P.A1M("Message with type ", " and size ", sbA0k, i, i2);
                str = " dropped: Payload too large.";
            }
            String strA0e = AnonymousClass001.A0e(str, sbA0k);
            C08Q c08q2 = jUa.A09;
            if (c08q2 != null) {
                c08q2.invoke(AppLinksDevice.ERROR_MESSAGE_DATAX_SEND_ERROR, strA0e, C18N.A0g(), null);
            }
        }
    }
}
