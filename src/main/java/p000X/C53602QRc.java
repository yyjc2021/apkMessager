package p000X;

import android.os.Handler;
import android.os.Looper;
import redex.C$StoreFenceHelper;

/* renamed from: X.QRc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53602QRc {
    public Handler A00;
    public Looper A01;
    public InterfaceC56030Ruc A02;
    public C50918Oh0 A03;
    public InterfaceC56175RxF A04;
    public final C50968Oho A05;

    public C53602QRc(C50968Oho c50968Oho) {
        this.A05 = c50968Oho;
    }

    public final C54524R9l A00() {
        C51840P5t c51840P5t;
        InterfaceC56030Ruc interfaceC56030Ruc = this.A02;
        if (interfaceC56030Ruc != null) {
            Looper looper = this.A01;
            c51840P5t = new C51840P5t();
            ((C54526R9n) c51840P5t).A00 = interfaceC56030Ruc;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51840P5t.A01 = interfaceC56030Ruc;
            c51840P5t.A00 = AbstractC50864Ofz.A0U(c51840P5t, looper);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c51840P5t = null;
        }
        C51839P5s c51839P5sA00 = C53821Qgk.A00(c51840P5t, this.A04);
        C50968Oho c50968Oho = this.A05;
        C50918Oh0 c50918Oh0 = this.A03;
        Handler handler = this.A00;
        C54524R9l c54524R9l = new C54524R9l();
        c54524R9l.A03 = c50968Oho;
        c54524R9l.A05 = c51839P5sA00;
        c54524R9l.A04 = c50918Oh0;
        c54524R9l.A00 = handler;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54524R9l;
    }

    public final void A01(Handler handler) {
        C24750yX.A0G(handler, 0);
        this.A00 = handler;
    }

    public final void A02(Looper looper, InterfaceC56030Ruc interfaceC56030Ruc) {
        C24750yX.A0G(interfaceC56030Ruc, 0);
        this.A02 = interfaceC56030Ruc;
        this.A01 = looper;
    }

    public final void A03(Looper looper, InterfaceC51007OiR interfaceC51007OiR) {
        P5w p5w = new P5w(looper, interfaceC51007OiR);
        ((P5x) p5w).A01 = interfaceC51007OiR;
        ((P5x) p5w).A00 = AbstractC50864Ofz.A0U(p5w, looper);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        p5w.A00 = AbstractC50864Ofz.A0U(p5w, looper);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = p5w;
        this.A03 = ((AbstractC54527R9o) p5w).A00;
    }
}
