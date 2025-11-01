package p000X;

import android.content.Context;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.datax.Connection;
import com.meta.wearable.acdc.common.binderclient.BinderClient;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import com.meta.wearable.acdc.sdk.socketfactory.ble.BluetoothLowEnergySocketFactory;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.KPv */
/* loaded from: classes8.dex */
public final class C42895KPv implements InterfaceC44805L6k {
    public BTI A00;
    public final IFF A01;
    public final Connection A02;
    public final JPH A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final Map A07;
    public final AtomicReference A08;
    public final C0WC A09;
    public final C0WC A0A;
    public final C0WC A0B;
    public final C0WC A0C;
    public final Context A0D;
    public final PublicKey A0E;
    public final C53999QlK A0F;
    public final C41877Jqx A0G;
    public final InterfaceC44499Kxg A0H;
    public final C42893KPs A0I;
    public final J67 A0J;
    public final LinkConnectionJob A0K;
    public final LinkConnectionJob A0L;
    public final LinkConnectionJob A0M;
    public final JX7 A0N;
    public final JY5 A0O;
    public final RGw A0P;
    public final Object A0Q;
    public final Object A0R;
    public final String A0S;
    public final String A0T;
    public final List A0U;
    public final AtomicBoolean A0V;
    public final AtomicReference A0W;
    public final AtomicReference A0X;
    public final AtomicReference A0Y;
    public final C4D0 A0Z;
    public final C4D0 A0a;
    public final InterfaceC12030Wt A0b;
    public final InterfaceC12030Wt A0c;
    public final C0WC A0d;
    public final C0WC A0e;
    public final C0WC A0f;
    public final C0WC A0g;
    public final C0WC A0h;
    public final C0WC A0i;
    public final C0WC A0j;
    public final C0WC A0k;
    public final C0WF A0l;
    public final C0WF A0m;
    public final C48M A0n;
    public final C48M A0o;
    public final C48M A0p;

    public C42895KPv(Context context, IFF iff, PublicKey publicKey, C40526JHt c40526JHt, J70 j70, C41877Jqx c41877Jqx, InterfaceC44499Kxg interfaceC44499Kxg, C40530JHx c40530JHx, JX7 jx7, JY5 jy5, C41798Jnl c41798Jnl, JPH jph, String str, String str2, C4D0 c4d0, C4D0 c4d02, InterfaceC12030Wt interfaceC12030Wt, InterfaceC12030Wt interfaceC12030Wt2, C0WF c0wf, C0WF c0wf2) {
        AbstractC93764aE.A0k(2, j70, str, str2);
        C24750yX.A0G(publicKey, 5);
        C24750yX.A0G(c0wf, 7);
        C24750yX.A0G(c0wf2, 8);
        AbstractC165617oR.A1X(c40530JHx, 14, interfaceC44499Kxg);
        AbstractC36437HSs.A1V(c40526JHt, 16, jph);
        this.A0D = context;
        this.A0T = str;
        this.A0S = str2;
        this.A0E = publicKey;
        this.A01 = iff;
        this.A0l = c0wf;
        this.A0m = c0wf2;
        this.A0Z = c4d0;
        this.A0a = c4d02;
        this.A0H = interfaceC44499Kxg;
        this.A0N = jx7;
        this.A0O = jy5;
        this.A0G = c41877Jqx;
        this.A03 = jph;
        String strA0Z = AbstractC10760Rg.A0Z("MetaWearable-", str2);
        this.A06 = strA0Z;
        this.A0V = AbstractC36435HSq.A1K(false);
        this.A0Q = AnonymousClass001.A0S();
        this.A0R = AnonymousClass001.A0S();
        this.A04 = AnonymousClass001.A0S();
        Object objA0S = AnonymousClass001.A0S();
        this.A05 = objA0S;
        EnumC39827IvY enumC39827IvY = EnumC39827IvY.A03;
        BTI bti = new BTI(new BT8(C0RG.A00, "The initial link state upon MetaWearable creation in ACDC.", SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), enumC39827IvY);
        this.A00 = bti;
        Integer num = C0RG.A01;
        C07370Ao c07370AoA00 = C0Am.A00(num, 1, 1);
        c07370AoA00.DG3(bti);
        BTI bti2 = this.A00;
        jy5.A00((BT8) bti2.A00, (EnumC39827IvY) bti2.A01);
        this.A0b = c07370AoA00;
        this.A0U = AnonymousClass001.A0t();
        this.A07 = C18N.A10();
        C53999QlK c53999QlK = new C53999QlK(Q98.A00(), AbstractC10760Rg.A0Z(strA0Z, ": Pipeline"), 0, 14);
        this.A0F = c53999QlK;
        AtomicReference atomicReference = new AtomicReference(enumC39827IvY);
        this.A08 = atomicReference;
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A0e = c0vwA00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(null);
        this.A0f = c0vwA002;
        C0VW c0vwA003 = AbstractC07270Ab.A00(null);
        this.A0k = c0vwA003;
        C0VW c0vwA10 = AbstractC22352AkD.A10(false);
        this.A0d = c0vwA10;
        C0VW c0vwA102 = AbstractC22352AkD.A10(false);
        this.A09 = c0vwA102;
        C0VW c0vwA103 = AbstractC22352AkD.A10(false);
        this.A0A = c0vwA103;
        C42911uX c42911uX = new C42911uX();
        this.A0n = c42911uX;
        C42911uX c42911uX2 = new C42911uX();
        this.A0o = c42911uX2;
        C42911uX c42911uX3 = new C42911uX();
        this.A0p = c42911uX3;
        C07370Ao c07370AoA002 = C0Am.A00(num, 1, 2);
        c07370AoA002.DG3(EnumC39787Iuu.A04);
        this.A0c = c07370AoA002;
        C0VW c0vwA004 = AbstractC07270Ab.A00(null);
        this.A0j = c0vwA004;
        EnumC39827IvY enumC39827IvY2 = EnumC39827IvY.A04;
        RGw rGw = new RGw(EnumC39776Iuj.A04, c40526JHt, enumC39827IvY2, num, strA0Z, c0vwA004);
        this.A0P = rGw;
        C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(this, 32);
        J67 j67 = new J67();
        j67.A00 = context;
        j67.A06 = c4d0;
        j67.A04 = str2;
        j67.A05 = c43344KdoA1M;
        j67.A03 = AnonymousClass001.A0S();
        j67.A01 = new C42121Jvo(j67);
        j67.A02 = new BinderClient(context, "MwaLinkLeaseClient", AbstractC16250gj.A1H("com.facebook.stella", "com.facebook.stella_debug", "com.facebook.connest_debug"), new C43768Kkq(j67, 34));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0J = j67;
        C17700kr c17700kr = C17700kr.A00;
        C0VW c0vwA005 = AbstractC07270Ab.A00(c17700kr);
        this.A0i = c0vwA005;
        C0VW c0vwA006 = AbstractC07270Ab.A00(c17700kr);
        this.A0C = c0vwA006;
        C0VW c0vwA007 = AbstractC07270Ab.A00(c17700kr);
        this.A0h = c0vwA007;
        C0VW c0vwA008 = AbstractC07270Ab.A00(c17700kr);
        this.A0B = c0vwA008;
        C0VW c0vwA009 = AbstractC07270Ab.A00(null);
        this.A0g = c0vwA009;
        AtomicReference atomicReference2 = new AtomicReference();
        this.A0W = atomicReference2;
        AtomicReference atomicReference3 = new AtomicReference();
        this.A0X = atomicReference3;
        AtomicReference atomicReference4 = new AtomicReference();
        this.A0Y = atomicReference4;
        IFF iff2 = this.A01;
        EnumC39827IvY enumC39827IvY3 = EnumC39827IvY.A05;
        C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(this, 72);
        C24750yX.A0G(strA0Z, 1);
        BluetoothLowEnergySocketFactory bluetoothLowEnergySocketFactory = new BluetoothLowEnergySocketFactory();
        bluetoothLowEnergySocketFactory.A03 = strA0Z;
        bluetoothLowEnergySocketFactory.A00 = context;
        bluetoothLowEnergySocketFactory.A04 = c4d02;
        bluetoothLowEnergySocketFactory.A01 = j70;
        bluetoothLowEnergySocketFactory.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0K = new LinkConnectionJob(iff2, c53999QlK, c41877Jqx, interfaceC44499Kxg, enumC39827IvY3, c40530JHx, jy5, bluetoothLowEnergySocketFactory, c41798Jnl, strA0Z, atomicReference, atomicReference2, c43345KdpA1L, null, new C29059DmR(this, null, 6), c4d0, c0vwA00, interfaceC12030Wt, c0vwA10, c42911uX, 0);
        IFF iff3 = this.A01;
        EnumC39827IvY enumC39827IvY4 = EnumC39827IvY.A06;
        C43345Kdp c43345KdpA1L2 = AbstractC36435HSq.A1L(this, 73);
        C42896KPx c42896KPx = new C42896KPx();
        c42896KPx.A02 = strA0Z;
        c42896KPx.A03 = c4d02;
        c42896KPx.A00 = j70;
        c42896KPx.A01 = str;
        c42896KPx.A04 = c0vwA009;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0L = new LinkConnectionJob(iff3, c53999QlK, c41877Jqx, interfaceC44499Kxg, enumC39827IvY4, c40530JHx, jy5, c42896KPx, c41798Jnl, strA0Z, atomicReference, atomicReference3, c43345KdpA1L2, C43976KoT.A00, new C29059DmR(this, null, 7), c4d0, c0vwA002, interfaceC12030Wt2, c0vwA102, c42911uX2, 1);
        this.A0M = new LinkConnectionJob(this.A01, c53999QlK, c41877Jqx, interfaceC44499Kxg, enumC39827IvY2, c40530JHx, jy5, rGw, c41798Jnl, strA0Z, atomicReference, atomicReference4, AbstractC36435HSq.A1L(this, 79), null, new C29059DmR(this, null, 8), c4d0, c0vwA003, c07370AoA002, c0vwA103, c42911uX3, 2);
        Q92 q92 = Connection.Companion;
        Connection connection = new Connection(new C43346Kdu(c53999QlK, 19));
        c53999QlK.A04 = AbstractC36435HSq.A1L(this, 74);
        c53999QlK.A02 = AbstractC36435HSq.A1L(this, 75);
        c53999QlK.A03 = AbstractC36435HSq.A1L(this, 76);
        this.A02 = connection;
        IFF iff4 = this.A01;
        C43345Kdp c43345KdpA1L3 = AbstractC36435HSq.A1L(this, 77);
        C43345Kdp c43345KdpA1L4 = AbstractC36435HSq.A1L(this, 78);
        C42893KPs c42893KPs = new C42893KPs();
        c42893KPs.A00 = iff4;
        c42893KPs.A0U = c0wf;
        c42893KPs.A0V = c0wf2;
        c42893KPs.A0J = c0vwA00;
        c42893KPs.A0E = interfaceC12030Wt;
        c42893KPs.A0T = c0vwA10;
        c42893KPs.A0W = c42911uX;
        c42893KPs.A0K = c0vwA002;
        c42893KPs.A0F = interfaceC12030Wt2;
        c42893KPs.A0H = c0vwA102;
        c42893KPs.A0X = c42911uX2;
        c42893KPs.A0S = c0vwA003;
        c42893KPs.A0G = c07370AoA002;
        c42893KPs.A0I = c0vwA103;
        c42893KPs.A0Y = c42911uX3;
        c42893KPs.A0A = atomicReference;
        c42893KPs.A01 = c53999QlK;
        c42893KPs.A03 = connection;
        c42893KPs.A0B = c43345KdpA1L3;
        c42893KPs.A06 = jy5;
        c42893KPs.A04 = c41877Jqx;
        c42893KPs.A07 = objA0S;
        c42893KPs.A05 = j67;
        c42893KPs.A0R = c0vwA004;
        c42893KPs.A0O = c0vwA006;
        c42893KPs.A0P = c0vwA005;
        c42893KPs.A0L = c0vwA009;
        c42893KPs.A0M = c0vwA008;
        c42893KPs.A0N = c0vwA007;
        c42893KPs.A0C = c43345KdpA1L4;
        c42893KPs.A08 = AbstractC10760Rg.A0Z(strA0Z, ": LinkSwitchJob");
        c42893KPs.A09 = AbstractC36435HSq.A1K(false);
        c42893KPs.A0Q = AbstractC22352AkD.A10(false);
        c42893KPs.A0D = AbstractC42681u7.A02(null, null, new C43328KdV(c42893KPs, null, 18), c4d0, 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0I = c42893KPs;
    }

    public static final /* synthetic */ BTI A00(BTI bti, C42895KPv c42895KPv) {
        BT8 bt8 = (BT8) bti.A00;
        int i = bt8.A00;
        if (i == 1014) {
            i = 1008;
        } else if (i == 1015) {
            i = 1009;
        } else if (i != 1042) {
            switch (i) {
                case 1010:
                    i = 1006;
                    break;
                case 1011:
                    i = 1007;
                    break;
                case 1012:
                    i = 1017;
                    break;
            }
        } else {
            i = 1043;
        }
        String str = bt8.A02;
        Integer num = (Integer) bt8.A01;
        C18P.A1I(str, num);
        A0N(bti, c42895KPv, num, str, i);
        return c42895KPv.A00;
    }

    public static final /* synthetic */ BTI A01(BTI bti, C42895KPv c42895KPv) {
        BT8 bt8 = (BT8) bti.A00;
        int i = bt8.A00;
        if (i == 1014) {
            i = 1004;
        } else if (i == 1015) {
            i = 1019;
        } else if (i != 1042) {
            switch (i) {
                case 1010:
                    i = 1001;
                    break;
                case 1011:
                    i = 1002;
                    break;
                case 1012:
                    i = 1020;
                    break;
            }
        } else {
            i = 1044;
        }
        String str = bt8.A02;
        Integer num = (Integer) bt8.A01;
        C18P.A1I(str, num);
        A0N(bti, c42895KPv, num, str, i);
        return c42895KPv.A00;
    }

    public final void A0K(BTI bti) {
        synchronized (this.A0Q) {
            if (((EnumC39827IvY) this.A00.A01) == EnumC39827IvY.A07) {
                C39705ItX c39705ItX = C39705ItX.A00;
                String str = this.A06;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Ignoring link state change to ");
                sbA0k.append(bti);
                AbstractC42362K4q.A06(c39705ItX, " since device has been removed", str, sbA0k);
            } else {
                List listA1H = AbstractC16250gj.A1H(EnumC39827IvY.A05, EnumC39827IvY.A06, EnumC39827IvY.A04);
                AtomicReference atomicReference = this.A08;
                if (listA1H.contains(atomicReference.get()) && AbstractC16250gj.A1H(EnumC39827IvY.A02, EnumC39827IvY.A03).contains((EnumC39827IvY) bti.A01)) {
                    C39705ItX c39705ItX2 = C39705ItX.A00;
                    String str2 = this.A06;
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Ignoring link state change since device is already connected to ");
                    sbA0k2.append(atomicReference.get());
                    AbstractC42362K4q.A03(c39705ItX2, bti, ": ", str2, sbA0k2);
                } else {
                    EnumC39827IvY enumC39827IvY = (EnumC39827IvY) this.A00.A01;
                    EnumC39827IvY enumC39827IvY2 = (EnumC39827IvY) bti.A01;
                    if (enumC39827IvY != enumC39827IvY2) {
                        this.A00 = bti;
                        boolean zDG3 = this.A0b.DG3(bti);
                        this.A0O.A00((BT8) bti.A00, enumC39827IvY2);
                        if (zDG3) {
                            C39705ItX c39705ItX3 = C39705ItX.A00;
                            String str3 = this.A06;
                            StringBuilder sbA0k3 = AnonymousClass001.A0k();
                            sbA0k3.append("Successfully set latest link state to: ");
                            c39705ItX3.mo0d(str3, AnonymousClass001.A0b(this.A00, sbA0k3));
                        } else {
                            C39705ItX c39705ItX4 = C39705ItX.A00;
                            String str4 = this.A06;
                            StringBuilder sbA0k4 = AnonymousClass001.A0k();
                            sbA0k4.append("Failed to set latest link state to: ");
                            c39705ItX4.mo0d(str4, AnonymousClass001.A0b(this.A00, sbA0k4));
                        }
                    }
                }
            }
        }
    }

    public static final /* synthetic */ void A0L(BTI bti, C42895KPv c42895KPv) {
        BT8 bt8 = (BT8) bti.A00;
        int i = bt8.A00;
        String str = bt8.A02;
        Integer num = (Integer) bt8.A01;
        C18P.A1I(str, num);
        A0N(bti, c42895KPv, num, str, i);
    }

    public static void A0N(BTI bti, C42895KPv c42895KPv, Integer num, String str, int i) {
        BT8 bt8 = new BT8(num, str, i);
        EnumC39827IvY enumC39827IvY = (EnumC39827IvY) bti.A01;
        C24750yX.A0G(enumC39827IvY, 0);
        c42895KPv.A0K(new BTI(bt8, enumC39827IvY));
    }

    public final void A0O(BT8 bt8) {
        C48M c48m;
        C39705ItX c39705ItX = C39705ItX.A00;
        String str = this.A06;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("handleConnectionFailure: Connection failure for reason ");
        sbA0k.append(bt8);
        AbstractC42362K4q.A04(c39705ItX, ", closing...", str, sbA0k);
        C53999QlK c53999QlK = this.A0F;
        c53999QlK.A03();
        c53999QlK.A04();
        this.A02.reset();
        C42893KPs c42893KPs = this.A0I;
        C54049Qn5 c54049Qn5 = c42893KPs.A02;
        if (c54049Qn5 != null) {
            c54049Qn5.A07();
        }
        c42893KPs.A02 = null;
        AtomicReference atomicReference = this.A08;
        EnumC39827IvY enumC39827IvY = EnumC39827IvY.A03;
        EnumC39827IvY enumC39827IvY2 = (EnumC39827IvY) atomicReference.getAndSet(enumC39827IvY);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("handleConnectionFailure: Setting mainLink from ");
        sbA0k2.append(enumC39827IvY2);
        AbstractC42362K4q.A02(c39705ItX, enumC39827IvY, " to ", str, sbA0k2);
        A0K(new BTI(bt8, enumC39827IvY));
        if (enumC39827IvY2 != null) {
            int iOrdinal = enumC39827IvY2.ordinal();
            if (iOrdinal == 3) {
                AbstractC22352AkD.A1V(this.A0W.get(), bt8);
                C0WC c0wc = this.A0e;
                AbstractC36441HSw.A0o(c0wc);
                c0wc.D60(null);
                c48m = this.A0n;
            } else if (iOrdinal == 4) {
                AbstractC22352AkD.A1V(this.A0X.get(), bt8);
                C0WC c0wc2 = this.A0f;
                AbstractC36441HSw.A0o(c0wc2);
                c0wc2.D60(null);
                c48m = this.A0o;
            } else {
                if (iOrdinal != 5) {
                    return;
                }
                AbstractC22352AkD.A1V(this.A0Y.get(), bt8);
                C0WC c0wc3 = this.A0k;
                AbstractC36441HSw.A0o(c0wc3);
                c0wc3.D60(null);
                c48m = this.A0p;
            }
            AbstractC40531JHy.A00(c48m);
        }
    }

    public static final /* synthetic */ void A0Q(QJ6 qj6, C42895KPv c42895KPv) {
        Connection connection = c42895KPv.A02;
        ByteBuffer byteBuffer = qj6.A00;
        if (byteBuffer == null) {
            C24750yX.A0O("received");
            throw C0RU.createAndThrow();
        }
        connection.onReceivedWithInterrupt(byteBuffer);
    }

    public static final /* synthetic */ void A0R(C42895KPv c42895KPv) {
        Object obj = c42895KPv.A04;
        Object obj2 = c42895KPv.A05;
        synchronized (obj) {
            synchronized (obj2) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator itA0u = C18O.A0u(c42895KPv.A07);
                while (itA0u.hasNext()) {
                    C42890KPp c42890KPp = (C42890KPp) itA0u.next();
                    ArrayList arrayList = arrayListA0t;
                    if (c42890KPp.A01 != 1) {
                        arrayList = arrayListA0t2;
                    }
                    arrayList.add(C42891KPq.A00(c42890KPp.A02, new HZH(c42890KPp, 15), c42890KPp.A00));
                }
                JPH jph = c42895KPv.A03;
                Integer numA00 = JPH.A00(jph, "com.facebook.stella");
                Integer numA002 = JPH.A00(jph, "com.facebook.stella_debug");
                boolean z = true;
                if ((numA00 == null || numA00.intValue() < 195) && (numA002 == null || numA002.intValue() < 195)) {
                    z = false;
                }
                if (z) {
                    AbstractC22355AkG.A1W(c42895KPv.A09, false);
                    c42895KPv.A0B.D60(arrayListA0t);
                }
                AbstractC22355AkG.A1W(c42895KPv.A0A, false);
                c42895KPv.A0C.D60(arrayListA0t2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void A0S(C42895KPv c42895KPv, IOException iOException) {
        int iOrdinal;
        String strA1C;
        Integer num;
        int i;
        EnumC39827IvY enumC39827IvY = (EnumC39827IvY) c42895KPv.A08.get();
        if (iOException instanceof C52146Pcx) {
            EnumC39776Iuj enumC39776Iuj = ((C52146Pcx) iOException).type;
            if ((enumC39827IvY != EnumC39827IvY.A05 || enumC39776Iuj != EnumC39776Iuj.A02) && ((enumC39827IvY != EnumC39827IvY.A06 || enumC39776Iuj != EnumC39776Iuj.A03) && (enumC39827IvY != EnumC39827IvY.A04 || enumC39776Iuj != EnumC39776Iuj.A04))) {
                if (enumC39776Iuj != null) {
                    C39705ItX c39705ItX = C39705ItX.A00;
                    String str = c42895KPv.A06;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("handleConnectionFailure: Current link state ");
                    sbA0k.append(enumC39827IvY);
                    sbA0k.append(" and the link state in the exception ");
                    sbA0k.append(enumC39776Iuj);
                    c39705ItX.mo4w(str, AnonymousClass001.A0e(" do not match, so ignoring.", sbA0k));
                    return;
                }
                if (enumC39827IvY != null) {
                    iOrdinal = -1;
                }
            }
            iOrdinal = enumC39827IvY.ordinal();
        } else if (enumC39827IvY != null) {
            iOrdinal = enumC39827IvY.ordinal();
        }
        if (iOrdinal == 3) {
            strA1C = AbstractC10760Rg.A1C("The socket was closed due to an IOException. This is normal, it means the bluetooth connection was severed. ", iOException);
            num = C0RG.A0C;
            i = 1008;
        } else if (iOrdinal == 4) {
            strA1C = AbstractC10760Rg.A1C("The socket was closed due to an IOException. This is normal, it means the bluetooth connection was severed. ", iOException);
            num = C0RG.A0C;
            i = 1004;
        } else {
            if (iOrdinal != 5) {
                C39705ItX c39705ItX2 = C39705ItX.A00;
                String str2 = c42895KPv.A06;
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("handleConnectionFailure: Main connection failed, but the main link is ");
                sbA0k2.append(enumC39827IvY);
                AbstractC42362K4q.A07(c39705ItX2, ", which doesn't make any sense...", str2, sbA0k2, iOException);
                return;
            }
            strA1C = AbstractC10760Rg.A1C("The socket was closed due to an IOException. This is normal, it means the network connection was severed. ", iOException);
            num = C0RG.A0C;
            i = 1024;
        }
        c42895KPv.A0O(new BT8(num, strA1C, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // p000X.InterfaceC44566Kym
    public InterfaceC44399Kw2 AKo(Function1 function1, int i) {
        C194999Ho c194999HoA00;
        C0WC c0wc;
        Boolean bool;
        C0WC c0wc2;
        ?? r6;
        InterfaceC44399Kw2 c42891KPq;
        synchronized (this.A04) {
            if (this.A0V.get()) {
                C39705ItX.A00.mo4w(this.A06, "Cannot create link lease, device is disposed");
                c42891KPq = new C42891KPq(C43733KkH.A00);
            } else {
                UUID uuidRandomUUID = UUID.randomUUID();
                C24750yX.A0F(uuidRandomUUID);
                C43381KeT c43381KeT = new C43381KeT(this, i, uuidRandomUUID, 5768271, 2);
                C24750yX.A0G(uuidRandomUUID, 1);
                C42890KPp c42890KPp = new C42890KPp();
                c42890KPp.A04 = new C42891KPq(c43381KeT);
                c42890KPp.A02 = uuidRandomUUID;
                c42890KPp.A01 = i;
                c42890KPp.A00 = 5768271;
                c42890KPp.A03 = function1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C41877Jqx c41877Jqx = this.A0G;
                long jCurrentTimeMillis = System.currentTimeMillis();
                IFF iff = this.A01;
                UUID uuid = (UUID) iff.A02;
                int i2 = iff.A00;
                C18O.A1L(uuidRandomUUID, 1, uuid);
                C41877Jqx.A02(EnumC40071Izl.LINK_LEASE_CREATE, c41877Jqx, uuid, uuidRandomUUID, i2, i, jCurrentTimeMillis);
                this.A07.put(uuidRandomUUID, c42890KPp);
                JX7 jx7 = this.A0N;
                EnumC39757IuQ enumC39757IuQ = EnumC39757IuQ.A02;
                jx7.A00(enumC39757IuQ, uuidRandomUUID, i, 5768271);
                if (i != 1) {
                    C39705ItX.A00.mo0d(this.A06, "Creating HIGH link lease");
                    C0WC c0wc3 = this.A0C;
                    ArrayList arrayListA0z = AbstractC36438HSt.A0z(c0wc3);
                    c194999HoA00 = C42891KPq.A00(uuidRandomUUID, new HZE(14, function1, c42890KPp), 5768271);
                    r6 = arrayListA0z;
                    c0wc2 = c0wc3;
                } else {
                    C39705ItX c39705ItX = C39705ItX.A00;
                    String str = this.A06;
                    c39705ItX.mo0d(str, "Creating MEDIUM link lease");
                    JPH jph = this.A03;
                    Integer numA00 = JPH.A00(jph, "com.facebook.stella");
                    Integer numA002 = JPH.A00(jph, "com.facebook.stella_debug");
                    if ((numA00 == null || numA00.intValue() < 195) && (numA002 == null || numA002.intValue() < 195)) {
                        c39705ItX.mo0d(str, "Installed Meta View app does not support BTC coordination. Falling back to connecting to BTC directly.");
                        C0WC c0wc4 = this.A09;
                        if (!AbstractC22359AkK.A1a(c0wc4)) {
                            c39705ItX.mo3i(str, "First BTC link lease created, connecting to BTC");
                            bool = true;
                            c0wc = c0wc4;
                            c0wc.D60(bool);
                        }
                        function1.invoke(enumC39757IuQ);
                        c42891KPq = c42890KPp;
                    }
                    c39705ItX.mo0d(str, "Installed Meta View app supports BTC coordination. Using companion app to coordinate BTC connectivity.");
                    C0WC c0wc5 = this.A0B;
                    ArrayList arrayListA0z2 = AbstractC36438HSt.A0z(c0wc5);
                    c194999HoA00 = C42891KPq.A00(uuidRandomUUID, new HZE(13, function1, c42890KPp), 5768271);
                    r6 = arrayListA0z2;
                    c0wc2 = c0wc5;
                }
                r6.add(c194999HoA00);
                bool = r6;
                c0wc = c0wc2;
                c0wc.D60(bool);
                function1.invoke(enumC39757IuQ);
                c42891KPq = c42890KPp;
            }
        }
        return c42891KPq;
    }

    @Override // p000X.InterfaceC44805L6k
    public void AP6(BT8 bt8) {
        Object obj = this.A04;
        Object obj2 = this.A05;
        synchronized (obj) {
            synchronized (obj2) {
                if (this.A0V.compareAndSet(false, true)) {
                    A0K(new BTI(bt8, EnumC39827IvY.A07));
                    this.A0I.AP5();
                    this.A0K.AP5();
                    this.A0L.AP5();
                    this.A0M.AP5();
                    AbstractC40531JHy.A00(this.A0n);
                    AbstractC40531JHy.A00(this.A0o);
                    AbstractC40531JHy.A00(this.A0p);
                    Iterator it = AbstractC12100Xa.A0m(this.A07.values()).iterator();
                    while (it.hasNext()) {
                        ((C42890KPp) it.next()).AP5();
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC44566Kym
    public Connection Afy() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44805L6k
    public PublicKey Ajr() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC44566Kym
    public IFF B02() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44566Kym
    public C42891KPq BkY(Function2 function2) {
        C42701u9 c42701u9A02;
        Function0 hze;
        if (this.A0V.get()) {
            C39705ItX.A00.mo4w(this.A06, "Cannot monitor state, device is disposed");
            hze = C43738KkM.A00;
        } else {
            synchronized (this.A0R) {
                c42701u9A02 = AbstractC42681u7.A02(null, null, C43336Kdd.A00(this, function2, null, 30), this.A0Z, 3);
                this.A0U.add(c42701u9A02);
            }
            hze = new HZE(15, this, c42701u9A02);
        }
        return new C42891KPq(hze);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaWearable(bleAddress=");
        sbA0k.append(this.A0S);
        sbA0k.append(", btcAddressAvailable=");
        sbA0k.append(C18O.A1T(this.A0T.length()));
        sbA0k.append(", metadata=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
