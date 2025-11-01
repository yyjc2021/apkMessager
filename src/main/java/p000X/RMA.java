package p000X;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.host.camera.HeraMessengerLiteCameraCoordinator;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RMA implements Runnable {
    public static final String __redex_internal_original_name = "LiteCameraViewCoordinator$start$1";
    public final /* synthetic */ R4H A00;

    public RMA(R4H r4h) {
        this.A00 = r4h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C95764e4 c95764e4;
        C51176Olb c51176OlbA00;
        IHeraHost iHeraHostA02;
        R4H r4h = this.A00;
        C52831PuA c52831PuA = r4h.A08;
        boolean zA01 = c52831PuA.A01();
        QKn qKn = (QKn) C273418w.A0D(r4h.A0D);
        if (zA01) {
            Integer num = C0RG.A0N;
            C24750yX.A0G(num, 0);
            qKn.A06 = num;
            r4h.A04.BtU();
            return;
        }
        Integer num2 = C0RG.A00;
        C24750yX.A0G(num2, 0);
        qKn.A06 = num2;
        C273418w.A0D(r4h.A0D);
        ((C177158Rg) C273418w.A0D(((QKn) C273418w.A0D(r4h.A0D)).A08)).A03();
        C02M.A05("LiteCameraViewCoordinator.start", 6658500);
        if (!r4h.A0K) {
            C52834PuD c52834PuD = r4h.A06;
            R7L r7lA00 = c52834PuD.A00();
            FbUserSession fbUserSession = r4h.A02;
            P3F p3f = InterfaceC56152Rwr.A00;
            ((InterfaceC56152Rwr) R7L.A03(c52834PuD, p3f)).A7j(new C54460R6t(r4h));
            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(r4h);
            R2G r2g = new R2G();
            r2g.A00 = weakReferenceA1C;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r7lA00.A0A(r2g);
            C02M.A05("ArEngineController", -1874421237);
            InterfaceC56148Rwn interfaceC56148Rwn = (InterfaceC56148Rwn) R7L.A03(r4h.A06, InterfaceC56148Rwn.A01);
            r4h.A03 = interfaceC56148Rwn;
            if (interfaceC56148Rwn != null) {
                interfaceC56148Rwn.CzU(r4h.A0B.AlF());
            }
            C02M.A00(-1086108302);
            C24750yX.A0G(fbUserSession, 0);
            QYh qYh = c52834PuD.A06;
            qYh.A01 = c52834PuD.A00();
            C272118f.A01(66143);
            if (QYh.A00(qYh) && (c95764e4 = (C95764e4) C273418w.A0D(qYh.A04)) != null && (c51176OlbA00 = c95764e4.A00()) != null && (iHeraHostA02 = c51176OlbA00.A02()) != null) {
                HeraMessengerLiteCameraCoordinator heraMessengerLiteCameraCoordinator = HeraMessengerLiteCameraCoordinator.INSTANCE;
                R7L r7l = qYh.A01;
                if (r7l != null) {
                    L6K l6k = (L6K) R7L.A01(r7l, L6K.A00);
                    R7L r7l2 = qYh.A01;
                    if (r7l2 != null) {
                        heraMessengerLiteCameraCoordinator.configureCameraPipeline(iHeraHostA02, l6k, (InterfaceC56152Rwr) R7L.A01(r7l2, p3f));
                    }
                }
                C24750yX.A0O("liteCameraController");
                throw C0RU.createAndThrow();
            }
            r4h.A0K = true;
        }
        C52834PuD c52834PuD2 = r4h.A06;
        C02M.A05("CameraHost.resume", 1850050102);
        synchronized (c52834PuD2.A08) {
            QYh qYh2 = c52834PuD2.A06;
            C272118f.A01(66143);
            FbUserSession fbUserSession2 = C19p.A07;
            AbstractC93754aD.A1E(qYh2.A03);
            if (QYh.A01(qYh2)) {
                ((L6K) R7L.A01(c52834PuD2.A00(), L6K.A00)).enable(false);
            }
            c52834PuD2.A00().resume();
            C24750yX.A0G(c52834PuD2.A01, 0);
            C272118f.A01(66143);
            if (QYh.A00(qYh2)) {
                HeraMessengerLiteCameraCoordinator heraMessengerLiteCameraCoordinator2 = HeraMessengerLiteCameraCoordinator.INSTANCE;
                R7L r7l3 = qYh2.A01;
                if (r7l3 == null) {
                    C24750yX.A0O("liteCameraController");
                    throw C0RU.createAndThrow();
                }
                heraMessengerLiteCameraCoordinator2.onLiteCameraStarted((L6K) R7L.A01(r7l3, L6K.A00), qYh2.A00, qYh2.A02.A00);
            }
        }
        C02M.A00(1097928063);
        QRk qRk = r4h.A05;
        qRk.A00();
        qRk.A02(r4h.A00);
        FbUserSession fbUserSession3 = r4h.A02;
        C24750yX.A0G(fbUserSession3, 0);
        C273418w.A0E(c52831PuA.A03).execute(new RQT(fbUserSession3, c52831PuA));
        r4h.A05.A03("countUpdateEncodingVideoStatus");
        ECH.A18(r4h.A0C).submit(new RMC(r4h));
        QJX qjx = r4h.A09;
        ContentResolver contentResolver = qjx.A00.getContentResolver();
        Uri uriFor = Settings.System.getUriFor("accelerometer_rotation");
        ContentObserver c51332Oqw = qjx.A01;
        if (c51332Oqw == null) {
            c51332Oqw = new C51332Oqw(qjx, 1);
            qjx.A01 = c51332Oqw;
        }
        contentResolver.registerContentObserver(uriFor, false, c51332Oqw);
        QJX.A00(qjx);
        C02M.A00(-952457777);
        QKn qKn2 = (QKn) C273418w.A0D(r4h.A0D);
        Integer num3 = C0RG.A01;
        C24750yX.A0G(num3, 0);
        qKn2.A06 = num3;
        r4h.A0I.set(false);
    }
}
