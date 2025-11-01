package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.Timeline;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qpx */
/* loaded from: classes10.dex */
public final class C54134Qpx implements Handler.Callback {
    public Timeline A00;
    public InterfaceC56198Rxz A01;
    public InterfaceC55962RtK A02;
    public final RHR A03 = new RHR(this);
    public final /* synthetic */ QK7 A04;

    public C54134Qpx(QK7 qk7) {
        this.A04 = qk7;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            C6LV c6lv = (C6LV) message.obj;
            QK7 qk7 = this.A04;
            C53859QhW c53859QhW = QK7.A05;
            InterfaceC55962RtK interfaceC55962RtKAL2 = qk7.A04.AL2(c6lv);
            this.A02 = interfaceC55962RtKAL2;
            interfaceC55962RtKAL2.Cir(QQp.A03, this.A03);
            AbstractC50863Ofy.A1O(qk7.A01, 2);
            return true;
        }
        if (i == 2) {
            try {
                InterfaceC56198Rxz interfaceC56198Rxz = this.A01;
                if (interfaceC56198Rxz == null) {
                    InterfaceC55962RtK interfaceC55962RtK = this.A02;
                    AbstractC116205dI.A01(interfaceC55962RtK);
                    interfaceC55962RtK.Bjk();
                } else {
                    interfaceC56198Rxz.Bjj();
                }
                QK7 qk72 = this.A04;
                C53859QhW c53859QhW2 = QK7.A05;
                ((C6LR) qk72.A01).A00.sendEmptyMessageDelayed(2, 100L);
                return true;
            } catch (IOException e) {
                QK7 qk73 = this.A04;
                C53859QhW c53859QhW3 = QK7.A05;
                C54716RJx c54716RJx = qk73.A03.A00;
                synchronized (c54716RJx.A05) {
                    SettableFuture settableFuture = c54716RJx.A02;
                    AbstractC116205dI.A01(settableFuture);
                    settableFuture.setException(e);
                    qk73.A01.Bmx(4).A01();
                    return true;
                }
            }
        }
        if (i == 3) {
            InterfaceC56198Rxz interfaceC56198Rxz2 = this.A01;
            AbstractC116205dI.A01(interfaceC56198Rxz2);
            C52822Pu1 c52822Pu1 = new C52822Pu1();
            c52822Pu1.A02 = 0L;
            c52822Pu1.A00 = -3.4028235E38f;
            c52822Pu1.A01 = -9223372036854775807L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC56198Rxz2.AID(c52822Pu1);
            return true;
        }
        if (i != 4) {
            return false;
        }
        if (this.A01 != null) {
            InterfaceC55962RtK interfaceC55962RtK2 = this.A02;
            AbstractC116205dI.A01(interfaceC55962RtK2);
            interfaceC55962RtK2.Cn0(this.A01);
        }
        InterfaceC55962RtK interfaceC55962RtK3 = this.A02;
        if (interfaceC55962RtK3 != null) {
            interfaceC55962RtK3.Cn3(this.A03);
        }
        QK7 qk74 = this.A04;
        C53859QhW c53859QhW4 = QK7.A05;
        ((C6LR) qk74.A01).A00.removeCallbacksAndMessages(null);
        C53859QhW c53859QhW5 = QK7.A05;
        synchronized (c53859QhW5) {
            int i2 = c53859QhW5.A00 - 1;
            c53859QhW5.A00 = i2;
            if (i2 == 0) {
                HandlerThread handlerThread = c53859QhW5.A01;
                AbstractC116205dI.A01(handlerThread);
                handlerThread.quit();
                c53859QhW5.A01 = null;
                c53859QhW5.A02.clear();
            } else {
                C53859QhW.A00(c53859QhW5);
            }
        }
        return true;
    }
}
