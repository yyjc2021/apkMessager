package p000X;

import java.io.IOException;
import java.net.Proxy;

/* loaded from: classes10.dex */
public final class QOG {
    public C53830Qgu A00;
    public RK6 A01;
    public QQ9 A02;
    public QSD A03;
    public InterfaceC55990Rtr A04;

    public static void A00(IOException iOException, QOG qog) {
        qog.A02.A01();
        C55484Rie c55484RieAHp = qog.A04.AHp();
        QOO qoo = c55484RieAHp.A0B;
        synchronized (qoo) {
            if (iOException instanceof C52148Pcz) {
                PfW pfW = ((C52148Pcz) iOException).errorCode;
                if (pfW == PfW.REFUSED_STREAM) {
                    int i = c55484RieAHp.A01 + 1;
                    c55484RieAHp.A01 = i;
                    if (i > 1) {
                        c55484RieAHp.A0F = true;
                        c55484RieAHp.A02++;
                    }
                } else if (pfW != PfW.CANCEL) {
                    c55484RieAHp.A0F = true;
                    c55484RieAHp.A02++;
                }
            } else if (c55484RieAHp.A0C == null || (iOException instanceof Pcs)) {
                c55484RieAHp.A0F = true;
                if (c55484RieAHp.A03 == 0) {
                    C52861Puh c52861Puh = c55484RieAHp.A0A;
                    Proxy proxy = c52861Puh.A01;
                    if (proxy.type() != Proxy.Type.DIRECT) {
                        C52883Pv5 c52883Pv5 = c52861Puh.A02;
                        c52883Pv5.A00.connectFailed(c52883Pv5.A09.A0B(), proxy.address(), iOException);
                    }
                    C53423QGq c53423QGq = qoo.A04;
                    synchronized (c53423QGq) {
                        c53423QGq.A00.add(c52861Puh);
                    }
                    c55484RieAHp.A02++;
                }
            }
        }
    }

    public QZ0 A01(boolean z) throws IOException {
        try {
            QZ0 qz0Cl1 = this.A04.Cl1(z);
            if (qz0Cl1 != null) {
                qz0Cl1.A0C = this;
            }
            return qz0Cl1;
        } catch (IOException e) {
            A00(e, this);
            throw e;
        }
    }
}
