package p000X;

import android.opengl.GLES20;
import android.os.Handler;
import android.view.Surface;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class R3H implements InterfaceC22211Aho {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public Handler A05;
    public Handler A06;
    public Surface A07;
    public QHH A08;
    public QEO A09;
    public C8DN A0A;
    public AbstractC51048OjA A0B;
    public InterfaceC22338Ajz A0C;
    public C8DF A0D;
    public File A0E;
    public List A0F;
    public float[] A0G;
    public float[] A0H;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.R3H) */
    public static synchronized void A00(R3H r3h) {
        synchronized (r3h) {
            List list = r3h.A0F;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((QZg) it.next()).A01();
            }
            list.clear();
            AbstractC51048OjA abstractC51048OjA = r3h.A0B;
            if (abstractC51048OjA != null) {
                abstractC51048OjA.A02();
                r3h.A0B = null;
            }
            r3h.A0C.CYe();
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.R3H) */
    public static synchronized void A01(R3H r3h, int i) {
        synchronized (r3h) {
            int i2 = r3h.A01;
            if (i2 != i && i2 != 4 && i2 != 0) {
                r3h.A01 = i;
                if (i == 4) {
                    r3h.A05.post(new RunnableC54750RLu(r3h));
                }
            }
        }
    }

    @Override // p000X.InterfaceC22211Aho
    public void BTT(InterfaceC55638Rm1 interfaceC55638Rm1, InterfaceC55907Rs9 interfaceC55907Rs9, int i, int i2) {
        this.A0C.CYc(interfaceC55907Rs9);
        this.A02 = i;
        this.A00 = i2;
        this.A06.post(new RTB(this, interfaceC55638Rm1, interfaceC55907Rs9));
        this.A01 = 2;
    }

    @Override // p000X.InterfaceC22211Aho
    public void C6t(QZg qZg, long j) {
        List list = this.A0F;
        list.add(qZg);
        this.A04 = j;
        this.A05.post(new RunnableC54748RLs(this));
        if (list.size() >= 20) {
            GLES20.glFinish();
            if (this.A01 == 2) {
                A01(this, 3);
                this.A06.post(new RunnableC54749RLt(this));
            }
        }
    }

    @Override // p000X.InterfaceC22211Aho
    public void CZU(QPw qPw, float[] fArr, long j) {
    }

    @Override // p000X.InterfaceC22211Aho
    public boolean D7U(long j) {
        if (this.A01 == 2) {
            return this.A0F.size() < 20 && j - this.A04 >= this.A08.A00;
        }
        return false;
    }

    @Override // p000X.InterfaceC22211Aho
    public void release() {
        A01(this, 4);
        A00(this);
    }
}
