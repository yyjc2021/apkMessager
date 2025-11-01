package p000X;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class RJX implements Closeable {
    public static final ExecutorService A0N;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public String A09;
    public Socket A0A;
    public Map A0B;
    public Set A0C;
    public ExecutorService A0D;
    public ScheduledExecutorService A0E;
    public PlS A0F;
    public C55472RiS A0G;
    public RJU A0H;
    public InterfaceC56050Ruy A0I;
    public QPO A0J;
    public QPO A0K;
    public boolean A0L;
    public boolean A0M;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = AbstractC54088QoN.A07;
        A0N = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new RYM("OkHttp Http2Connection", true));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.RJX) */
    public static synchronized void A00(AbstractRunnableC54828ROu abstractRunnableC54828ROu, RJX rjx) {
        synchronized (rjx) {
            if (!rjx.A0M) {
                rjx.A0D.execute(abstractRunnableC54828ROu);
            }
        }
    }

    public static void A01(PfW pfW, RJX rjx) {
        RJU rju = rjx.A0H;
        synchronized (rju) {
            synchronized (rjx) {
                try {
                    if (!rjx.A0M) {
                        rjx.A0M = true;
                        int i = rjx.A00;
                        byte[] bArr = AbstractC54088QoN.A07;
                        try {
                            if (rju.A05) {
                                throw AnonymousClass001.A0H("closed");
                            }
                            if (pfW.httpCode == -1) {
                                String[] strArr = C53966Qk2.A01;
                                throw AnonymousClass001.A0L(String.format(Locale.US, "errorCode.httpCode == -1", new Object[0]));
                            }
                            RJU.A00(rju, (byte) 7, (byte) 0, 0, 8);
                            InterfaceC56220RyO interfaceC56220RyO = rju.A03;
                            interfaceC56220RyO.DMP(i);
                            interfaceC56220RyO.DMP(pfW.httpCode);
                            interfaceC56220RyO.flush();
                        } catch (Throwable th) {
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public synchronized C53781Qb3 A02(int i) {
        return (C53781Qb3) AbstractC93744aC.A0h(this.A0B, i);
    }

    public synchronized C53781Qb3 A03(int i) {
        C53781Qb3 c53781Qb3;
        c53781Qb3 = (C53781Qb3) this.A0B.remove(Integer.valueOf(i));
        notifyAll();
        return c53781Qb3;
    }

    public synchronized void A04(long j) {
        long j2 = this.A08 + j;
        this.A08 = j2;
        if (j2 >= this.A0J.A00() / 2) {
            try {
                this.A0E.execute(new C55475RiV(this, new Object[]{this.A09, 0}, 0, j2));
            } catch (RejectedExecutionException unused) {
            }
            this.A08 = 0L;
        }
    }

    public void A05(IOException iOException, PfW pfW, PfW pfW2) throws IOException {
        C53781Qb3[] c53781Qb3Arr;
        try {
            A01(pfW, this);
        } catch (IOException unused) {
        }
        synchronized (this) {
            Map map = this.A0B;
            if (map.isEmpty()) {
                c53781Qb3Arr = null;
            } else {
                c53781Qb3Arr = (C53781Qb3[]) map.values().toArray(new C53781Qb3[map.size()]);
                map.clear();
            }
        }
        if (c53781Qb3Arr != null) {
            for (C53781Qb3 c53781Qb3 : c53781Qb3Arr) {
                try {
                    c53781Qb3.A04(iOException, pfW2);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.A0H.close();
        } catch (IOException unused3) {
        }
        try {
            this.A0A.close();
        } catch (IOException unused4) {
        }
        this.A0E.shutdown();
        this.A0D.shutdown();
    }

    public void A06(PfW pfW, int i) {
        try {
            this.A0E.execute(new C55474RiU(pfW, this, new Object[]{this.A09, Integer.valueOf(i)}, i));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void A07(boolean z, int i, int i2) throws IOException {
        try {
            RJU rju = this.A0H;
            synchronized (rju) {
                if (rju.A05) {
                    throw AnonymousClass001.A0H("closed");
                }
                RJU.A00(rju, (byte) 6, z ? (byte) 1 : (byte) 0, 0, 8);
                InterfaceC56220RyO interfaceC56220RyO = rju.A03;
                interfaceC56220RyO.DMP(i);
                interfaceC56220RyO.DMP(i2);
                interfaceC56220RyO.flush();
            }
        } catch (IOException e) {
            PfW pfW = PfW.PROTOCOL_ERROR;
            A05(e, pfW, pfW);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        A05(null, PfW.NO_ERROR, PfW.CANCEL);
    }
}
