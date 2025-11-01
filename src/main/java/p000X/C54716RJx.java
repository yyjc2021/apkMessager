package p000X;

import android.os.HandlerThread;
import android.os.Looper;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RJx */
/* loaded from: classes10.dex */
public final class C54716RJx implements AutoCloseable {
    public C6LV A00;
    public InterfaceC111315Jt A01;
    public SettableFuture A02;
    public QK7 A03;
    public InterfaceC56092Rvh A04;
    public Object A05;
    public List A06;
    public boolean A07;

    public static void A00(C54716RJx c54716RJx) {
        Looper looper;
        if (c54716RJx.A02 == null) {
            c54716RJx.A02 = new SettableFuture();
            C53859QhW c53859QhW = QK7.A05;
            InterfaceC56092Rvh interfaceC56092Rvh = c54716RJx.A04;
            C6LV c6lv = c54716RJx.A00;
            InterfaceC111315Jt interfaceC111315Jt = c54716RJx.A01;
            C53409QGa c53409QGa = new C53409QGa(c54716RJx);
            C53410QGb c53410QGb = new C53410QGb(c54716RJx);
            QK7 qk7 = new QK7();
            qk7.A04 = interfaceC56092Rvh;
            qk7.A00 = c6lv;
            qk7.A02 = c53409QGa;
            qk7.A03 = c53410QGb;
            C53859QhW c53859QhW2 = QK7.A05;
            synchronized (c53859QhW2) {
                if (c53859QhW2.A01 == null) {
                    AbstractC116205dI.A06(AnonymousClass001.A1O(c53859QhW2.A00));
                    HandlerThread handlerThreadA0V = AbstractC50864Ofz.A0V("ExoPlayer:MetadataRetriever");
                    c53859QhW2.A01 = handlerThreadA0V;
                    handlerThreadA0V.start();
                }
                c53859QhW2.A00++;
                HandlerThread handlerThread = c53859QhW2.A01;
                AbstractC116205dI.A01(handlerThread);
                looper = handlerThread.getLooper();
            }
            qk7.A01 = interfaceC111315Jt.AKX(new C54134Qpx(qk7), looper);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c54716RJx.A03 = qk7;
            synchronized (c53859QhW2) {
                c53859QhW2.A02.addLast(qk7);
                C53859QhW.A00(c53859QhW2);
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.A05) {
            if (!this.A07) {
                this.A07 = true;
                C1E6.A04(this.A06).A00(new Runnable() { // from class: X.ROo
                    public static final String __redex_internal_original_name = "MetadataRetriever$$ExternalSyntheticLambda2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C54716RJx c54716RJx = this.A00;
                        synchronized (c54716RJx.A05) {
                            QK7 qk7 = c54716RJx.A03;
                            if (qk7 != null) {
                                qk7.A01.Bmx(4).A01();
                            }
                        }
                    }
                }, C1E5.A01);
            }
        }
    }
}
