package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.networkinfo.gen.NetworkInfoCallback;
import com.facebook.rsys.networkinfo.gen.NetworkInfoProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: X.8Ob */
/* loaded from: classes5.dex */
public final class C176798Ob extends NetworkInfoProxy implements C4EN, InterfaceC75583dI {
    public C56982gs A00;
    public C57032gx A01;
    public C185908oy A02;
    public NetworkInfoCallback A03;
    public Integer A04;
    public int A06;
    public Timer A08;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final C273418w A09 = C273518x.A00(67307);
    public final C273418w A0B = C273518x.A00(67308);
    public final C273418w A0A = C273518x.A00(65822);
    public String A05 = XplatRemoteAsset.UNKNOWN;
    public Long A07 = -1L;

    public C176798Ob() {
        Integer num = C0RG.A0C;
        this.A0C = AnonymousClass016.A00(num, C8Oc.A00);
        this.A0D = AnonymousClass016.A00(num, C8Od.A00);
        this.A0E = AnonymousClass016.A00(num, C8Oe.A00);
        this.A0F = AnonymousClass016.A00(num, C176808Of.A00);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r15v0 X.8Ob) */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00d7 A[Catch: all -> 0x0294, TryCatch #1 {, blocks: (B:144:0x0001, B:146:0x0011, B:256:0x0275, B:258:0x027f, B:262:0x028d, B:260:0x0287, B:147:0x0020, B:149:0x0028, B:150:0x002d, B:152:0x0031, B:155:0x003d, B:157:0x004d, B:163:0x0059, B:164:0x005d, B:166:0x00ab, B:167:0x00ae, B:169:0x00b8, B:154:0x0036, B:171:0x00bd, B:173:0x00c3, B:174:0x00c9, B:175:0x00cc, B:177:0x00d7, B:200:0x012f, B:206:0x013b, B:211:0x018c, B:212:0x01a3, B:213:0x01c6, B:215:0x01cc, B:227:0x0202, B:229:0x020a, B:230:0x020d, B:225:0x01fc, B:219:0x01e5, B:226:0x01ff, B:218:0x01e3, B:236:0x021c, B:237:0x0228, B:239:0x022c, B:240:0x022f, B:242:0x0239, B:244:0x023d, B:245:0x0241, B:247:0x024b, B:249:0x024f, B:250:0x0253, B:254:0x026d, B:210:0x015a, B:178:0x00e0, B:181:0x00eb, B:184:0x00f6, B:187:0x00ff, B:190:0x010a, B:193:0x0115, B:195:0x011f), top: B:270:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x022c A[Catch: RuntimeException -> 0x026c, all -> 0x0294, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x026c, blocks: (B:237:0x0228, B:239:0x022c), top: B:272:0x0228, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01c6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A00(C176798Ob c176798Ob, NetworkInfoCallback networkInfoCallback) {
        int i;
        C57032gx c57032gx;
        int i2;
        int i3;
        Integer numValueOf;
        C066307b c066307b;
        int i4;
        C56982gs c56982gs;
        Object obj;
        boolean z;
        Integer num;
        Integer num2;
        C0K4 c0k4;
        long jLongValue;
        synchronized (c176798Ob) {
            HashMap map = new HashMap();
            String str = c176798Ob.A05;
            if (!C24750yX.areEqual(str, XplatRemoteAsset.UNKNOWN)) {
                if (C24750yX.areEqual(str, "WIFI")) {
                    HashMap map2 = new HashMap();
                    try {
                        C185908oy c185908oy = c176798Ob.A02;
                        if (c185908oy != null) {
                            c185908oy.A04(map2);
                        }
                    } catch (RuntimeException e) {
                        C18960nH.A0Q("OrcaNetworkInfoProxyImpl", e, "Radio signals: error loading WifiDiagnosticsProvider");
                    }
                    Object obj2 = map2.get("wifi_standard");
                    Long l = obj2 instanceof Long ? (Long) obj2 : null;
                    map.put(1, Long.valueOf(l != null ? l.longValue() : 0L));
                    A01(map2.get("signal_dbm"), map, AbstractC185148nJ.A0S, 21);
                    A01(map2.get("frequency"), map, AbstractC185148nJ.A0Q, 22);
                    A01(map2.get("tx_link_speed_mbps"), map, AbstractC185148nJ.A0V, 25);
                    A01(map2.get("rx_link_speed_mbps"), map, AbstractC185148nJ.A0T, 24);
                    i2 = 0;
                    map.put(0, 0L);
                    Object obj3 = map2.get("signal_dbm");
                    Integer num3 = obj3 instanceof Integer ? (Integer) obj3 : null;
                    boolean zAreEqual = C24750yX.areEqual(num3, c176798Ob.A04);
                    z = !zAreEqual;
                    if (!zAreEqual) {
                        c176798Ob.A04 = num3;
                    }
                    i = 1;
                } else {
                    C57032gx c57032gx2 = c176798Ob.A01;
                    i = 8;
                    if (c57032gx2 != null) {
                        String str2 = c57032gx2.A0F;
                        switch (str2.hashCode()) {
                            case 3524:
                                if (str2.equals("nr")) {
                                    i = 14;
                                    break;
                                }
                                break;
                            case 102657:
                                if (str2.equals("gsm")) {
                                    i = 10;
                                    break;
                                }
                                break;
                            case 107485:
                                if (!str2.equals("lte")) {
                                    break;
                                } else {
                                    i = 12;
                                    break;
                                }
                            case 3048885:
                                if (str2.equals("cdma")) {
                                    i = 9;
                                    break;
                                }
                                break;
                            case 112947884:
                                if (str2.equals("wcdma")) {
                                    i = 11;
                                    break;
                                }
                                break;
                        }
                        c57032gx = c176798Ob.A01;
                        long j = 0;
                        int iIntValue = 0;
                        i2 = 0;
                        if (c57032gx != null) {
                            map.put(0, 0L);
                        } else {
                            switch (i) {
                                case 9:
                                case 11:
                                    i3 = 3;
                                    break;
                                case 10:
                                    i3 = 2;
                                    break;
                                case 12:
                                    i3 = 4;
                                    break;
                                case 13:
                                case 14:
                                    i3 = 5;
                                    break;
                                default:
                                    i3 = 0;
                                    break;
                            }
                            map.put(1, Long.valueOf(i3));
                            A01(Integer.valueOf(c57032gx.A04), map, AbstractC185148nJ.A04, 8);
                            try {
                                if (i3 != 4) {
                                    if (i3 == 5) {
                                        A01(Integer.valueOf(c57032gx.A0A), map, AbstractC185148nJ.A0G, 19);
                                        numValueOf = Integer.valueOf(c57032gx.A0B);
                                        c066307b = AbstractC185148nJ.A0H;
                                        i4 = 20;
                                    }
                                    map.put(0, Long.valueOf(j));
                                    HashMap map3 = new HashMap();
                                    c56982gs = c176798Ob.A00;
                                    if (c56982gs != null) {
                                        c56982gs.A0U(map3);
                                    }
                                    Object obj4 = map3.get("upstream_bandwidth_kbps");
                                    int iIntValue2 = ((obj4 instanceof Integer) || (num2 = (Integer) obj4) == null) ? 0 : num2.intValue();
                                    obj = map3.get("downstream_bandwidth_kbps");
                                    if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                                        iIntValue = num.intValue();
                                    }
                                    A01(Integer.valueOf(iIntValue2), map, AbstractC185148nJ.A0K, 6);
                                    A01(Integer.valueOf(iIntValue), map, AbstractC185148nJ.A05, 7);
                                    z = true;
                                } else {
                                    A01(Integer.valueOf(c57032gx.A06), map, AbstractC185148nJ.A0C, 11);
                                    A01(Integer.valueOf(c57032gx.A07), map, AbstractC185148nJ.A0D, 12);
                                    A01(Integer.valueOf(c57032gx.A09), map, AbstractC185148nJ.A0F, 14);
                                    numValueOf = Integer.valueOf(c57032gx.A08);
                                    c066307b = AbstractC185148nJ.A0E;
                                    i4 = 13;
                                }
                                c56982gs = c176798Ob.A00;
                                if (c56982gs != null) {
                                }
                                Object obj42 = map3.get("upstream_bandwidth_kbps");
                                if (obj42 instanceof Integer) {
                                    obj = map3.get("downstream_bandwidth_kbps");
                                    if (obj instanceof Integer) {
                                        iIntValue = num.intValue();
                                    }
                                    A01(Integer.valueOf(iIntValue2), map, AbstractC185148nJ.A0K, 6);
                                    A01(Integer.valueOf(iIntValue), map, AbstractC185148nJ.A05, 7);
                                    z = true;
                                }
                            } catch (RuntimeException e2) {
                                C18960nH.A0Q("OrcaNetworkInfoProxyImpl", e2, "Radio signals: error loading cellDiagnosticsProvider");
                            }
                            A01(numValueOf, map, c066307b, i4);
                            int i5 = 0;
                            Iterator it = AbstractC16250gj.A1H(11, 12, 14).iterator();
                            int i6 = 0;
                            while (it.hasNext()) {
                                int iIntValue3 = ((Number) it.next()).intValue();
                                Long l2 = (Long) map.get(Integer.valueOf(iIntValue3));
                                if (iIntValue3 == 11) {
                                    c0k4 = c176798Ob.A0C;
                                } else if (iIntValue3 == 12) {
                                    c0k4 = c176798Ob.A0D;
                                } else if (iIntValue3 != 14) {
                                    jLongValue = Long.MAX_VALUE;
                                    if (l2 != null) {
                                        if (l2.longValue() < jLongValue) {
                                            i5++;
                                        } else {
                                            i6++;
                                        }
                                    }
                                } else {
                                    c0k4 = c176798Ob.A0E;
                                }
                                jLongValue = ((Number) c0k4.getValue()).longValue();
                                if (l2 != null) {
                                }
                            }
                            j = i5 > i6 ? 1L : i6 > i5 ? 3L : 0L;
                            map.put(0, Long.valueOf(j));
                            HashMap map32 = new HashMap();
                        }
                        z = false;
                    } else {
                        String str3 = c176798Ob.A05;
                        if (!C24750yX.areEqual(str3, "MOBILE.LTE")) {
                            if (C24750yX.areEqual(str3, "MOBILE.NRNSA")) {
                                i = 13;
                            }
                        }
                        c57032gx = c176798Ob.A01;
                        long j2 = 0;
                        int iIntValue4 = 0;
                        i2 = 0;
                        if (c57032gx != null) {
                        }
                        z = false;
                    }
                }
            }
            i2 = 0;
            map.put(0, C18O.A0Z());
            z = false;
            i = 0;
            Long l3 = (Long) map.get(i2);
            if (c176798Ob.A06 != i || !C24750yX.areEqual(c176798Ob.A07, l3)) {
                c176798Ob.A06 = i;
                c176798Ob.A07 = l3;
            }
            if (z) {
                networkInfoCallback.onUpdateRadioSignals(i, map);
            }
        }
    }

    public static final void A01(Object obj, HashMap map, C066307b c066307b, int i) {
        Integer num;
        Integer numA00;
        if (!(obj instanceof Integer) || (num = (Integer) obj) == null || (numA00 = AbstractC185148nJ.A00(num, c066307b, 0)) == null) {
            return;
        }
        map.put(Integer.valueOf(i), Long.valueOf(numA00.intValue()));
    }

    @Override // p000X.C4EN
    public void Btt(C77453ij c77453ij) {
    }

    @Override // p000X.C4EN
    public synchronized void Btv(C57032gx c57032gx) {
        this.A01 = c57032gx;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        NetworkInfoCallback networkInfoCallback = this.A03;
        if (networkInfoCallback != null) {
            A00(this, networkInfoCallback);
        }
    }

    @Override // p000X.InterfaceC75583dI
    public synchronized void Bxg(String str) {
        C24750yX.A0G(str, 0);
        this.A05 = str;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        NetworkInfoCallback networkInfoCallback = this.A03;
        if (networkInfoCallback != null) {
            A00(this, networkInfoCallback);
        }
    }

    @Override // com.facebook.rsys.networkinfo.gen.NetworkInfoProxy
    public synchronized void start(NetworkInfoCallback networkInfoCallback) {
        C24750yX.A0G(networkInfoCallback, 0);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318896290085587L)) {
            stop();
            this.A03 = networkInfoCallback;
            this.A00 = ((C56912gl) this.A09.A00.get()).A00();
            this.A02 = ((C8ov) this.A0B.A00.get()).A00();
            C56982gs c56982gs = this.A00;
            this.A01 = c56982gs != null ? (C57032gx) c56982gs.A0M.get() : null;
            C0M4 c0m4 = this.A0A.A00;
            this.A05 = ((C59392mT) ((InterfaceC22265Ail) c0m4.get())).A02;
            this.A07 = 0L;
            A00(this, networkInfoCallback);
            C56982gs c56982gs2 = this.A00;
            if (c56982gs2 != null) {
                c56982gs2.A0T(this);
            }
            C59392mT c59392mT = (C59392mT) ((InterfaceC22265Ail) c0m4.get());
            c59392mT.A01.add(this);
            Bxg(c59392mT.A02);
            Timer timer = new Timer();
            timer.schedule(new TimerTask() { // from class: X.8nK
                public static final String __redex_internal_original_name = "OrcaNetworkInfoProxyImpl$start$lambda$1$$inlined$timerTask$1";

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    NetworkInfoCallback networkInfoCallback2;
                    C176798Ob c176798Ob = this;
                    synchronized (c176798Ob) {
                        if (AbstractC18140lj.A0d(c176798Ob.A05, "WIFI", false) && (networkInfoCallback2 = c176798Ob.A03) != null) {
                            C176798Ob.A00(c176798Ob, networkInfoCallback2);
                        }
                    }
                }
            }, 0L, ((Number) this.A0F.getValue()).longValue());
            this.A08 = timer;
        }
    }

    @Override // com.facebook.rsys.networkinfo.gen.NetworkInfoProxy
    public synchronized void stop() {
        if (this.A03 != null) {
            Timer timer = this.A08;
            if (timer != null) {
                timer.cancel();
            }
            this.A08 = null;
            this.A02 = null;
            C56982gs c56982gs = this.A00;
            if (c56982gs != null) {
                c56982gs.A0I.remove(this);
            }
            this.A00 = null;
            ((C59392mT) ((InterfaceC22265Ail) this.A0A.A00.get())).A01.remove(this);
            this.A03 = null;
        }
    }
}
