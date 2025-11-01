package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.lang.Thread;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qme */
/* loaded from: classes10.dex */
public class C54033Qme {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C51764P1g A04;
    public C54044Qmv A05;
    public AbstractC53766Qae A06;
    public AbstractC53766Qae A07;
    public QZ6 A08;
    public Map A09;
    public Set A0A;
    public boolean A0B;
    public final long A0C;
    public final Handler A0D;
    public final C54014Qlp A0E;
    public final QOL A0F;
    public final InterfaceC56077RvR A0G;
    public final QGJ A0H;
    public final C53980QkI A0I;
    public final List A0J;
    public final Map A0K;
    public final Map A0L;
    public final Map A0M;
    public final ExecutorService A0N;
    public final Context A0O;
    public final Handler.Callback A0P;
    public final Thread.UncaughtExceptionHandler A0Q;

    public C54033Qme(Context context, C53917Qif c53917Qif, C54014Qlp c54014Qlp, QOL qol, InterfaceC56077RvR interfaceC56077RvR, QGJ qgj, QZ6 qz6, C53980QkI c53980QkI, Integer num) {
        C18O.A1P(c53980QkI, 3, num);
        this.A0O = context;
        this.A08 = qz6;
        this.A0I = c53980QkI;
        this.A0G = interfaceC56077RvR;
        this.A0F = qol;
        this.A0H = qgj;
        this.A0E = c54014Qlp;
        this.A0K = AnonymousClass001.A0w();
        C54133Qpw c54133Qpw = new C54133Qpw(this, 2);
        this.A0P = c54133Qpw;
        C54995RWd c54995RWd = new C54995RWd(this, 0);
        this.A0Q = c54995RWd;
        this.A05 = qz6.A0C;
        this.A0N = c53917Qif.A01(num == C0RG.A00 ? C0RG.A04 : C0RG.A05);
        this.A0J = C18N.A11();
        this.A0L = AnonymousClass001.A0w();
        this.A0M = AnonymousClass001.A0w();
        int i = this.A08.A0F.A03;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.A0C = (OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED * timeUnit.toMicros(1L)) / i;
        this.A04 = new C51764P1g(timeUnit, -1L, -1L);
        this.A0A = AnonymousClass001.A0x();
        Looper looperA0L = AbstractC50863Ofy.A0L(AbstractC93744aC.A08("audio", -16));
        if (looperA0L == null) {
            throw AnonymousClass001.A0O();
        }
        HandlerC51348OrR handlerC51348OrR = new HandlerC51348OrR(looperA0L, c54133Qpw);
        handlerC51348OrR.A00 = c54995RWd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = handlerC51348OrR;
    }

    public static final InterfaceC56028RuZ A00(C54033Qme c54033Qme, String str) {
        Map map = c54033Qme.A0L;
        Future future = (Future) map.get(str);
        if (future != null) {
            try {
                return (InterfaceC56028RuZ) future.get();
            } catch (Exception e) {
                map.remove(str);
                QOL qol = c54033Qme.A0F;
                C24750yX.A0G(str, 0);
                qol.A01.AOV(str);
                Integer num = C0RG.A00;
                QGJ qgj = c54033Qme.A0H;
                if (qgj != null) {
                    C24750yX.A0G(num, 0);
                    RBW rbw = qgj.A00;
                    rbw.A0p.postDelayed(new RU6(rbw, num, e), 0L);
                }
            }
        }
        return null;
    }

    public static final void A01(C54033Qme c54033Qme) throws Throwable {
        Object objRemove;
        c54033Qme.A00 = 0;
        QZR qzr = new QZR();
        C54014Qlp c54014Qlp = c54033Qme.A0E;
        if (c54014Qlp != null) {
            C54014Qlp.A01(c54014Qlp, C18M.A00(962), null);
        }
        while (true) {
            List list = c54033Qme.A0J;
            if (list.isEmpty()) {
                list.clear();
                Map map = c54033Qme.A0L;
                Iterator itA0z = C18N.A0z(C18N.A0y(map.keySet()));
                while (itA0z.hasNext()) {
                    qzr.A01(A00(c54033Qme, (String) C18N.A0o(itA0z))).A00.A00();
                }
                map.clear();
                c54033Qme.A0N.shutdown();
                Handler handler = c54033Qme.A0D;
                handler.removeCallbacksAndMessages(null);
                handler.getLooper().quit();
                c54033Qme.A0F.A02.release();
                qzr.A02();
                return;
            }
            try {
                objRemove = list.remove(0);
            } catch (Exception e) {
                QZR.A00(qzr, e);
            }
            if (objRemove == null) {
                throw AnonymousClass001.A0O();
            }
            ((Future) objRemove).get();
        }
    }

    public static final void A02(C54033Qme c54033Qme) {
        AbstractC53766Qae abstractC53766Qae = c54033Qme.A06;
        boolean z = false;
        if (abstractC53766Qae != null) {
            z = true;
            abstractC53766Qae.A00();
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        C54044Qmv c54044Qmv = c54033Qme.A05;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        PfR pfR = PfR.A02;
        Iterator itA10 = AnonymousClass001.A10(c54044Qmv.A0D(pfR));
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            AbstractMap abstractMap = (AbstractMap) entryA13.getValue();
            C24750yX.A0F(abstractMap);
            Iterator itA102 = AnonymousClass001.A10(abstractMap);
            while (itA102.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                Object key = entryA132.getKey();
                C53906QiN c53906QiN = (C53906QiN) entryA132.getValue();
                C54044Qmv c54044Qmv2 = c54033Qme.A05;
                if (c54044Qmv2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c54044Qmv2.A05(pfR, strA0j);
                C24750yX.A0F(strA0j);
                C24750yX.A0F(c53906QiN);
                C24750yX.A0J(strA0j, c53906QiN);
                C52549PpI c52549PpI = new C52549PpI();
                c52549PpI.A02 = strA0j;
                c52549PpI.A00 = c53906QiN.A00;
                c52549PpI.A01 = c53906QiN.A01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mapA0w.put(key, c52549PpI);
            }
        }
        HashMap mapA0w2 = AnonymousClass001.A0w();
        Iterator itA103 = AnonymousClass001.A10(mapA0w);
        while (itA103.hasNext()) {
            Map.Entry entryA133 = AnonymousClass001.A13(itA103);
            mapA0w2.put(entryA133.getKey(), ((C52549PpI) entryA133.getValue()).A00);
        }
        C51851P6i c51851P6i = new C51851P6i(c54033Qme.A08.A0E, c54033Qme, mapA0w, mapA0w2, 0);
        c54033Qme.A06 = c51851P6i;
        if (z) {
            c51851P6i.A01(c54033Qme.A03);
        }
    }

    public static final void A03(C54033Qme c54033Qme, Throwable th) {
        String stackTraceString;
        QZR qzr = new QZR();
        C24750yX.A0G(th, 0);
        QZR.A00(qzr, th);
        if (c54033Qme.A08.A0E.A1W()) {
            c54033Qme.A0F.A02.DAu(th);
        }
        try {
            A01(c54033Qme);
        } catch (Throwable unused) {
            QZR.A00(qzr, th);
        }
        C54014Qlp c54014Qlp = c54033Qme.A0E;
        if (c54014Qlp != null) {
            Throwable th2 = qzr.A01;
            HashMap mapA0w = AnonymousClass001.A0w();
            if (th2 == null) {
                stackTraceString = "";
            } else {
                stackTraceString = Log.getStackTraceString(th2);
                C24750yX.A0F(stackTraceString);
            }
            mapA0w.put("error_trace", stackTraceString);
            C54014Qlp.A01(c54014Qlp, "audio_pipeline_error", mapA0w);
        }
        Integer num = C0RG.A00;
        Throwable th3 = qzr.A01;
        QGJ qgj = c54033Qme.A0H;
        if (qgj != null) {
            C24750yX.A0G(num, 0);
            RBW rbw = qgj.A00;
            rbw.A0p.postDelayed(new RU6(rbw, num, th3), 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A04(C54033Qme c54033Qme) {
        boolean z;
        long j = c54033Qme.A03;
        if (j > c54033Qme.A02) {
            z = c54033Qme.A0B;
        }
        return c54033Qme.A00 == 2 ? z && c54033Qme.A04.A05(TimeUnit.MICROSECONDS, j, c54033Qme.A08.A0E.A2H()) : z;
    }
}
