package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class P0A extends AbstractC878046y {
    /* JADX WARN: Finally extract failed */
    public static final Qml A00(C45U c45u) {
        C1Ae c1Ae = new C1Ae(c45u, new int[0]);
        Qml qml = new Qml();
        qml.A04 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        qml.A0A = C273318u.A03(interfaceC76673fl, 65552);
        qml.A08 = C273518x.A00(147540);
        qml.A05 = C273518x.A00(148560);
        qml.A07 = C273518x.A00(131236);
        qml.A0C = (AnonymousClass451) AbstractC272018e.A09(interfaceC76673fl, 69306);
        qml.A09 = AbstractC93734aB.A0b();
        qml.A06 = C273518x.A00(131160);
        C4MP c4mp = (C4MP) AbstractC272018e.A09(interfaceC76673fl, 115494);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(qml.A0A);
        C273418w.A0G(qml.A08);
        boolean zAc5 = ((MobileConfigUnsafeContext) C1CO.A0B(fbUserSessionA04, 0)).Ac5(36310671428093054L, false);
        C273418w.A0G(qml.A08);
        C1Vd.A00(QD8.A01, ECJ.A0S(), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        C273418w.A0G(qml.A08);
        C1Vd.A00(QD8.A02, ECJ.A0S(), -150);
        C52372PmA c52372PmA = new C52372PmA();
        c52372PmA.A00 = zAc5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC272018e.A0F(c4mp);
        try {
            C52680PrY c52680PrY = new C52680PrY();
            c52680PrY.A04 = C271818c.A00(114698);
            c52680PrY.A05 = (C48308Mz1) C272118f.A01(132853);
            c52680PrY.A03 = C271818c.A00(131160);
            c52680PrY.A01 = (C0Js) C272118f.A01(65751);
            c52680PrY.A02 = (C30841Pv) C272118f.A01(65570);
            c52680PrY.A00 = fbUserSessionA04;
            c52680PrY.A06 = c52372PmA;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            qml.A0B = c52680PrY;
            qml.A0G = C18N.A1X(AbstractC93744aC.A0L(qml.A09), 36315610640492430L);
            qml.A00 = C18N.A08(AbstractC93744aC.A0L(qml.A09), 36597085617262226L);
            qml.A01 = C18N.A08(AbstractC93744aC.A0L(qml.A09), 36597085617327763L);
            qml.A02 = C18N.A0B(AbstractC93744aC.A0L(qml.A09), 36597085617720980L);
            qml.A0E = ((MobileConfigUnsafeContext) AbstractC93744aC.A0L(qml.A09)).BGD(36875743096078940L);
            qml.A0D = ((MobileConfigUnsafeContext) AbstractC93744aC.A0L(qml.A09)).BGD(36878560595018640L);
            qml.A0F = C18N.A1X(AbstractC93744aC.A0L(qml.A09), 36315610641541011L);
            qml.A0J = C18N.A1X(AbstractC93744aC.A0L(qml.A09), 36315610641344401L);
            qml.A0H = C18N.A1X(AbstractC93744aC.A0L(qml.A09), 36312793149150996L);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return qml;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
