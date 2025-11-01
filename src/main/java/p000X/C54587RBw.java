package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: X.RBw */
/* loaded from: classes10.dex */
public final class C54587RBw implements InterfaceC56028RuZ {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public Context A04;
    public Uri A05;
    public C2D2 A06;
    public C53581QPn A07;
    public InterfaceC56003Ru7 A08;
    public QZ6 A09;
    public InterfaceC55826RqM A0A;
    public List A0B;
    public ExecutorService A0C;
    public long A0D;
    public long A0E;
    public boolean A0F;
    public volatile Future A0G;

    private final long A00(long j) throws ExecutionException, InterruptedException {
        Future future = this.A0G;
        if (future != null) {
            future.get();
        }
        List list = this.A0B;
        long jA07 = AnonymousClass001.A07(AbstractC12100Xa.A0W(list));
        C53581QPn c53581QPn = this.A07;
        List list2 = c53581QPn.A03;
        int size = (list2 != null ? list2.size() : 0) - 1;
        List list3 = c53581QPn.A03;
        int iA1B = AbstractC16250gj.A1B(Long.valueOf(j % (jA07 + AbstractC22355AkG.A04((list3 == null || list3.size() <= size) ? 0 : ((C52600Pq7) list3.get(size)).A00))), list, list.size());
        if (iA1B < 0) {
            iA1B = Math.max(0, (-iA1B) - 2);
        }
        if (iA1B != this.A00) {
            this.A00 = iA1B;
            this.A07.A01(iA1B);
        }
        return ECI.A08(this.A0B, iA1B);
    }

    private final void A01() throws ExecutionException, InterruptedException {
        int i = this.A01;
        int i2 = this.A00;
        if (i != i2) {
            this.A01 = i2;
            Future future = this.A0G;
            if (future != null) {
                future.get();
            }
            try {
                C2D2 c2d2A00 = this.A07.A00();
                this.A06 = c2d2A00;
                if (c2d2A00 != null) {
                    if (!this.A0F) {
                        this.A0F = true;
                    }
                    Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A00);
                    InterfaceC56003Ru7 interfaceC56003Ru7 = this.A08;
                    if (interfaceC56003Ru7 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    interfaceC56003Ru7.DHe(this.A02, bitmapA0C);
                }
            } finally {
                C2D2 c2d2 = this.A06;
                if (c2d2 != null) {
                    c2d2.close();
                }
                this.A06 = null;
            }
        }
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AFa() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AHT(int i) {
        this.A02 = i;
        QZ6 qz6 = this.A09;
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0O();
        }
        C53778Qax c53778QaxA07 = c54044Qmv.A07(PfR.A05, i);
        if (c53778QaxA07 != null) {
            List list = c53778QaxA07.A04;
            if (!AnonymousClass001.A0v(list).isEmpty()) {
                int i2 = ((C52891PvD) AnonymousClass001.A0v(list).get(0)).A00;
                this.A0E = AbstractC50864Ofz.A0e(list, 0).A02;
                this.A03 = QVD.A00(i2, this.A0E, qz6.A0E.A1s());
            }
        }
        this.A08 = this.A0A.AK3();
    }

    @Override // p000X.InterfaceC56028RuZ
    public long AMt() throws ExecutionException, InterruptedException {
        A01();
        C53581QPn c53581QPn = this.A07;
        boolean zA1S = AnonymousClass001.A1S(c53581QPn.A02);
        long j = this.A0D;
        if (zA1S) {
            int i = this.A00;
            List list = c53581QPn.A03;
            this.A0D = j + AbstractC22355AkG.A04((list == null || list.size() <= i) ? 0 : ((C52600Pq7) list.get(i)).A00);
            int i2 = this.A00 + 1;
            this.A00 = i2;
            List list2 = c53581QPn.A03;
            if (i2 >= (list2 != null ? list2.size() : 0)) {
                this.A00 = 0;
            }
            c53581QPn.A01(this.A00);
        } else {
            this.A0D = j + this.A03;
        }
        return this.A0D;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AMu(long j) throws ExecutionException, InterruptedException {
        A01();
        this.A0D = A00(j);
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ void AOP() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ void AQX() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public long Ahd() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC56028RuZ
    public Map AyQ() {
        return AnonymousClass001.A0w();
    }

    @Override // p000X.InterfaceC56028RuZ
    public long B1w() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ boolean BRA() {
        return true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ boolean BRQ(long j) {
        return true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public boolean BS2() {
        return true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void BUU() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public boolean BWP() {
        return false;
    }

    @Override // p000X.InterfaceC56028RuZ
    public long CuX(long j) {
        this.A0D = A00(j);
        return j;
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ void DI7(long j) {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void DJZ(C51764P1g c51764P1g) {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void DLR(long j) {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void cancel() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void release() {
        if (this.A0F) {
            this.A0F = false;
        }
        InterfaceC56003Ru7 interfaceC56003Ru7 = this.A08;
        if (interfaceC56003Ru7 != null) {
            interfaceC56003Ru7.AUb();
        }
        C2D2 c2d2 = this.A06;
        if (c2d2 != null) {
            c2d2.close();
        }
        C53581QPn c53581QPn = this.A07;
        c53581QPn.A01 = null;
        c53581QPn.A03 = null;
        C2D2 c2d22 = c53581QPn.A02;
        if (c2d22 != null) {
            c2d22.close();
        }
        c53581QPn.A02 = null;
        c53581QPn.A00 = 0;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void start() {
        this.A0G = this.A0C.submit(new RYD(this, 27));
    }
}
