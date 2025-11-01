package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QSk {
    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC22250AiV A00(Context context, FbUserSession fbUserSession, InterfaceC22092Afa interfaceC22092Afa, C8BY c8by, int i) {
        int i2;
        R4H r4h;
        if (C18N.A1X(C1CO.A08(), 2342156596926029229L)) {
            AbstractC272018e.A05(148429);
            R4I r4i = new R4I();
            r4i.A05 = context;
            r4i.A0B = interfaceC22092Afa;
            r4i.A02 = i;
            r4i.A0J = c8by;
            r4i.A07 = fbUserSession;
            r4i.A0C = new QRk();
            r4i.A0N = AbstractC93744aC.A10();
            r4i.A0M = AnonymousClass001.A0S();
            r4i.A0I = C273518x.A00(68241);
            C02M.A05("LiteCameraViewCoordinator", 184225718);
            r4i.A0F = C273318u.A01(context, 16419);
            r4i.A0G = C273318u.A01(context, 66397);
            C273418w c273418wA01 = C273318u.A01(context, 66508);
            r4i.A0E = c273418wA01;
            r4i.A0H = C273318u.A01(context, 66216);
            R4K r4k = new R4K(r4i);
            QPU qpu = new QPU();
            qpu.A00 = r4k;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r4i.A0D = qpu;
            qpu.A01(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT);
            r4i.A00 = HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT;
            r4i.A01 = 384;
            QHC qhc = new QHC();
            r4i.A09 = qhc;
            qhc.A00 = Math.max(384, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT);
            qhc.A01 = Math.min(384, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT);
            r4i.A0A = null;
            C02M.A05("setRendererEventSender", -217205801);
            ((InterfaceC22260Aig) C273418w.A0D(c273418wA01)).D43(r4i);
            C02M.A00(531150917);
            RME rme = new RME(r4i);
            if (C8BY.A0W(r4i.A0J)) {
                rme.run();
            } else {
                ((ExecutorService) r4i.A0F.get()).submit(rme);
            }
            i2 = -545063492;
            r4h = r4i;
        } else {
            AbstractC272018e.A05(148430);
            R4H r4h2 = new R4H();
            r4h2.A01 = context;
            r4h2.A04 = interfaceC22092Afa;
            r4h2.A00 = i;
            r4h2.A0F = c8by;
            r4h2.A02 = fbUserSession;
            r4h2.A0E = C273318u.A00(148428);
            r4h2.A0C = C273318u.A01(context, 16419);
            QRk qRk = new QRk();
            r4h2.A05 = qRk;
            r4h2.A0D = C273318u.A00(148426);
            r4h2.A0H = AbstractC36435HSq.A1K(false);
            r4h2.A0I = AbstractC36435HSq.A1K(false);
            C02M.A05("LiteCameraViewCoordinator", 1816871378);
            InterfaceC22260Aig interfaceC22260Aig = (InterfaceC22260Aig) AbstractC272018e.A07(context, 66508);
            r4h2.A0B = interfaceC22260Aig;
            C273418w.A0G(r4h2.A0E);
            C24750yX.A0G(interfaceC22260Aig, 2);
            C52831PuA c52831PuA = new C52831PuA();
            c52831PuA.A01 = fbUserSession;
            c52831PuA.A02 = interfaceC22260Aig;
            Context contextA00 = FbInjector.A00();
            c52831PuA.A00 = contextA00;
            C24750yX.A0C(contextA00);
            c52831PuA.A04 = C273318u.A01(contextA00, 66216);
            c52831PuA.A03 = C273318u.A01(contextA00, 16419);
            c52831PuA.A05 = AnonymousClass001.A0S();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r4h2.A08 = c52831PuA;
            AbstractC272018e.A05(148425);
            QKn qKn = (QKn) C273418w.A0D(r4h2.A0D);
            C24750yX.A0G(qKn, 3);
            C52834PuD c52834PuD = new C52834PuD();
            c52834PuD.A01 = fbUserSession;
            c52834PuD.A04 = qKn;
            c52834PuD.A03 = interfaceC22092Afa;
            c52834PuD.A05 = c52831PuA;
            Context contextA002 = FbInjector.A00();
            c52834PuD.A00 = contextA002;
            c52834PuD.A07 = C273318u.A00(16419);
            C24750yX.A0C(contextA002);
            QYh qYh = new QYh();
            qYh.A00 = contextA002;
            qYh.A02 = qKn;
            qYh.A03 = C273318u.A01(contextA002, 65552);
            qYh.A04 = C273518x.A00(68241);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52834PuD.A06 = qYh;
            c52834PuD.A08 = AnonymousClass001.A0S();
            c52834PuD.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r4h2.A06 = c52834PuD;
            QJX qjx = new QJX();
            qjx.A00 = context;
            qjx.A02 = c52834PuD;
            qjx.A03 = C273318u.A01(context, 65552);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r4h2.A09 = qjx;
            int i3 = ((QKn) C273418w.A0D(r4h2.A0D)).A02;
            int i4 = ((QKn) C273418w.A0D(r4h2.A0D)).A01;
            R4J r4j = new R4J(r4h2);
            QPU qpu2 = new QPU();
            qpu2.A00 = r4j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r4h2.A0A = qpu2;
            qpu2.A01(Math.max(i3, i4));
            AbstractC272018e.A05(148427);
            QKn qKn2 = (QKn) C273418w.A0D(r4h2.A0D);
            C24750yX.A0G(qKn2, 2);
            RD8 rd8 = new RD8();
            rd8.A00 = fbUserSession;
            rd8.A03 = qKn2;
            rd8.A01 = qRk;
            rd8.A04 = qpu2;
            rd8.A05 = interfaceC22260Aig;
            rd8.A02 = c52834PuD;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r4h2.A07 = rd8;
            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(r4h2);
            R4M r4m = new R4M();
            r4m.A00 = weakReferenceA1C;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC22260Aig.D43(r4m);
            RM9 rm9 = new RM9(r4h2);
            if (C8BY.A0W(r4h2.A0F)) {
                rm9.run();
            } else {
                ECH.A18(r4h2.A0C).submit(rm9);
            }
            i2 = -1887405793;
            r4h = r4h2;
        }
        C02M.A00(i2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r4h;
    }
}
