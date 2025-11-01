package p000X;

import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RK6 implements Cloneable {
    public RK7 A00;
    public QON A01;
    public QSD A02;
    public boolean A03;
    public boolean A04;

    public static RK6 A00(RK7 rk7, QON qon, boolean z) {
        RK6 rk6 = new RK6();
        rk6.A00 = rk7;
        rk6.A01 = qon;
        rk6.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        QSD qsd = new QSD();
        C55492Rim c55492Rim = new C55492Rim(qsd);
        qsd.A09 = c55492Rim;
        qsd.A02 = rk7;
        qsd.A08 = rk7.A0E.A00;
        qsd.A03 = rk6;
        qsd.A01 = rk7.A0I.A00;
        c55492Rim.A04(TimeUnit.MILLISECONDS, 0L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        rk6.A02 = qsd;
        return rk6;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return A00(this.A00, this.A01, this.A04);
    }
}
