package p000X;

import android.media.MediaFormat;
import java.util.concurrent.CountDownLatch;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A1H {
    public InterfaceC22012AeA A00;
    public InterfaceC22012AeA A01;
    public C52667PrK A02;
    public InterfaceC22229Ai7 A03;
    public InterfaceC22244AiO A04;
    public Integer A05;
    public String A06;
    public CountDownLatch A07;
    public boolean A08;
    public volatile boolean A09;
    public volatile boolean A0A;
    public volatile boolean A0B;
    public volatile boolean A0C;
    public volatile boolean A0D;

    public A1H(InterfaceC22012AeA interfaceC22012AeA, InterfaceC22012AeA interfaceC22012AeA2, InterfaceC22229Ai7 interfaceC22229Ai7, InterfaceC22244AiO interfaceC22244AiO, String str) {
        Integer num = C0RG.A0C;
        this.A03 = interfaceC22229Ai7;
        this.A02 = null;
        this.A04 = interfaceC22244AiO;
        this.A06 = str;
        this.A00 = interfaceC22012AeA;
        this.A01 = interfaceC22012AeA2;
        if (interfaceC22012AeA != null && interfaceC22012AeA2 != null) {
            this.A07 = new CountDownLatch(2);
        }
        this.A09 = false;
        this.A0C = false;
        this.A0D = false;
        this.A05 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.A1H) */
    public static synchronized void A00(A1H a1h) {
        InterfaceC22012AeA interfaceC22012AeA;
        InterfaceC22244AiO interfaceC22244AiO;
        MediaFormat mediaFormatB3m;
        MediaFormat mediaFormatB3m2;
        synchronized (a1h) {
            if (!a1h.A0A && !a1h.A0B && !a1h.A08) {
                InterfaceC22012AeA interfaceC22012AeA2 = a1h.A00;
                if ((interfaceC22012AeA2 == null || interfaceC22012AeA2.B3m() != null) && ((interfaceC22012AeA = a1h.A01) == null || interfaceC22012AeA.B3m() != null)) {
                    Integer num = a1h.A05;
                    if (num == null || num == C0RG.A0C) {
                        interfaceC22244AiO = a1h.A04;
                        interfaceC22244AiO.AHW(a1h.A06);
                    } else {
                        interfaceC22244AiO = a1h.A04;
                        interfaceC22244AiO.AHX(a1h.A06, num);
                    }
                    if (interfaceC22012AeA2 != null && (mediaFormatB3m2 = interfaceC22012AeA2.B3m()) != null) {
                        interfaceC22244AiO.CwS(mediaFormatB3m2);
                    }
                    if (interfaceC22012AeA != null && (mediaFormatB3m = interfaceC22012AeA.B3m()) != null) {
                        interfaceC22244AiO.D6N(mediaFormatB3m);
                    }
                    interfaceC22244AiO.D2J();
                    interfaceC22244AiO.start();
                    a1h.A0A = true;
                } else {
                    a1h.A0D = true;
                }
            }
        }
    }
}
