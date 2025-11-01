package p000X;

import android.content.Context;
import android.media.MediaCodec;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes10.dex */
public final class RC0 implements InterfaceC56009RuD {
    public Context A00;
    public MediaCodec.BufferInfo A01;
    public InterfaceC56077RvR A02;
    public C53926Qj3 A03;
    public InterfaceC55996Rty A04;
    public QGK A05;
    public QZ6 A06;
    public ByteBuffer A07;
    public ExecutorService A08;
    public AtomicReference A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public byte[] A0D;
    public volatile QGI A0E;
    public volatile boolean A0F;
    public volatile boolean A0G;
    public volatile Future A0H;

    @Override // p000X.InterfaceC56009RuD
    public void A5o(MediaEffect mediaEffect, String str, String str2, int i) {
    }

    @Override // p000X.InterfaceC56009RuD
    public void AOV(String str) {
    }

    @Override // p000X.InterfaceC56009RuD
    public void AP3(long j) {
    }

    @Override // p000X.InterfaceC56009RuD
    public void AQh(String str) {
    }

    @Override // p000X.InterfaceC56009RuD
    public boolean BVw() throws ExecutionException, InterruptedException {
        Future future = this.A0H;
        if (future == null || !future.isDone()) {
            return false;
        }
        Future future2 = this.A0H;
        if (future2 != null) {
            future2.get();
        }
        return true;
    }

    @Override // p000X.InterfaceC56009RuD
    public void Coc(MediaEffect mediaEffect, String str, String str2) {
    }

    @Override // p000X.InterfaceC56009RuD
    public void Cpy(long j) {
    }

    @Override // p000X.InterfaceC56009RuD
    public boolean DAr() throws MediaCodec.CryptoException {
        String str;
        QGI qgi = this.A0E;
        if (qgi == null) {
            str = "audioEncoder";
        } else {
            C53783Qb5 c53783Qb5 = qgi.A00;
            if (c53783Qb5 != null) {
                RB6 rb6A01 = c53783Qb5.A01(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                if (rb6A01 == null) {
                    return false;
                }
                rb6A01.Cwk(0, 0L, 4);
                QGI qgi2 = this.A0E;
                if (qgi2 != null) {
                    C53783Qb5 c53783Qb52 = qgi2.A00;
                    if (c53783Qb52 != null) {
                        c53783Qb52.A06(rb6A01);
                        return true;
                    }
                }
                str = "audioEncoder";
            }
            str = "encoderCodec";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56009RuD
    public void DBm(AbstractC52795PtV abstractC52795PtV, int i) throws C52313PkT {
        if (this.A0F && this.A06.A0E.A1R()) {
            return;
        }
        PfR pfR = PfR.A02;
        Future futureSubmit = this.A08.submit(new CallableC55034RXw(i, 0, QTB.A00(this.A00, this.A02, pfR, this.A06), abstractC52795PtV, this));
        C24750yX.A0C(futureSubmit);
        this.A0H = futureSubmit;
    }

    @Override // p000X.InterfaceC56009RuD
    public void DLJ() throws ExecutionException, InterruptedException {
        Future future = this.A0H;
        if (future != null) {
            future.get();
        }
    }

    @Override // p000X.InterfaceC56009RuD
    public void cancel() throws Throwable {
        Future future;
        this.A0F = true;
        if (this.A0H != null) {
            Future future2 = this.A0H;
            if ((future2 == null || !future2.isDone()) && !this.A06.A0E.A1R() && (future = this.A0H) != null) {
                future.cancel(true);
            }
            try {
                Future future3 = this.A0H;
                if (future3 != null) {
                    future3.get();
                }
            } catch (Throwable unused) {
            }
        }
        if (this.A06.A0E.A1V()) {
            return;
        }
        release();
    }

    @Override // p000X.InterfaceC56009RuD
    public void flush() {
        String str;
        QGI qgi = this.A0E;
        if (qgi == null) {
            str = "audioEncoder";
        } else {
            C53783Qb5 c53783Qb5 = qgi.A00;
            if (c53783Qb5 != null) {
                c53783Qb5.A03();
                return;
            }
            str = "encoderCodec";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56009RuD
    public void release() throws Throwable {
        QGI qgi;
        IllegalStateException illegalStateExceptionA00;
        QZR qzr = new QZR();
        this.A0G = true;
        try {
            qgi = this.A0E;
        } catch (Throwable th) {
            QZR.A00(qzr, th);
        }
        if (qgi == null) {
            C24750yX.A0O("audioEncoder");
        } else {
            QZR qzr2 = new QZR();
            C53783Qb5 c53783Qb5 = qgi.A00;
            if (c53783Qb5 == null) {
                C24750yX.A0O("encoderCodec");
            } else {
                try {
                    c53783Qb5.A05();
                    qzr2.A02();
                    qzr.A02();
                    return;
                } finally {
                    try {
                    } catch (Throwable th2) {
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }
}
