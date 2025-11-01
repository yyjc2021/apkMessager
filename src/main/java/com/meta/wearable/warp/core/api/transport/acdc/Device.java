package com.meta.wearable.warp.core.api.transport.acdc;

import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.meta.wearable.warp.core.api.common.ManagedBufferPool;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.BTR;
import p000X.C03G;
import p000X.C08Q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0BN;
import p000X.C0DX;
import p000X.C0Es;
import p000X.C18N;
import p000X.C18O;
import p000X.C22684Apk;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C28997Dkn;
import p000X.C39706Itb;
import p000X.C39707Itc;
import p000X.C39708Itd;
import p000X.C40801JTc;
import p000X.C42911uX;
import p000X.C43308Kcq;
import p000X.C43328KdV;
import p000X.C43336Kdd;
import p000X.C43346Kdu;
import p000X.C43358Ke6;
import p000X.C46119Lqo;
import p000X.C48M;
import p000X.C4D0;
import p000X.EnumC39789Iuw;
import p000X.EnumC39790Iux;
import p000X.EnumC39827IvY;
import p000X.EnumC39954Ixb;
import p000X.HV9;
import p000X.HVe;
import p000X.HZH;
import p000X.IF0;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44399Kw2;
import p000X.InterfaceC44402Kw5;
import p000X.InterfaceC44501Kxj;
import p000X.InterfaceC44566Kym;
import p000X.InterfaceC44618Kzc;
import p000X.InterfaceC880948m;
import p000X.J0B;
import p000X.J1K;
import p000X.JUI;
import p000X.JUa;
import p000X.PbY;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class Device {
    public C46119Lqo A00;
    public InterfaceC44399Kw2 A01;
    public InterfaceC44399Kw2 A02;
    public JUa A03;
    public C40801JTc A04;
    public JUI A05;
    public Integer A07;
    public Function1 A08;
    public Function2 A09;
    public Function2 A0A;
    public C08Q A0B;
    public InterfaceC880948m A0C;
    public InterfaceC44399Kw2 A0D;
    public Boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public final InterfaceC44566Kym A0I;
    public final IF0 A0J;
    public final InterfaceC44402Kw5 A0K;
    public final AtomicBoolean A0L;
    public final AtomicBoolean A0M;
    public final C4D0 A0P;
    public volatile EnumC39827IvY A0S;
    public volatile String A0T = "Pending Start";
    public J1K A06 = C39708Itd.A00;
    public final C48M A0Q = new C42911uX();
    public final AtomicBoolean A0N = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A0O = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A0R = AbstractC36435HSq.A1K(false);

    public Device(C46119Lqo c46119Lqo, InterfaceC44566Kym interfaceC44566Kym, IF0 if0, InterfaceC44402Kw5 interfaceC44402Kw5) {
        this.A0I = interfaceC44566Kym;
        this.A0J = if0;
        this.A0K = interfaceC44402Kw5;
        this.A0P = if0.A06;
        this.A00 = c46119Lqo;
        this.A0M = AbstractC36435HSq.A1K(if0.A03 == null);
        this.A0L = AbstractC36435HSq.A1K(true);
    }

    public static final Boolean A00(Device device) {
        String str;
        boolean z = device.A0E;
        if (z == null) {
            IF0 if0 = device.A0J;
            InterfaceC44501Kxj interfaceC44501Kxj = if0.A03;
            if (interfaceC44501Kxj == null) {
                A0A(device, "Version enforcing skipped: No version enforcer configured");
            } else {
                C46119Lqo c46119Lqo = device.A00;
                EnumC39954Ixb enumC39954Ixb = (EnumC39954Ixb) c46119Lqo.A00;
                String str2 = c46119Lqo.A06;
                if (str2 == null || str2.length() <= 0) {
                    str2 = null;
                }
                BTR btr = new BTR(enumC39954Ixb, str2);
                try {
                    interfaceC44501Kxj.AEs(btr);
                    try {
                        if (btr.A01 == null) {
                            return null;
                        }
                        interfaceC44501Kxj.AEr(btr);
                        device.A0M.set(true);
                        A0A(device, "Version enforcing succeed. Wifi-Direct supported");
                    } catch (J0B unused) {
                        A0A(device, "Version enforcing succeed without Wifi-Direct support.");
                        device.A0M.set(false);
                    }
                } catch (J0B e) {
                    A0A(device, AbstractC10760Rg.A1C("Version enforcing failed: ", e));
                    A08(device, new PbY(e));
                    EnumC39790Iux enumC39790Iux = e.error;
                    String strA1C = AbstractC10760Rg.A1C("Version enforcing failed: ", e);
                    int iOrdinal = enumC39790Iux.ordinal();
                    if (iOrdinal == 0) {
                        str = "FoA app version is too old";
                    } else if (iOrdinal == 1) {
                        str = "MWA app version is too old";
                    } else {
                        if (iOrdinal != 2) {
                            throw C18N.A16();
                        }
                        str = "Wearable device firmware version is too old";
                    }
                    WarpLog.Companion.m481e("WARP.ACDCDevice", AbstractC10760Rg.A0x("Version Enforcement failed: ", str, ": ", strA1C), new String[0]);
                    InterfaceC44618Kzc interfaceC44618Kzc = if0.A02;
                    if (interfaceC44618Kzc != null) {
                        String strA03 = C24750yX.A03(device.A00.A01);
                        C46119Lqo c46119Lqo2 = device.A00;
                        interfaceC44618Kzc.C0P(strA03, c46119Lqo2.A05, ((EnumC39954Ixb) c46119Lqo2.A00).deviceName, str, strA1C);
                    }
                    A0C(device, "Version enforcing failed");
                    z = false;
                }
            }
            z = true;
            device.A0E = z;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Device device, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        C48M c48m;
        JUI jui;
        Function0 function0;
        if (C28997Dkn.A00(44, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(device, interfaceC09350Kg, 44);
            }
        }
        Object obj = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                if (!device.A0N.get()) {
                    WarpLog.Companion.m486w("WARP.ACDCDevice", "Requested start connection but device is not started", (Throwable) null);
                    return C0Es.A00;
                }
                A0A(device, "Start connections");
                device.A0O.set(false);
                c48m = device.A0Q;
                AbstractC36439HSu.A1V(device, c48m, c28997Dkn, 1);
                if (c48m.Bej(c28997Dkn) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                c48m = (C48M) c28997Dkn.A02;
                device = (Device) c28997Dkn.A01;
                C0AX.A01(obj);
            }
            InterfaceC880948m interfaceC880948m = device.A0C;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            device.A0C = null;
            EnumC39827IvY enumC39827IvY = device.A0S;
            if (enumC39827IvY != null) {
                int iOrdinal = enumC39827IvY.ordinal();
                boolean z = true;
                if (iOrdinal != 4 && iOrdinal != 5) {
                    z = false;
                }
                if (z) {
                    if (C18O.A1Y(A00(device), false)) {
                        A0A(device, "Not starting connections: version enforcing failed");
                        return C0Es.A00;
                    }
                    if (device.A03 != null) {
                        WarpLog.Companion.m483i("WARP.ACDCDevice", "Requested start connection but connection already exists");
                        return C0Es.A00;
                    }
                    A07(device);
                    A0C(device, "Starting Connections");
                    EnumC39954Ixb enumC39954Ixb = (EnumC39954Ixb) device.A00.A00;
                    if (enumC39954Ixb.requireSnam) {
                        Connection connectionAfy = device.A0I.Afy();
                        boolean z2 = enumC39954Ixb.awaitSnamForDataX;
                        C4D0 c4d0 = device.A0P;
                        C18O.A1L(connectionAfy, 1, c4d0);
                        jui = new JUI();
                        jui.A00 = connectionAfy;
                        jui.A06 = z2;
                        jui.A04 = c4d0;
                        jui.A07 = "Starting...";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        jui = null;
                    }
                    if (jui != null) {
                        jui.A02 = AbstractC36435HSq.A1M(device, 33);
                        jui.A03 = new C43358Ke6(device, 0);
                    } else {
                        jui = null;
                    }
                    device.A05 = jui;
                    C40801JTc c40801JTc = device.A04;
                    if (c40801JTc == null) {
                        Connection connectionAfy2 = device.A0I.Afy();
                        C46119Lqo c46119Lqo = device.A00;
                        C24750yX.A0G(connectionAfy2, 1);
                        C24750yX.A0G(c46119Lqo, 2);
                        c40801JTc = new C40801JTc();
                        c40801JTc.A01 = connectionAfy2;
                        c40801JTc.A00 = c46119Lqo;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c40801JTc.A03 = AbstractC36435HSq.A1L(device, 90);
                        c40801JTc.A04 = new C43346Kdu(device, 25);
                    }
                    device.A04 = c40801JTc;
                    C0Es c0Es = C0Es.A00;
                    c48m.DGa(null);
                    C40801JTc c40801JTc2 = device.A04;
                    if (c40801JTc2 != null) {
                        LocalChannel localChannel = new LocalChannel(c40801JTc2.A01, 100);
                        localChannel.onClosed = new HZH(c40801JTc2, 21);
                        localChannel.onReceived = new HV9(c40801JTc2, 7);
                        localChannel.onError = new HV9(c40801JTc2, 8);
                        c40801JTc2.A02 = localChannel;
                        WarpLog.Companion.m483i("WARP.ACDCPeerBuildInfo", "channel started");
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(0);
                        byteBufferAllocateDirect.put(new byte[0]);
                        byteBufferAllocateDirect.flip();
                        AbstractC36440HSv.A19(localChannel, 1, byteBufferAllocateDirect);
                    }
                    JUI jui2 = device.A05;
                    if (jui2 == null) {
                        c28997Dkn.A01 = null;
                        c28997Dkn.A02 = null;
                        c28997Dkn.A00 = 2;
                        if (A02(device, c28997Dkn) == c0ay) {
                            return c0ay;
                        }
                        return C0Es.A00;
                    }
                    JUI.A00(jui2, "Opending SNAM channel");
                    LocalChannel localChannel2 = new LocalChannel(jui2.A00, 28);
                    localChannel2.onClosed = new HZH(jui2, 22);
                    localChannel2.onReceived = new HV9(jui2, 9);
                    localChannel2.onError = new HV9(jui2, 10);
                    jui2.A01 = localChannel2;
                    JUI.A00(jui2, "SNAM channel opened");
                    AbstractC36440HSv.A19(localChannel2, SnAppManagerProtos.INSTANCE.getAppControlRequestMessageType(true), SnAppManagerProtos.createAppControlRequest(true, 29));
                    InterfaceC880948m interfaceC880948mA02 = jui2.A05;
                    if (interfaceC880948mA02 == null) {
                        interfaceC880948mA02 = AbstractC42681u7.A02(null, null, new C43328KdV(jui2, null, 26), jui2.A04, 3);
                    }
                    jui2.A05 = interfaceC880948mA02;
                    if (jui2.A06 || (function0 = jui2.A02) == null) {
                        return c0Es;
                    }
                    function0.invoke();
                    return c0Es;
                }
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Not starting connections: link state: ");
            A0A(device, AnonymousClass001.A0b(device.A0S, sbA0k));
            return C0Es.A00;
        } finally {
            c48m.DGa(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(Device device, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        C03G c03gA0x;
        C48M c48m;
        if (C22712AqD.A02(49, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(device, interfaceC09350Kg, 49);
            }
        }
        Object obj = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (!device.A0N.get()) {
                WarpLog.Companion.m486w("WARP.ACDCDevice", "Requested start DataX Connection for Calling but device is not started", (Throwable) null);
                return C0Es.A00;
            }
            c03gA0x = AbstractC22352AkD.A0x();
            c48m = device.A0Q;
            C22712AqD.A00(device, c03gA0x, c48m, c22712AqD, 1);
            if (c48m.Bej(c22712AqD) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c48m = (C48M) c22712AqD.A03;
            c03gA0x = (C03G) c22712AqD.A02;
            device = (Device) c22712AqD.A01;
            C0AX.A01(obj);
        }
        try {
            if (device.A03 != null) {
                WarpLog.Companion.m486w("WARP.ACDCDevice", "Requested start DataX Connection but connection already exists", (Throwable) null);
                return C0Es.A00;
            }
            A0C(device, "Starting DataX Connection");
            Connection connectionAfy = device.A0I.Afy();
            InterfaceC44402Kw5 interfaceC44402Kw5 = device.A0K;
            int i3 = device.A0J.A00;
            C24750yX.A0G(connectionAfy, 1);
            JUa jUa = new JUa();
            jUa.A02 = connectionAfy;
            jUa.A01 = AppLinksTransportProvider.DATAX_INCOMING_MTU;
            jUa.A05 = interfaceC44402Kw5;
            jUa.A00 = i3;
            jUa.A0A = "Starting...";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            jUa.A08 = AbstractC36435HSq.A1L(device, 91);
            jUa.A07 = AbstractC36435HSq.A1M(device, 34);
            jUa.A09 = new C43358Ke6(device, 1);
            jUa.A04 = new ManagedBufferPool(5, 20, jUa.A01);
            c03gA0x.element = jUa;
            device.A03 = jUa;
            C0Es c0Es = C0Es.A00;
            c48m.DGa(null);
            JUa jUa2 = (JUa) c03gA0x.element;
            if (jUa2 == null) {
                return c0Es;
            }
            if (jUa2.A03 != null) {
                WarpLog.Companion.m481e("WARP.ACDCConnection", "DataX channel already started", new String[0]);
                return c0Es;
            }
            JUa.A00(jUa2, "Starting DataX Channel");
            LocalChannel localChannel = new LocalChannel(jUa2.A02, 42001);
            localChannel.onClosed = new HZH(jUa2, 20);
            localChannel.onReceived = new HVe(3, localChannel, jUa2);
            jUa2.A03 = localChannel;
            JUa.A00(jUa2, "DataX Channel Started");
            WarpLog.Companion.m478d("WARP.ACDCConnection", "Sending registration message");
            LocalChannel localChannel2 = jUa2.A03;
            if (localChannel2 == null) {
                C08Q c08q = jUa2.A09;
                if (c08q == null) {
                    return c0Es;
                }
                c08q.invoke("[Registratino] Not sending - No channel found", null, true, "Missing DataX channel");
                return c0Es;
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
            byteBufferAllocateDirect.putInt(jUa2.A00);
            byteBufferAllocateDirect.flip();
            AbstractC36440HSv.A19(localChannel2, 52986, byteBufferAllocateDirect);
            return c0Es;
        } finally {
            c48m.DGa(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(Device device, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        C48M c48m;
        if (C28997Dkn.A00(45, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(device, interfaceC09350Kg, 45);
            }
        }
        Object obj = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c48m = device.A0Q;
            AbstractC36439HSu.A1V(device, c48m, c28997Dkn, 1);
            if (c48m.Bej(c28997Dkn) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c48m = (C48M) c28997Dkn.A02;
            device = (Device) c28997Dkn.A01;
            C0AX.A01(obj);
        }
        try {
            A07(device);
            return C0Es.A00;
        } finally {
            c48m.DGa(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(Device device, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        C48M c48m;
        if (C28997Dkn.A00(46, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(device, interfaceC09350Kg, 46);
            }
        }
        Object obj = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            A08(device, new PbY(null));
            c48m = device.A0Q;
            AbstractC36439HSu.A1V(device, c48m, c28997Dkn, 1);
            if (c48m.Bej(c28997Dkn) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c48m = (C48M) c28997Dkn.A02;
            device = (Device) c28997Dkn.A01;
            C0AX.A01(obj);
        }
        try {
            InterfaceC880948m interfaceC880948m = device.A0C;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            device.A0C = null;
            A07(device);
            A0G(device, false);
            A0E(device, false);
            A0F(device, false);
            InterfaceC44399Kw2 interfaceC44399Kw2 = device.A0D;
            if (interfaceC44399Kw2 != null) {
                interfaceC44399Kw2.AP5();
            }
            device.A0D = null;
            InterfaceC44399Kw2 interfaceC44399Kw22 = device.A02;
            if (interfaceC44399Kw22 != null) {
                interfaceC44399Kw22.AP5();
            }
            device.A02 = null;
            InterfaceC44399Kw2 interfaceC44399Kw23 = device.A01;
            if (interfaceC44399Kw23 != null) {
                interfaceC44399Kw23.AP5();
            }
            device.A01 = null;
            return C0Es.A00;
        } finally {
            c48m.DGa(null);
        }
    }

    public static final void A05(C46119Lqo c46119Lqo, Device device) {
        if (C24750yX.areEqual(device.A00, c46119Lqo)) {
            return;
        }
        device.A00 = c46119Lqo;
        WarpLog.Companion.m478d("WARP.ACDCDevice", AnonymousClass001.A0Z(c46119Lqo, "DeviceConfig updated: ", AnonymousClass001.A0k()));
        InterfaceC44618Kzc interfaceC44618Kzc = device.A0J.A02;
        if (interfaceC44618Kzc != null) {
            interfaceC44618Kzc.C0M(c46119Lqo);
        }
    }

    public static final void A06(Device device) {
        if (!device.A0N.get() || !device.A0R.get() || !device.A0M.get() || !device.A0L.get()) {
            if (device.A01 != null) {
                A0A(device, "Terminating High BW Lease");
                InterfaceC44399Kw2 interfaceC44399Kw2 = device.A01;
                if (interfaceC44399Kw2 != null) {
                    interfaceC44399Kw2.AP5();
                }
                device.A01 = null;
                return;
            }
            return;
        }
        if (device.A01 == null) {
            A0A(device, "Creating High BW Lease");
            InterfaceC44618Kzc interfaceC44618Kzc = device.A0J.A02;
            if (interfaceC44618Kzc != null) {
                interfaceC44618Kzc.Ceq(C24750yX.A03(device.A00.A01));
            }
            device.A01 = device.A0I.AKo(new HV9(device, 5), 2);
            if (device.A06 instanceof C39706Itb) {
                EnumC39789Iuw enumC39789Iuw = EnumC39789Iuw.A04;
                C39707Itc c39707Itc = new C39707Itc();
                c39707Itc.A00 = enumC39789Iuw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A08(device, c39707Itc);
            }
        }
    }

    public static final void A07(Device device) {
        A09(device, null);
        JUI jui = device.A05;
        if (jui != null) {
            jui.A02 = null;
            jui.A03 = null;
            LocalChannel localChannel = jui.A01;
            if (localChannel != null) {
                localChannel.close();
            }
            jui.A01 = null;
            JUI.A00(jui, "SNAM channel closed");
        }
        device.A05 = null;
        C40801JTc c40801JTc = device.A04;
        if (c40801JTc != null) {
            c40801JTc.A03 = null;
            c40801JTc.A04 = null;
            LocalChannel localChannel2 = c40801JTc.A02;
            if (localChannel2 != null) {
                localChannel2.close();
            }
            c40801JTc.A02 = null;
        }
        device.A04 = null;
        JUa jUa = device.A03;
        if (jUa != null) {
            jUa.A08 = null;
            jUa.A07 = null;
            jUa.A09 = null;
            LocalChannel localChannel3 = jUa.A03;
            if (localChannel3 != null) {
                localChannel3.close();
            }
            jUa.A03 = null;
            jUa.A06 = null;
        }
        device.A03 = null;
    }

    public static final void A08(Device device, J1K j1k) {
        if (C24750yX.areEqual(device.A06, j1k)) {
            return;
        }
        device.A06 = j1k;
        WarpLog.Companion.m478d("WARP.ACDCDevice", AnonymousClass001.A0Z(j1k, "DeviceState updated: ", AnonymousClass001.A0k()));
        Function2 function2 = device.A0A;
        if (function2 != null) {
            function2.invoke(device.A00, j1k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A09(Device device, Integer num) {
        C39706Itb c39706Itb;
        if (C24750yX.areEqual(device.A07, num)) {
            return;
        }
        Integer num2 = device.A07;
        device.A07 = num;
        if (num != null) {
            A0C(device, AnonymousClass001.A0Z(num, "Link Ready: ", AnonymousClass001.A0k()));
        }
        InterfaceC44618Kzc interfaceC44618Kzc = device.A0J.A02;
        if (interfaceC44618Kzc != null) {
            String strA03 = C24750yX.A03(device.A00.A01);
            Integer num3 = num;
            if (num == null) {
                num3 = num2;
            }
            interfaceC44618Kzc.C0N(num3, strA03, device.A00.A05, AnonymousClass001.A1S(num));
        }
        EnumC39827IvY enumC39827IvY = device.A0S;
        if (enumC39827IvY == null) {
            enumC39827IvY = EnumC39827IvY.A06;
        }
        if (num == null) {
            if (!(device.A06 instanceof PbY)) {
                A08(device, new PbY(null));
            }
            if (num2 != null) {
                int iIntValue = num2.intValue();
                C08Q c08q = device.A0B;
                if (c08q != null) {
                    c08q.invoke(Integer.valueOf(iIntValue), false, device, enumC39827IvY);
                    return;
                }
                return;
            }
            return;
        }
        C08Q c08q2 = device.A0B;
        if (c08q2 != null) {
            c08q2.invoke(num, true, device, enumC39827IvY);
        }
        C46119Lqo c46119Lqo = device.A00;
        UUID uuid = (UUID) c46119Lqo.A01;
        EnumC39954Ixb enumC39954Ixb = (EnumC39954Ixb) c46119Lqo.A00;
        String str = c46119Lqo.A06;
        String str2 = c46119Lqo.A03;
        String str3 = c46119Lqo.A05;
        String str4 = c46119Lqo.A04;
        C24750yX.A0G(uuid, 0);
        C24750yX.A0G(enumC39954Ixb, 1);
        A05(new C46119Lqo(enumC39954Ixb, num, str, str2, str3, str4, uuid), device);
        if (enumC39827IvY != EnumC39827IvY.A06 || device.A01 == null) {
            EnumC39789Iuw enumC39789Iuw = enumC39827IvY == EnumC39827IvY.A04 ? EnumC39789Iuw.A04 : EnumC39789Iuw.A02;
            C39706Itb c39706Itb2 = new C39706Itb();
            c39706Itb2.A00 = enumC39789Iuw;
            c39706Itb = c39706Itb2;
        } else {
            EnumC39789Iuw enumC39789Iuw2 = EnumC39789Iuw.A04;
            C39707Itc c39707Itc = new C39707Itc();
            c39707Itc.A00 = enumC39789Iuw2;
            c39706Itb = c39707Itc;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A08(device, c39706Itb);
    }

    public static final void A0A(Device device, String str) {
        WarpLog.Companion.m483i("WARP.ACDCDevice", str);
        InterfaceC44618Kzc interfaceC44618Kzc = device.A0J.A02;
        if (interfaceC44618Kzc != null) {
            interfaceC44618Kzc.Cbj(str);
        }
    }

    public static final void A0B(Device device, String str) {
        WarpLog.Companion companion;
        Throwable th;
        String str2;
        String str3;
        if (!device.A0N.get()) {
            companion = WarpLog.Companion;
            th = null;
            str2 = "WARP.ACDCDevice";
            str3 = "Not scheduling retry. Device not started (or already stopped).";
        } else {
            if (!device.A0O.getAndSet(true)) {
                C0BN c0bn = new C0BN();
                AbstractC42681u7.A02(null, null, new C22684Apk(device, (InterfaceC09350Kg) null, c0bn), device.A0P, 3);
                if (c0bn.element) {
                    A0C(device, AbstractC10760Rg.A0Z("Scheduled retry: ", str));
                    WarpLog.Companion.m483i("WARP.ACDCDevice", AbstractC10760Rg.A0Z("Scheduled retry in 500ms. Fail reason: ", str));
                    return;
                }
                return;
            }
            companion = WarpLog.Companion;
            th = null;
            str2 = "WARP.ACDCDevice";
            str3 = "Not scheduling retry. Already waiting for retry.";
        }
        companion.m486w(str2, str3, th);
    }

    public static final void A0C(Device device, String str) {
        WarpLog.Companion.m478d("WARP.ACDCDevice", AbstractC10760Rg.A0Z("[DebugStats] ", str));
        device.A0T = str;
    }

    public static final void A0D(Device device, String str, String str2) {
        WarpLog.Companion.m481e("WARP.ACDCDevice", AbstractC10760Rg.A0x("ConnectivityError: ", str, ": ", str2), new String[0]);
        InterfaceC44618Kzc interfaceC44618Kzc = device.A0J.A02;
        if (interfaceC44618Kzc != null) {
            interfaceC44618Kzc.C0U(C24750yX.A03(device.A00.A01), device.A00.A05, str, str2);
        }
    }

    public static final void A0E(Device device, boolean z) {
        if (device.A0F != z) {
            device.A0F = z;
            if (!z) {
                A09(device, null);
                A0G(device, false);
            }
            Function2 function2 = device.A09;
            if (function2 != null) {
                AbstractC22354AkF.A1Y(device.A00, function2, z);
            }
            InterfaceC44618Kzc interfaceC44618Kzc = device.A0J.A02;
            if (interfaceC44618Kzc != null) {
                interfaceC44618Kzc.BpR(C24750yX.A03(device.A00.A01), null, z);
            }
        }
    }

    public static final void A0F(Device device, boolean z) {
        if (device.A0G != z) {
            device.A0G = z;
            if (!z) {
                A0E(device, false);
            }
            InterfaceC44618Kzc interfaceC44618Kzc = device.A0J.A02;
            if (interfaceC44618Kzc != null) {
                String strA03 = C24750yX.A03(device.A00.A01);
                C46119Lqo c46119Lqo = device.A00;
                interfaceC44618Kzc.C0T(c46119Lqo, strA03, c46119Lqo.A05, z);
            }
        }
    }

    public static final void A0G(Device device, boolean z) {
        if (device.A0H != z) {
            device.A0H = z;
            InterfaceC44618Kzc interfaceC44618Kzc = device.A0J.A02;
            if (interfaceC44618Kzc != null) {
                interfaceC44618Kzc.Cep(C24750yX.A03(device.A00.A01), z);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (A0I(r5) == r8) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[Catch: all -> 0x00b2, TryCatch #0 {all -> 0x00b2, blocks: (B:28:0x0078, B:30:0x007c, B:31:0x0089, B:33:0x008f, B:34:0x009b), top: B:44:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008f A[Catch: all -> 0x00b2, TryCatch #0 {all -> 0x00b2, blocks: (B:28:0x0078, B:30:0x007c, B:31:0x0089, B:33:0x008f, B:34:0x009b), top: B:44:0x0078 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0H(InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C28997Dkn c28997Dkn;
        C48M c48m;
        Device device;
        InterfaceC44399Kw2 interfaceC44399Kw2BkY;
        InterfaceC44399Kw2 interfaceC44399Kw2AKo;
        if (C28997Dkn.A00(43, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 43);
            }
        }
        Object obj = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            this.A0N.set(true);
            A0C(this, "Starting...");
            if (C18O.A1Y(A00(this), false)) {
                c28997Dkn.A00 = 1;
            } else {
                c48m = this.A0Q;
                AbstractC36439HSu.A1V(this, c48m, c28997Dkn, 2);
                if (c48m.Bej(c28997Dkn) != c0ay) {
                    device = this;
                    interfaceC44399Kw2BkY = device.A0D;
                    if (interfaceC44399Kw2BkY == null) {
                    }
                    device.A0D = interfaceC44399Kw2BkY;
                    interfaceC44399Kw2AKo = device.A02;
                    if (interfaceC44399Kw2AKo == null) {
                    }
                    device.A02 = interfaceC44399Kw2AKo;
                    A0C(device, "Created Medium Bandwidth Lease");
                    AbstractC36439HSu.A1V(c48m, null, c28997Dkn, 3);
                    A06(device);
                    C0Es c0Es = C0Es.A00;
                    c48m.DGa(null);
                    return c0Es;
                }
            }
            return c0ay;
        }
        if (i2 == 1) {
            C0AX.A01(obj);
            return C0Es.A00;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                throw AnonymousClass001.A0N();
            }
            c48m = (C48M) c28997Dkn.A01;
            try {
                C0AX.A01(obj);
                C0Es c0Es2 = C0Es.A00;
                c48m.DGa(null);
                return c0Es2;
            } catch (Throwable th) {
                th = th;
                c48m.DGa(null);
                throw th;
            }
        }
        c48m = (C48M) c28997Dkn.A02;
        device = (Device) c28997Dkn.A01;
        C0AX.A01(obj);
        try {
            interfaceC44399Kw2BkY = device.A0D;
            if (interfaceC44399Kw2BkY == null) {
                interfaceC44399Kw2BkY = device.A0I.BkY(new C43346Kdu(device, 24));
            }
            device.A0D = interfaceC44399Kw2BkY;
            interfaceC44399Kw2AKo = device.A02;
            if (interfaceC44399Kw2AKo == null) {
                interfaceC44399Kw2AKo = device.A0I.AKo(new HV9(device, 6), 1);
            }
            device.A02 = interfaceC44399Kw2AKo;
            A0C(device, "Created Medium Bandwidth Lease");
            AbstractC36439HSu.A1V(c48m, null, c28997Dkn, 3);
            A06(device);
            C0Es c0Es22 = C0Es.A00;
            c48m.DGa(null);
            return c0Es22;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0I(InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        if (C43308Kcq.A04(44, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 44);
            }
        }
        Object obj = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            WarpLog.Companion companion = WarpLog.Companion;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Stopping device ");
            companion.m483i("WARP.ACDCDevice", AnonymousClass001.A0b(this.A00.A01, sbA0k));
            this.A0N.set(false);
            this.A0R.set(false);
            c43308KcqA02.A00 = 1;
            if (A04(this, c43308KcqA02) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        WarpLog.Companion.m483i("WARP.ACDCDevice", "Stopped device");
        return C0Es.A00;
    }

    public final void A0J() {
        if (this.A0R.getAndSet(true)) {
            return;
        }
        AbstractC42681u7.A02(null, null, new C43336Kdd(this, null, 40), this.A0P, 3);
    }

    public final void finalize() {
        int iA03 = C0DX.A03(-1291004084);
        WarpLog.Companion.m478d("WARP.ACDCDevice", "Garbage collected");
        C0DX.A09(790146094, iA03);
    }
}
