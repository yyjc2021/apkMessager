package p000X;

import java.util.Iterator;
import java.util.concurrent.Future;

/* loaded from: classes7.dex */
public final class G5W {
    public long A00;
    public long A01;
    public C0SN A02;
    public C273418w A03;
    public C273418w A04;
    public C27X A05;
    public AbstractC882749i A06;
    public C46M A07;
    public Future A08;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.G5W) */
    public static final synchronized void A00(G5W g5w) {
        synchronized (g5w) {
            g5w.A00 = C273418w.A00(g5w.A03);
            Iterator it = g5w.A02.iterator();
            while (it.hasNext()) {
                G1D g1d = (G1D) it.next();
                C24750yX.A0F(g1d);
                C0M4 c0m4 = g1d.A01.A01.A00;
                if (!((C1CI) c0m4.get()).A0A()) {
                    ((C1CI) c0m4.get()).A06(new HBJ(g1d.A00));
                }
            }
        }
    }
}
