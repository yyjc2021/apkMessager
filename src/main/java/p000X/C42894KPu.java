package p000X;

import android.content.Context;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.datax.Connection;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import java.io.IOException;
import java.nio.ByteBuffer;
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

/* renamed from: X.KPu */
/* loaded from: classes8.dex */
public final class C42894KPu implements InterfaceC44805L6k {
    public BTI A00;
    public final IFF A01;
    public final Connection A02;
    public final String A03;
    public final AtomicReference A04;
    public final Context A05;
    public final PublicKey A06;
    public final C53999QlK A07;
    public final C41877Jqx A08;
    public final InterfaceC44499Kxg A09;
    public final LinkConnectionJob A0A;
    public final LinkConnectionJob A0B;
    public final LinkConnectionJob A0C;
    public final JX7 A0D;
    public final JY5 A0E;
    public final C42892KPr A0F;
    public final Object A0G;
    public final Object A0H;
    public final Object A0I;
    public final String A0J;
    public final List A0K;
    public final Map A0L;
    public final AtomicBoolean A0M;
    public final AtomicReference A0N;
    public final AtomicReference A0O;
    public final AtomicReference A0P;
    public final C4D0 A0Q;
    public final InterfaceC12030Wt A0R;
    public final InterfaceC12030Wt A0S;
    public final C0WC A0T;
    public final C0WC A0U;
    public final C0WC A0V;
    public final C0WC A0W;
    public final C0WC A0X;
    public final C0WC A0Y;
    public final C0WC A0Z;
    public final C48M A0a;
    public final C48M A0b;
    public final C48M A0c;

    public C42894KPu(Context context, IFF iff, PublicKey publicKey, C40526JHt c40526JHt, C41877Jqx c41877Jqx, InterfaceC44499Kxg interfaceC44499Kxg, C40530JHx c40530JHx, JX7 jx7, JY5 jy5, C41798Jnl c41798Jnl, String str, C4D0 c4d0, InterfaceC12030Wt interfaceC12030Wt, InterfaceC12030Wt interfaceC12030Wt2, C0WC c0wc) {
        C18O.A1L(str, 2, publicKey);
        C24750yX.A0G(c40530JHx, 9);
        C24750yX.A0G(interfaceC44499Kxg, 10);
        C24750yX.A0G(c40526JHt, 11);
        C24750yX.A0G(c0wc, 15);
        this.A05 = context;
        this.A0J = str;
        this.A06 = publicKey;
        this.A01 = iff;
        this.A0Q = c4d0;
        this.A09 = interfaceC44499Kxg;
        this.A0D = jx7;
        this.A0E = jy5;
        this.A08 = c41877Jqx;
        this.A0W = c0wc;
        String strA0Z = AbstractC10760Rg.A0Z("WiredMetaWearable-", str);
        this.A03 = strA0Z;
        this.A0M = AbstractC36435HSq.A1K(false);
        this.A0H = AnonymousClass001.A0S();
        this.A0I = AnonymousClass001.A0S();
        this.A0G = AnonymousClass001.A0S();
        EnumC39827IvY enumC39827IvY = EnumC39827IvY.A03;
        BTI bti = new BTI(new BT8(C0RG.A00, "The initial link state upon MetaWearable creation in ACDC.", SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), enumC39827IvY);
        this.A00 = bti;
        Integer num = C0RG.A01;
        C07370Ao c07370AoA00 = C0Am.A00(num, 1, 1);
        c07370AoA00.DG3(bti);
        BTI bti2 = this.A00;
        jy5.A00((BT8) bti2.A00, (EnumC39827IvY) bti2.A01);
        this.A0S = c07370AoA00;
        this.A0K = AnonymousClass001.A0t();
        this.A0L = C18N.A10();
        C53999QlK c53999QlK = new C53999QlK(Q98.A00(), AbstractC10760Rg.A0Z(strA0Z, ": Pipeline"), 0, 14);
        this.A07 = c53999QlK;
        AtomicReference atomicReference = new AtomicReference(enumC39827IvY);
        this.A04 = atomicReference;
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A0Y = c0vwA00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(null);
        this.A0Z = c0vwA002;
        C0VW c0vwA003 = AbstractC07270Ab.A00(null);
        this.A0X = c0vwA003;
        C0VW c0vwA10 = AbstractC22352AkD.A10(false);
        this.A0U = c0vwA10;
        C0VW c0vwA102 = AbstractC22352AkD.A10(false);
        this.A0V = c0vwA102;
        C0VW c0vwA103 = AbstractC22352AkD.A10(false);
        this.A0T = c0vwA103;
        C42911uX c42911uX = new C42911uX();
        this.A0b = c42911uX;
        C42911uX c42911uX2 = new C42911uX();
        this.A0c = c42911uX2;
        C42911uX c42911uX3 = new C42911uX();
        this.A0a = c42911uX3;
        C07370Ao c07370AoA002 = C0Am.A00(num, 1, 2);
        c07370AoA002.DG3(EnumC39787Iuu.A04);
        this.A0R = c07370AoA002;
        AtomicReference atomicReference2 = new AtomicReference();
        this.A0O = atomicReference2;
        AtomicReference atomicReference3 = new AtomicReference();
        this.A0P = atomicReference3;
        AtomicReference atomicReference4 = new AtomicReference();
        this.A0N = atomicReference4;
        IFF iff2 = this.A01;
        EnumC39827IvY enumC39827IvY2 = EnumC39827IvY.A05;
        this.A0B = new LinkConnectionJob(iff2, c53999QlK, c41877Jqx, interfaceC44499Kxg, enumC39827IvY2, c40530JHx, jy5, new RGw(EnumC39776Iuj.A02, c40526JHt, enumC39827IvY2, null, strA0Z, c0wc), c41798Jnl, strA0Z, atomicReference, atomicReference2, AbstractC36435HSq.A1L(this, 88), null, new C29059DmR(this, null, 10), c4d0, c0vwA00, interfaceC12030Wt, c0vwA10, c42911uX, 0);
        IFF iff3 = this.A01;
        EnumC39827IvY enumC39827IvY3 = EnumC39827IvY.A06;
        this.A0C = new LinkConnectionJob(iff3, c53999QlK, c41877Jqx, interfaceC44499Kxg, enumC39827IvY3, c40530JHx, jy5, new RGw(EnumC39776Iuj.A03, c40526JHt, enumC39827IvY3, null, strA0Z, c0wc), c41798Jnl, strA0Z, atomicReference, atomicReference3, AbstractC36435HSq.A1L(this, 89), null, new C29059DmR(this, null, 11), c4d0, c0vwA002, interfaceC12030Wt2, c0vwA102, c42911uX2, 1);
        this.A0A = new LinkConnectionJob(this.A01, c53999QlK, c41877Jqx, interfaceC44499Kxg, EnumC39827IvY.A04, c40530JHx, jy5, new RGw(EnumC39776Iuj.A04, c40526JHt, enumC39827IvY3, null, strA0Z, c0wc), c41798Jnl, strA0Z, atomicReference, atomicReference4, AbstractC36435HSq.A1L(this, 85), null, new C29059DmR(this, null, 9), c4d0, c0vwA003, c07370AoA002, c0vwA103, c42911uX3, 2);
        Q92 q92 = Connection.Companion;
        Connection connection = new Connection(new C43346Kdu(c53999QlK, 21));
        c53999QlK.A04 = AbstractC36435HSq.A1L(this, 82);
        c53999QlK.A02 = AbstractC36435HSq.A1L(this, 83);
        c53999QlK.A03 = AbstractC36435HSq.A1L(this, 84);
        this.A02 = connection;
        IFF iff4 = this.A01;
        C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(this, 86);
        C43345Kdp c43345KdpA1L2 = AbstractC36435HSq.A1L(this, 87);
        C24750yX.A0G(strA0Z, 1);
        C42892KPr c42892KPr = new C42892KPr();
        c42892KPr.A00 = iff4;
        c42892KPr.A0I = c0vwA00;
        c42892KPr.A0D = interfaceC12030Wt;
        c42892KPr.A0K = c0vwA10;
        c42892KPr.A0M = c42911uX;
        c42892KPr.A0J = c0vwA002;
        c42892KPr.A0E = interfaceC12030Wt2;
        c42892KPr.A0G = c0vwA102;
        c42892KPr.A0N = c42911uX2;
        c42892KPr.A0H = c0vwA003;
        c42892KPr.A0C = c07370AoA002;
        c42892KPr.A0F = c0vwA103;
        c42892KPr.A0L = c42911uX3;
        c42892KPr.A08 = atomicReference;
        c42892KPr.A01 = c53999QlK;
        c42892KPr.A03 = connection;
        c42892KPr.A09 = c43345KdpA1L;
        c42892KPr.A05 = jy5;
        c42892KPr.A04 = c41877Jqx;
        c42892KPr.A0A = c43345KdpA1L2;
        c42892KPr.A06 = AbstractC10760Rg.A0Z(strA0Z, ": WiredLinkSwitchJob");
        c42892KPr.A07 = AbstractC36435HSq.A1K(false);
        c42892KPr.A0B = AbstractC42681u7.A02(null, null, new C43328KdV(c42892KPr, null, 20), c4d0, 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0F = c42892KPr;
    }

    public final void A0C(BTI bti) {
        synchronized (this.A0H) {
            if (((EnumC39827IvY) this.A00.A01) == EnumC39827IvY.A07) {
                C39705ItX c39705ItX = C39705ItX.A00;
                String str = this.A03;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Ignoring link state change to ");
                sbA0k.append(bti);
                AbstractC42362K4q.A06(c39705ItX, " since device has been removed", str, sbA0k);
            } else {
                List listA1H = AbstractC16250gj.A1H(EnumC39827IvY.A05, EnumC39827IvY.A06, EnumC39827IvY.A04);
                AtomicReference atomicReference = this.A04;
                if (listA1H.contains(atomicReference.get()) && AbstractC16250gj.A1H(EnumC39827IvY.A02, EnumC39827IvY.A03).contains((EnumC39827IvY) bti.A01)) {
                    C39705ItX c39705ItX2 = C39705ItX.A00;
                    String str2 = this.A03;
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Ignoring link state change since device is already connected to ");
                    sbA0k2.append(atomicReference.get());
                    AbstractC42362K4q.A03(c39705ItX2, bti, ": ", str2, sbA0k2);
                } else {
                    EnumC39827IvY enumC39827IvY = (EnumC39827IvY) this.A00.A01;
                    EnumC39827IvY enumC39827IvY2 = (EnumC39827IvY) bti.A01;
                    if (enumC39827IvY != enumC39827IvY2) {
                        this.A00 = bti;
                        boolean zDG3 = this.A0S.DG3(bti);
                        this.A0E.A00((BT8) bti.A00, enumC39827IvY2);
                        if (zDG3) {
                            C39705ItX c39705ItX3 = C39705ItX.A00;
                            String str3 = this.A03;
                            StringBuilder sbA0k3 = AnonymousClass001.A0k();
                            sbA0k3.append("Successfully set latest link state to: ");
                            c39705ItX3.mo0d(str3, AnonymousClass001.A0b(this.A00, sbA0k3));
                        } else {
                            C39705ItX c39705ItX4 = C39705ItX.A00;
                            String str4 = this.A03;
                            StringBuilder sbA0k4 = AnonymousClass001.A0k();
                            sbA0k4.append("Failed to set latest link state to: ");
                            c39705ItX4.mo0d(str4, AnonymousClass001.A0b(this.A00, sbA0k4));
                        }
                    }
                }
            }
        }
    }

    public final void A0E(BT8 bt8) {
        C48M c48m;
        C39705ItX c39705ItX = C39705ItX.A00;
        String str = this.A03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("handleConnectionFailure: Connection failure for reason ");
        sbA0k.append(bt8);
        AbstractC42362K4q.A04(c39705ItX, ", closing...", str, sbA0k);
        C53999QlK c53999QlK = this.A07;
        c53999QlK.A03();
        c53999QlK.A04();
        this.A02.reset();
        C42892KPr c42892KPr = this.A0F;
        C54049Qn5 c54049Qn5 = c42892KPr.A02;
        if (c54049Qn5 != null) {
            c54049Qn5.A07();
        }
        c42892KPr.A02 = null;
        AtomicReference atomicReference = this.A04;
        EnumC39827IvY enumC39827IvY = EnumC39827IvY.A03;
        EnumC39827IvY enumC39827IvY2 = (EnumC39827IvY) atomicReference.getAndSet(enumC39827IvY);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("handleConnectionFailure: Setting mainLink from ");
        sbA0k2.append(enumC39827IvY2);
        AbstractC42362K4q.A02(c39705ItX, enumC39827IvY, " to ", str, sbA0k2);
        A0C(new BTI(bt8, enumC39827IvY));
        if (enumC39827IvY2 != null) {
            int iOrdinal = enumC39827IvY2.ordinal();
            if (iOrdinal == 3) {
                AbstractC22352AkD.A1V(this.A0O.get(), bt8);
                C0WC c0wc = this.A0Y;
                AbstractC36441HSw.A0o(c0wc);
                c0wc.D60(null);
                c48m = this.A0b;
            } else if (iOrdinal == 4) {
                AbstractC22352AkD.A1V(this.A0P.get(), bt8);
                C0WC c0wc2 = this.A0Z;
                AbstractC36441HSw.A0o(c0wc2);
                c0wc2.D60(null);
                c48m = this.A0c;
            } else {
                if (iOrdinal != 5) {
                    return;
                }
                AbstractC22352AkD.A1V(this.A0N.get(), bt8);
                C0WC c0wc3 = this.A0X;
                AbstractC36441HSw.A0o(c0wc3);
                c0wc3.D60(null);
                c48m = this.A0a;
            }
            AbstractC40531JHy.A00(c48m);
        }
    }

    public static final /* synthetic */ void A0G(QJ6 qj6, C42894KPu c42894KPu) {
        Connection connection = c42894KPu.A02;
        ByteBuffer byteBuffer = qj6.A00;
        if (byteBuffer == null) {
            C24750yX.A0O("received");
            throw C0RU.createAndThrow();
        }
        connection.onReceivedWithInterrupt(byteBuffer);
    }

    public static final /* synthetic */ void A0H(C42894KPu c42894KPu, IOException iOException) {
        String strA1C;
        Integer num;
        int i;
        EnumC39827IvY enumC39827IvY = (EnumC39827IvY) c42894KPu.A04.get();
        int iOrdinal = enumC39827IvY == null ? -1 : enumC39827IvY.ordinal();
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
                C39705ItX c39705ItX = C39705ItX.A00;
                String str = c42894KPu.A03;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("handleConnectionFailure: Main connection failed, but the main link is ");
                sbA0k.append(enumC39827IvY);
                AbstractC42362K4q.A07(c39705ItX, ", which doesn't make any sense...", str, sbA0k, iOException);
                return;
            }
            strA1C = AbstractC10760Rg.A1C("The socket was closed due to an IOException. This is normal, it means the network connection was severed. ", iOException);
            num = C0RG.A0C;
            i = 1024;
        }
        c42894KPu.A0E(new BT8(num, strA1C, i));
    }

    @Override // p000X.InterfaceC44566Kym
    public InterfaceC44399Kw2 AKo(Function1 function1, int i) {
        InterfaceC44399Kw2 c42891KPq;
        synchronized (this.A0G) {
            if (this.A0M.get()) {
                C39705ItX.A00.mo4w(this.A03, "Cannot create link lease, device is disposed");
                c42891KPq = new C42891KPq(C43739KkN.A00);
            } else {
                UUID uuidRandomUUID = UUID.randomUUID();
                C24750yX.A0F(uuidRandomUUID);
                C43381KeT c43381KeT = new C43381KeT(this, i, uuidRandomUUID, 5768271, 3);
                C24750yX.A0G(uuidRandomUUID, 1);
                C42890KPp c42890KPp = new C42890KPp();
                c42890KPp.A04 = new C42891KPq(c43381KeT);
                c42890KPp.A02 = uuidRandomUUID;
                c42890KPp.A01 = i;
                c42890KPp.A00 = 5768271;
                c42890KPp.A03 = function1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C41877Jqx c41877Jqx = this.A08;
                long jCurrentTimeMillis = System.currentTimeMillis();
                IFF iff = this.A01;
                UUID uuid = (UUID) iff.A02;
                int i2 = iff.A00;
                C24750yX.A0G(uuid, 3);
                C41877Jqx.A02(EnumC40071Izl.LINK_LEASE_CREATE, c41877Jqx, uuid, uuidRandomUUID, i2, i, jCurrentTimeMillis);
                this.A0L.put(uuidRandomUUID, c42890KPp);
                JX7 jx7 = this.A0D;
                EnumC39757IuQ enumC39757IuQ = EnumC39757IuQ.A02;
                jx7.A00(enumC39757IuQ, uuidRandomUUID, i, 5768271);
                C0WC c0wc = i != 1 ? this.A0T : this.A0V;
                C39705ItX c39705ItX = C39705ItX.A00;
                String str = this.A03;
                c39705ItX.mo0d(str, AbstractC10760Rg.A0i("Creating ", " link lease", i));
                if (!AbstractC22359AkK.A1a(c0wc)) {
                    c39705ItX.mo3i(str, AbstractC10760Rg.A0i("First ", " link lease created, connecting to Local Host TCP", i));
                    AbstractC22355AkG.A1W(c0wc, true);
                }
                function1.invoke(enumC39757IuQ);
                c42891KPq = c42890KPp;
            }
        }
        return c42891KPq;
    }

    @Override // p000X.InterfaceC44805L6k
    public void AP6(BT8 bt8) {
        synchronized (this.A0G) {
            if (this.A0M.compareAndSet(false, true)) {
                A0C(new BTI(bt8, EnumC39827IvY.A07));
                this.A0F.AP5();
                this.A0B.AP5();
                this.A0C.AP5();
                this.A0A.AP5();
                AbstractC40531JHy.A00(this.A0b);
                AbstractC40531JHy.A00(this.A0c);
                AbstractC40531JHy.A00(this.A0a);
                Map map = this.A0L;
                Iterator itA0u = C18O.A0u(map);
                while (itA0u.hasNext()) {
                    ((C42890KPp) itA0u.next()).AP5();
                }
                map.clear();
            }
        }
    }

    @Override // p000X.InterfaceC44566Kym
    public Connection Afy() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44805L6k
    public PublicKey Ajr() {
        return this.A06;
    }

    @Override // p000X.InterfaceC44566Kym
    public IFF B02() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44566Kym
    public C42891KPq BkY(Function2 function2) {
        C42701u9 c42701u9A02;
        Function0 hze;
        if (this.A0M.get()) {
            C39705ItX.A00.mo4w(this.A03, "Cannot monitor state, device is disposed");
            hze = C43740KkO.A00;
        } else {
            synchronized (this.A0I) {
                c42701u9A02 = AbstractC42681u7.A02(null, null, C43336Kdd.A00(this, function2, null, 38), this.A0Q, 3);
                this.A0K.add(c42701u9A02);
            }
            hze = new HZE(17, this, c42701u9A02);
        }
        return new C42891KPq(hze);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WiredMetaWearable(bleAddress=");
        sbA0k.append(this.A0J);
        sbA0k.append(", metadata=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
