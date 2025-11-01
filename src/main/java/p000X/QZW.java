package p000X;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.Executors;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QZW {
    public static final C52501PoT A03;
    public static final C52501PoT A04;
    public HandlerC51363Orj A00;
    public RYF A01;
    public IOException A02;

    static {
        C52501PoT c52501PoT = new C52501PoT();
        c52501PoT.A00 = 2;
        c52501PoT.A01 = -9223372036854775807L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c52501PoT;
        C52501PoT c52501PoT2 = new C52501PoT();
        c52501PoT2.A00 = 3;
        c52501PoT2.A01 = -9223372036854775807L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = c52501PoT2;
    }

    public QZW(String str) {
        this.A01 = new RYF(new C50939OhL(2), Executors.newSingleThreadExecutor(new ThreadFactoryC51032Oiq(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(665), str), 0)));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00(RIF rif) {
        HandlerC51363Orj handlerC51363Orj = this.A00;
        if (handlerC51363Orj != null) {
            handlerC51363Orj.A06 = true;
            handlerC51363Orj.A02 = null;
            if (handlerC51363Orj.hasMessages(1)) {
                handlerC51363Orj.A04 = true;
                handlerC51363Orj.removeMessages(1);
            } else {
                synchronized (handlerC51363Orj) {
                    handlerC51363Orj.A04 = true;
                    handlerC51363Orj.A05.AEA();
                    Thread thread = handlerC51363Orj.A03;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            handlerC51363Orj.A07.A00 = null;
            SystemClock.elapsedRealtime();
            InterfaceC55924RsX interfaceC55924RsX = handlerC51363Orj.A01;
            AbstractC116205dI.A01(interfaceC55924RsX);
            interfaceC55924RsX.CC3(handlerC51363Orj.A05, true);
            handlerC51363Orj.A01 = null;
        }
        if (rif != null) {
            RYF ryf = this.A01;
            RunnableC54718RKb runnableC54718RKb = new RunnableC54718RKb();
            runnableC54718RKb.A00 = rif;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ryf.execute(runnableC54718RKb);
        }
        RYF ryf2 = this.A01;
        ryf2.A00.accept(ryf2.A01);
    }

    public void A01(InterfaceC55924RsX interfaceC55924RsX, InterfaceC55840Rqn interfaceC55840Rqn) {
        Looper looperMyLooper = Looper.myLooper();
        AbstractC116205dI.A02(looperMyLooper);
        this.A02 = null;
        SystemClock.elapsedRealtime();
        HandlerC51363Orj handlerC51363Orj = new HandlerC51363Orj(looperMyLooper, interfaceC55924RsX, interfaceC55840Rqn, this);
        QZW qzw = handlerC51363Orj.A07;
        AbstractC116205dI.A06(AnonymousClass001.A1T(qzw.A00));
        qzw.A00 = handlerC51363Orj;
        HandlerC51363Orj.A00(handlerC51363Orj);
    }
}
