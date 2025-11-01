package p000X;

import android.content.Context;
import android.media.MediaFormat;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes10.dex */
public final class RC1 implements InterfaceC56009RuD {
    public Context A00;
    public MediaFormat A01;
    public C53733QZw A02;
    public InterfaceC56077RvR A03;
    public C53926Qj3 A04;
    public RBL A05;
    public QZ6 A06;
    public InterfaceC55826RqM A07;
    public ExecutorService A08;
    public volatile InterfaceC56014RuK A09;
    public volatile boolean A0A;
    public volatile boolean A0B;
    public volatile Future A0C;

    public static final void A00(RC1 rc1) {
        InterfaceC56014RuK interfaceC56014RuK = rc1.A09;
        if (interfaceC56014RuK != null) {
            MediaFormat mediaFormatB3l = interfaceC56014RuK.B3l();
            RBL rbl = rc1.A05;
            rbl.A08 = mediaFormatB3l;
            rbl.A00 = interfaceC56014RuK.B3s();
            C53926Qj3 c53926Qj3 = rc1.A04;
            c53926Qj3.A0U = true;
            c53926Qj3.A0H = mediaFormatB3l;
        }
    }

    @Override // p000X.InterfaceC56009RuD
    public void A5o(MediaEffect mediaEffect, String str, String str2, int i) {
        InterfaceC56014RuK interfaceC56014RuK = this.A09;
        if (interfaceC56014RuK == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56014RuK.A5n(mediaEffect, str, str2, i);
    }

    @Override // p000X.InterfaceC56009RuD
    public void AOV(String str) {
        InterfaceC56014RuK interfaceC56014RuK = this.A09;
        if (interfaceC56014RuK == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56014RuK.AOV(str);
    }

    @Override // p000X.InterfaceC56009RuD
    public void AP3(long j) {
        if (j >= 0) {
            InterfaceC56014RuK interfaceC56014RuK = this.A09;
            if (interfaceC56014RuK == null) {
                throw AnonymousClass001.A0O();
            }
            interfaceC56014RuK.AP3(j);
        }
    }

    @Override // p000X.InterfaceC56009RuD
    public void AQh(String str) {
        InterfaceC56014RuK interfaceC56014RuK = this.A09;
        if (interfaceC56014RuK == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56014RuK.AQh(str);
    }

    @Override // p000X.InterfaceC56009RuD
    public boolean BVw() throws ExecutionException, InterruptedException {
        Future future = this.A0C;
        if (future == null || !future.isDone()) {
            return false;
        }
        future.get();
        return true;
    }

    @Override // p000X.InterfaceC56009RuD
    public void Coc(MediaEffect mediaEffect, String str, String str2) {
        InterfaceC56014RuK interfaceC56014RuK = this.A09;
        if (interfaceC56014RuK == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56014RuK.Cob(mediaEffect, str, str2);
    }

    @Override // p000X.InterfaceC56009RuD
    public void Cpy(long j) {
        if (j >= 0) {
            InterfaceC56014RuK interfaceC56014RuK = this.A09;
            if (interfaceC56014RuK == null) {
                throw AnonymousClass001.A0O();
            }
            interfaceC56014RuK.Cpy(j);
        }
    }

    @Override // p000X.InterfaceC56009RuD
    public boolean DAr() {
        InterfaceC56014RuK interfaceC56014RuK = this.A09;
        if (interfaceC56014RuK == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56014RuK.DAq();
        return true;
    }

    @Override // p000X.InterfaceC56009RuD
    public void DBm(AbstractC52795PtV abstractC52795PtV, int i) throws C52313PkT {
        if (this.A0A && this.A06.A0E.A1R()) {
            return;
        }
        PfR pfR = PfR.A05;
        Future futureSubmit = this.A08.submit(new CallableC55034RXw(i, 1, QTB.A00(this.A00, this.A03, pfR, this.A06), abstractC52795PtV, this));
        C24750yX.A0C(futureSubmit);
        this.A0C = futureSubmit;
    }

    @Override // p000X.InterfaceC56009RuD
    public void DLJ() throws ExecutionException, InterruptedException {
        Future future = this.A0C;
        if (future != null) {
            future.get();
        }
    }

    @Override // p000X.InterfaceC56009RuD
    public void cancel() throws Throwable {
        this.A0A = true;
        Future future = this.A0C;
        if (future != null) {
            if (!future.isDone() && !this.A06.A0E.A1R()) {
                future.cancel(true);
            }
            try {
                future.get();
            } catch (Throwable unused) {
            }
        }
        release();
    }

    @Override // p000X.InterfaceC56009RuD
    public void flush() {
        InterfaceC56014RuK interfaceC56014RuK = this.A09;
        if (interfaceC56014RuK == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56014RuK.flush();
    }

    @Override // p000X.InterfaceC56009RuD
    public void release() throws Throwable {
        QZR qzr = new QZR();
        this.A0B = true;
        try {
            InterfaceC56014RuK interfaceC56014RuK = this.A09;
            if (interfaceC56014RuK != null) {
                interfaceC56014RuK.AUb();
            }
            this.A09 = null;
        } catch (Throwable th) {
            QZR.A00(qzr, th);
        }
        qzr.A02();
    }
}
