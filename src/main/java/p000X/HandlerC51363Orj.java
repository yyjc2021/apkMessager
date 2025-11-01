package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;

/* renamed from: X.Orj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class HandlerC51363Orj extends Handler implements Runnable {
    public static final String __redex_internal_original_name = "Loader$LoadTask";
    public int A00;
    public InterfaceC55924RsX A01;
    public IOException A02;
    public Thread A03;
    public boolean A04;
    public final InterfaceC55840Rqn A05;
    public volatile boolean A06;
    public final /* synthetic */ QZW A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC51363Orj(Looper looper, InterfaceC55924RsX interfaceC55924RsX, InterfaceC55840Rqn interfaceC55840Rqn, QZW qzw) {
        super(looper);
        this.A07 = qzw;
        this.A05 = interfaceC55840Rqn;
        this.A01 = interfaceC55924RsX;
    }

    public static void A00(HandlerC51363Orj handlerC51363Orj) {
        SystemClock.elapsedRealtime();
        InterfaceC55924RsX interfaceC55924RsX = handlerC51363Orj.A01;
        AbstractC116205dI.A01(interfaceC55924RsX);
        interfaceC55924RsX.CCh(handlerC51363Orj.A05, handlerC51363Orj.A00);
        handlerC51363Orj.A02 = null;
        QZW qzw = handlerC51363Orj.A07;
        RYF ryf = qzw.A01;
        HandlerC51363Orj handlerC51363Orj2 = qzw.A00;
        AbstractC116205dI.A01(handlerC51363Orj2);
        ryf.execute(handlerC51363Orj2);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws Throwable {
        if (this.A06) {
            return;
        }
        int i = message.what;
        if (i != 1) {
            if (i == 4) {
                throw ((Throwable) message.obj);
            }
            QZW qzw = this.A07;
            qzw.A00 = null;
            SystemClock.elapsedRealtime();
            InterfaceC55924RsX interfaceC55924RsX = this.A01;
            AbstractC116205dI.A01(interfaceC55924RsX);
            if (this.A04) {
                interfaceC55924RsX.CC3(this.A05, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 2) {
                try {
                    interfaceC55924RsX.CC9(this.A05);
                    return;
                } catch (RuntimeException e) {
                    AbstractC116545dq.A05("LoadTask", AbstractC93724aA.A00(882), e);
                    qzw.A02 = new C52143Pcr(e);
                    return;
                }
            }
            if (i2 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.A02 = iOException;
            int i3 = this.A00 + 1;
            this.A00 = i3;
            C52501PoT c52501PoTCCG = interfaceC55924RsX.CCG(this.A05, iOException, i3);
            int i4 = c52501PoTCCG.A00;
            if (i4 == 3) {
                qzw.A02 = this.A02;
                return;
            }
            if (i4 == 2) {
                return;
            }
            if (i4 == 1) {
                this.A00 = 1;
            }
            long jA0F = c52501PoTCCG.A01;
            if (jA0F == -9223372036854775807L) {
                jA0F = AbstractC50866Og1.A0F(this.A00);
            }
            AbstractC116205dI.A06(AnonymousClass001.A1T(qzw.A00));
            qzw.A00 = this;
            if (jA0F > 0) {
                sendEmptyMessageDelayed(1, jA0F);
                return;
            }
        }
        A00(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        try {
            synchronized (this) {
                try {
                    z = this.A04;
                    this.A03 = Thread.currentThread();
                } finally {
                }
            }
            if (!z) {
                InterfaceC55840Rqn interfaceC55840Rqn = this.A05;
                AbstractC115865ce.A01(AbstractC10760Rg.A0Z("load:", AnonymousClass001.A0X(interfaceC55840Rqn)));
                try {
                    interfaceC55840Rqn.Bds();
                    AbstractC115865ce.A00();
                } catch (Throwable th) {
                    AbstractC115865ce.A00();
                    throw th;
                }
            }
            synchronized (this) {
                try {
                    this.A03 = null;
                    Thread.interrupted();
                } finally {
                }
            }
            if (this.A06) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.A06) {
                return;
            }
            AbstractC93734aB.A1I(this, e, 3);
        } catch (Error e2) {
            if (!this.A06) {
                AbstractC116545dq.A05("LoadTask", AbstractC93724aA.A00(880), e2);
                AbstractC93734aB.A1I(this, e2, 4);
            }
            throw e2;
        } catch (Exception e3) {
            if (this.A06) {
                return;
            }
            AbstractC116545dq.A05("LoadTask", AbstractC93724aA.A00(883), e3);
            AbstractC93734aB.A1I(this, new C52143Pcr(e3), 3);
        } catch (OutOfMemoryError e4) {
            if (this.A06) {
                return;
            }
            AbstractC116545dq.A05("LoadTask", AbstractC93724aA.A00(821), e4);
            AbstractC93734aB.A1I(this, new C52143Pcr(e4), 3);
        }
    }
}
