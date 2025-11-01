package p000X;

import android.os.Looper;
import com.facebook.common.dextricks.Constants;
import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.facebook.wearable.datax.Service;
import com.meta.common.monad.railway.Result;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.QiW */
/* loaded from: classes10.dex */
public final class C53914QiW {
    public AbstractC52734PsS A00;
    public C54049Qn5 A01;
    public C54038Qmm A02;
    public C53562QOe A03;
    public C52859Puf A04;
    public final C53999QlK A05;
    public final C53999QlK A06;
    public final Connection A07;
    public final Connection A08;
    public final QGZ A09;
    public final ArrayDeque A0A;
    public final UUID A0B;
    public final UUID A0C;
    public final AtomicBoolean A0D;
    public final AtomicBoolean A0E;
    public final Function1 A0F;
    public final Function2 A0G;
    public final C53275QAb A0H;
    public final AtomicBoolean A0I;
    public final Function1 A0J;
    public final Function1 A0K;

    public C53914QiW(C53275QAb c53275QAb, UUID uuid, Function1 function1, Function1 function12, Function1 function13, Function2 function2) {
        C18O.A1O(uuid, 1, c53275QAb);
        this.A0C = uuid;
        this.A0F = function1;
        this.A0J = function12;
        this.A0G = function2;
        this.A0K = function13;
        this.A0H = c53275QAb;
        this.A0I = new AtomicBoolean();
        this.A0D = new AtomicBoolean();
        this.A0A = AbstractC50863Ofy.A11();
        this.A0B = uuid;
        this.A0E = AbstractC93744aC.A10();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("lam:LinkedDevice-");
        sbA0k.append(uuid);
        C53999QlK c53999QlK = new C53999QlK(Q98.A00(), AnonymousClass001.A0e("-Main", sbA0k), Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, 8);
        c53999QlK.A04 = new C51173OlY(this, 17);
        c53999QlK.A02 = new C51173OlY(this, 18);
        c53999QlK.A03 = new C51173OlY(this, 19);
        this.A05 = c53999QlK;
        C53999QlK c53999QlK2 = new C53999QlK(Q98.A00(), AnonymousClass001.A0e("-Preamble", AbstractC36438HSt.A0y(uuid, "lam:LinkedDevice-")), Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, 8);
        this.A06 = c53999QlK2;
        Q92 q92 = Connection.Companion;
        Connection connection = new Connection(new C43346Kdu(c53999QlK2, 23));
        c53999QlK2.A04 = new C51173OlY(this, 20);
        this.A08 = connection;
        this.A07 = new Connection(new C43346Kdu(c53999QlK, 22));
        this.A09 = new QGZ(this);
    }

    public static final Result A00(AbstractC52734PsS abstractC52734PsS, QNN qnn, C54049Qn5 c54049Qn5, C53914QiW c53914QiW, EnumC52261PjT enumC52261PjT) {
        Object c0ak;
        Function1 function1;
        EnumC52208Pfx enumC52208Pfx;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("switchLink: Switching to linkType=");
        EnumC39776Iuj enumC39776IujA00 = abstractC52734PsS.A00();
        AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0b(enumC39776IujA00, sbA0k));
        try {
            c0ak = (C23955BSs) c54049Qn5.A06(abstractC52734PsS, qnn, enumC52261PjT, C0RG.A01).get(10000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 == null) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("Link switched to ");
            Object obj = ((C23955BSs) c0ak).A01;
            AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0b(obj, sbA0k2));
            return AbstractC42006Jte.A02(obj);
        }
        if (enumC39776IujA00 != EnumC39776Iuj.A03) {
            if (enumC39776IujA00 == EnumC39776Iuj.A04) {
                function1 = c53914QiW.A0K;
                enumC52208Pfx = EnumC52208Pfx.A08;
            }
            return AbstractC42006Jte.A01(thA00);
        }
        function1 = c53914QiW.A0K;
        enumC52208Pfx = EnumC52208Pfx.A07;
        function1.invoke(enumC52208Pfx);
        return AbstractC42006Jte.A01(thA00);
    }

    public static final void A01(C53914QiW c53914QiW, Function0 function0) {
        if (c53914QiW.A0I.compareAndSet(false, true)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Device disposed ");
            UUID uuid = c53914QiW.A0B;
            AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0b(uuid, sbA0k));
            C53562QOe c53562QOe = c53914QiW.A03;
            if (c53562QOe != null) {
                c53562QOe.A01();
            }
            C54038Qmm c54038Qmm = c53914QiW.A02;
            if (c54038Qmm != null) {
                c54038Qmm.A05();
            }
            c53914QiW.A0E.set(false);
            ArrayDeque arrayDeque = c53914QiW.A0A;
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                try {
                    ((Function0) it.next()).invoke();
                } catch (Throwable th) {
                    C0AX.A00(th);
                }
            }
            arrayDeque.clear();
            function0.invoke();
            if (!c53914QiW.A0D.get()) {
                AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0Z(uuid, "Device link disconnected ", AnonymousClass001.A0k()));
            }
            c53914QiW.A0J.invoke(c53914QiW);
        }
    }

    public final EnumC39776Iuj A02() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("getTransportType: type=");
        AbstractC52734PsS abstractC52734PsS = this.A00;
        AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0b(abstractC52734PsS != null ? abstractC52734PsS.A00() : null, sbA0k));
        AbstractC52734PsS abstractC52734PsS2 = this.A00;
        if (abstractC52734PsS2 != null) {
            return abstractC52734PsS2.A00();
        }
        return null;
    }

    public final void A03(AbstractC52734PsS abstractC52734PsS, C52859Puf c52859Puf) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Opening device ");
        UUID uuid = this.A0B;
        sbA0k.append(uuid);
        sbA0k.append(AbstractC165597oP.A00(113));
        AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0b(abstractC52734PsS.A00(), sbA0k));
        this.A04 = c52859Puf;
        this.A00 = abstractC52734PsS;
        C53999QlK c53999QlK = this.A06;
        c53999QlK.A03();
        c53999QlK.A04();
        Connection connection = this.A08;
        connection.reset();
        PrivateKey privateKey = c52859Puf.A00;
        PublicKey publicKey = c52859Puf.A01;
        C55043RYg c55043RYg = new C55043RYg(this, 15);
        C51173OlY c51173OlY = new C51173OlY(this, 14);
        C24750yX.A0J(privateKey, publicKey);
        C53562QOe c53562QOe = new C53562QOe();
        c53562QOe.A04 = connection;
        c53562QOe.A02 = privateKey;
        c53562QOe.A03 = publicKey;
        c53562QOe.A09 = c55043RYg;
        c53562QOe.A0A = c51173OlY;
        c53562QOe.A08 = new AtomicBoolean();
        AtomicBoolean atomicBooleanA1K = AbstractC36435HSq.A1K(false);
        AtomicBoolean atomicBooleanA1K2 = AbstractC36435HSq.A1K(false);
        C53592QQg c53592QQg = new C53592QQg();
        c53592QQg.A00 = atomicBooleanA1K;
        c53592QQg.A01 = atomicBooleanA1K2;
        c53562QOe.A07 = c53592QQg;
        LocalChannel localChannel = new LocalChannel(connection, 30);
        localChannel.onError = new C51173OlY(c53562QOe, 25);
        c53562QOe.A05 = localChannel;
        Service service = new Service(30);
        service.onReceived = new C51239Oo3(c53562QOe, 6);
        c53562QOe.A06 = service;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c53562QOe;
        C52852PuX c52852PuX = new C52852PuX();
        c52852PuX.A00 = 10000L;
        c52852PuX.A01 = 10000L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C51173OlY c51173OlY2 = new C51173OlY(this, 15);
        C51173OlY c51173OlY3 = new C51173OlY(this, 16);
        this.A02 = new C54038Qmm(Looper.getMainLooper(), c53999QlK, c52852PuX, connection, new C51055OjH(5), new C51055OjH(6), c51173OlY2, new C55044RYh(abstractC52734PsS, this, 10), c51173OlY3);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(AnonymousClass001.A0Z(uuid, "Settings up secure link ", AnonymousClass001.A0k()));
        sbA0k2.append('\n');
        AbstractC93764aE.A17("  - app key: ", AbstractC061004r.A06(new C51134Oki(27), privateKey.recoverPublicKey().serialize()), sbA0k2);
        sbA0k2.append('\n');
        AbstractC93764aE.A17("  - device key: ", AbstractC061004r.A06(new C51134Oki(27), publicKey.serialize()), sbA0k2);
        AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0g(sbA0k2, '\n'));
        c53999QlK.A08(abstractC52734PsS, null);
        c53999QlK.A07(abstractC52734PsS);
        c53999QlK.A0E.compareAndSet(false, true);
        C54038Qmm c54038Qmm = this.A02;
        if (c54038Qmm != null) {
            C54038Qmm.A01(c54038Qmm, new C55043RYg(c54038Qmm, 12));
        }
        c53999QlK.A06();
    }
}
