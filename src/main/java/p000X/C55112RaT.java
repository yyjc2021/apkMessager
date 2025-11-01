package p000X;

import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.RaT, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55112RaT implements InterfaceC55776RpC {
    public RK7 A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55776RpC
    public RJO BUO(C52797PtX c52797PtX) throws Throwable {
        C55117RaY c55117RaY;
        QON qon = c52797PtX.A06;
        QSD qsd = c52797PtX.A08;
        boolean z = !qon.A00.equals("GET");
        QOO qoo = qsd.A08;
        synchronized (qoo) {
            if (qsd.A0C) {
                throw AnonymousClass001.A0P("released");
            }
            if (qsd.A05 != null) {
                throw AnonymousClass001.A0P("cannot make a new request because the previous response is still open: please call response.close()");
            }
        }
        QQ9 qq9 = qsd.A06;
        RK7 rk7 = qsd.A02;
        try {
            C55484Rie c55484RieA00 = QQ9.A00(qq9, c52797PtX.A00, c52797PtX.A02, c52797PtX.A03, rk7.A0M, z);
            RJX rjx = c55484RieA00.A0C;
            if (rjx != null) {
                C55116RaX c55116RaX = new C55116RaX();
                c55116RaX.A01 = c55484RieA00;
                c55116RaX.A02 = c52797PtX;
                c55116RaX.A03 = rjx;
                List list = rk7.A07;
                PhG phG = PhG.H2_PRIOR_KNOWLEDGE;
                if (!list.contains(phG)) {
                    phG = PhG.HTTP_2;
                }
                c55116RaX.A00 = phG;
                c55117RaY = c55116RaX;
            } else {
                Socket socket = c55484RieA00.A06;
                int i = c52797PtX.A02;
                socket.setSoTimeout(i);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                c55484RieA00.A0E.DEx().A04(timeUnit, i);
                c55484RieA00.A0D.DEx().A04(timeUnit, c52797PtX.A03);
                InterfaceC56221RyP interfaceC56221RyP = c55484RieA00.A0E;
                InterfaceC56220RyO interfaceC56220RyO = c55484RieA00.A0D;
                C55117RaY c55117RaY2 = new C55117RaY();
                c55117RaY2.A00 = 0;
                c55117RaY2.A01 = 262144L;
                c55117RaY2.A03 = rk7;
                c55117RaY2.A04 = c55484RieA00;
                c55117RaY2.A06 = interfaceC56221RyP;
                c55117RaY2.A05 = interfaceC56220RyO;
                c55117RaY = c55117RaY2;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            RK6 rk6 = qsd.A03;
            C53830Qgu c53830Qgu = qsd.A01;
            QQ9 qq92 = qsd.A06;
            QOG qog = new QOG();
            qog.A03 = qsd;
            qog.A01 = rk6;
            qog.A00 = c53830Qgu;
            qog.A02 = qq92;
            qog.A04 = c55117RaY;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            synchronized (qoo) {
                qsd.A05 = qog;
                qsd.A0A = false;
                qsd.A0B = false;
            }
            return c52797PtX.A00(qon, qog, qsd);
        } catch (C55176Rbp e) {
            qq9.A01();
            throw e;
        } catch (IOException e2) {
            qq9.A01();
            C55176Rbp c55176Rbp = new C55176Rbp(e2);
            c55176Rbp.firstException = e2;
            c55176Rbp.lastException = e2;
            throw c55176Rbp;
        }
    }
}
