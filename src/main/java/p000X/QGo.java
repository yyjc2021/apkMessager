package p000X;

import java.io.IOException;
import java.lang.ref.Reference;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QGo {
    public final QOO A00;

    public QGo() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        final QOO qoo = new QOO();
        qoo.A02 = new Runnable() { // from class: X.ROv
            public static final String __redex_internal_original_name = "RealConnectionPool$$ExternalSyntheticLambda0";

            /* JADX WARN: Code restructure failed: missing block: B:53:0x00d6, code lost:
            
                p000X.AbstractC54088QoN.A09(r8.A06);
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() throws IOException {
                long j;
                QOO qoo2 = qoo;
                while (true) {
                    long jNanoTime = System.nanoTime();
                    synchronized (qoo2) {
                        Deque<C55484Rie> deque = qoo2.A03;
                        C55484Rie c55484Rie = null;
                        long j2 = Long.MIN_VALUE;
                        int i = 0;
                        int i2 = 0;
                        for (C55484Rie c55484Rie2 : deque) {
                            List list = c55484Rie2.A07;
                            int i3 = 0;
                            while (true) {
                                if (i3 < list.size()) {
                                    Reference reference = (Reference) list.get(i3);
                                    if (reference.get() == null) {
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("A connection to ");
                                        sbA0k.append(c55484Rie2.A0A.A02.A09);
                                        String strA0e = AnonymousClass001.A0e(" was leaked. Did you forget to close a response body?", sbA0k);
                                        C53944QjW c53944QjW = C53944QjW.A01;
                                        Object obj = ((RcY) reference).A00;
                                        if (c53944QjW instanceof C55489Rij) {
                                            C55489Rij c55489Rij = (C55489Rij) c53944QjW;
                                            C52572Ppf c52572Ppf = c55489Rij.A05;
                                            if (obj != null) {
                                                try {
                                                    c52572Ppf.A02.invoke(obj, null);
                                                } catch (Exception unused) {
                                                }
                                            } else {
                                                c55489Rij.A03(strA0e, null, 5);
                                            }
                                        } else {
                                            if (obj == null) {
                                                strA0e = AbstractC10760Rg.A0Z(strA0e, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
                                            }
                                            c53944QjW.A03(strA0e, (Throwable) obj, 5);
                                        }
                                        list.remove(i3);
                                        c55484Rie2.A0F = true;
                                        if (list.isEmpty()) {
                                            c55484Rie2.A04 = jNanoTime - qoo2.A01;
                                            break;
                                        }
                                    } else {
                                        i3++;
                                    }
                                } else if (list.size() > 0) {
                                    i2++;
                                }
                            }
                            i++;
                            long j3 = jNanoTime - c55484Rie2.A04;
                            if (j3 > j2) {
                                c55484Rie = c55484Rie2;
                                j2 = j3;
                            }
                        }
                        j = qoo2.A01;
                        if (j2 >= j || i > qoo2.A00) {
                            deque.remove(c55484Rie);
                        } else if (i > 0) {
                            j -= j2;
                        } else if (i2 <= 0) {
                            qoo2.A05 = false;
                            return;
                        }
                    }
                    if (j == -1) {
                        return;
                    }
                    if (j > 0) {
                        long j4 = j / 1000000;
                        long j5 = j - (1000000 * j4);
                        synchronized (qoo2) {
                            try {
                                qoo2.wait(j4, (int) j5);
                            } catch (InterruptedException unused2) {
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        };
        qoo.A03 = AbstractC50863Ofy.A11();
        qoo.A04 = new C53423QGq();
        qoo.A00 = 5;
        qoo.A01 = timeUnit.toNanos(5L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = qoo;
    }
}
