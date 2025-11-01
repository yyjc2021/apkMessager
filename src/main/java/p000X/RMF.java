package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import com.facebook.wearable.common.comms.hera.host.camera.HeraMessengerLiteCameraCoordinator;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RMF implements Runnable {
    public static final String __redex_internal_original_name = "LiteCameraViewCoordinator457$start$1";
    public final /* synthetic */ R4I A00;

    public RMF(R4I r4i) {
        this.A00 = r4i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C95764e4 c95764e4;
        C51176Olb c51176OlbA00;
        IHeraHost iHeraHostA02;
        R4I r4i = this.A00;
        if (AbstractC50864Ofz.A05(r4i.A05) != 0) {
            r4i.A0B.BtU();
            return;
        }
        C02M.A05("LiteCameraViewCoordinator.start", -561718379);
        if (!r4i.A0R) {
            C02M.A05("setPreviewQualityLevel", -211939696);
            R7L r7lA00 = R4I.A00(r4i);
            Object obj = r4i.A0G.get();
            C24750yX.A0C(obj);
            C177158Rg c177158Rg = (C177158Rg) obj;
            C24750yX.A0G(c177158Rg, 1);
            R81 r81 = new R81();
            r81.A00 = new C8CW(c177158Rg);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((C51678OxX) R7L.A00(r7lA00)).A0N = r81;
            C02M.A00(-1251738649);
            Integer num = r4i.A0L;
            if (num == null) {
                r4i.A0G.get();
                num = 1;
                r4i.A0L = num;
            }
            r7lA00.A07(num.intValue());
            R4I.A03(r4i);
            P3F p3f = InterfaceC56152Rwr.A00;
            ((InterfaceC56152Rwr) R7L.A01(r7lA00, p3f)).A7j(new C54461R6u(r4i));
            r7lA00.A0A(new R2I(r4i));
            C02M.A05("ArEngineController", -200087287);
            InterfaceC56148Rwn interfaceC56148Rwn = (InterfaceC56148Rwn) R7L.A02(R4I.A00(r4i), InterfaceC56148Rwn.A01);
            r4i.A08 = interfaceC56148Rwn;
            if (interfaceC56148Rwn != null) {
                interfaceC56148Rwn.CzU(((InterfaceC22260Aig) r4i.A0E.get()).AlF());
            }
            C02M.A00(1103354930);
            C272118f.A01(66143);
            if (R4I.A09(r4i) && (c95764e4 = (C95764e4) C273418w.A0D(r4i.A0I)) != null && (c51176OlbA00 = c95764e4.A00()) != null && (iHeraHostA02 = c51176OlbA00.A02()) != null) {
                HeraMessengerLiteCameraCoordinator.INSTANCE.configureCameraPipeline(iHeraHostA02, (L6K) R7L.A01(R4I.A00(r4i), L6K.A00), (InterfaceC56152Rwr) R7L.A01(R4I.A00(r4i), p3f));
            }
            r4i.A0R = true;
        }
        C02M.A05("LiteCamera.resume", 1531576074);
        R4I.A00(r4i).resume();
        C272118f.A01(66143);
        if (R4I.A09(r4i)) {
            HeraMessengerLiteCameraCoordinator heraMessengerLiteCameraCoordinator = HeraMessengerLiteCameraCoordinator.INSTANCE;
            L6K l6k = (L6K) R7L.A01(R4I.A00(r4i), L6K.A00);
            Context context = r4i.A05;
            Integer numA0m = r4i.A0L;
            if (numA0m == null) {
                r4i.A0G.get();
                numA0m = AbstractC36436HSr.A0m();
                r4i.A0L = numA0m;
            }
            heraMessengerLiteCameraCoordinator.onLiteCameraStarted(l6k, context, numA0m.intValue());
        }
        C02M.A00(352238543);
        QRk qRk = r4i.A0C;
        qRk.A00();
        qRk.A02(r4i.A02);
        C18N.A14(r4i.A0F).execute(new RMG(r4i));
        r4i.A0C.A03("countUpdateEncodingVideoStatus");
        ((ExecutorService) r4i.A0F.get()).submit(new RMI(r4i));
        ContentResolver contentResolver = r4i.A05.getContentResolver();
        Uri uriFor = Settings.System.getUriFor("accelerometer_rotation");
        ContentObserver c51332Oqw = r4i.A06;
        if (c51332Oqw == null) {
            c51332Oqw = new C51332Oqw(r4i, 0);
            r4i.A06 = c51332Oqw;
        }
        contentResolver.registerContentObserver(uriFor, false, c51332Oqw);
        R4I.A07(r4i);
        C02M.A00(2002765110);
    }
}
