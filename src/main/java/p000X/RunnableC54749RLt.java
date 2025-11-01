package p000X;

import android.opengl.GLES20;
import java.util.List;

/* renamed from: X.RLt */
/* loaded from: classes10.dex */
public final class RunnableC54749RLt implements Runnable {
    public static final String __redex_internal_original_name = "BoomerangOutputFrameHandler$3";
    public final /* synthetic */ R3H A00;

    public RunnableC54749RLt(R3H r3h) {
        this.A00 = r3h;
    }

    @Override // java.lang.Runnable
    public void run() {
        R3H r3h;
        try {
            try {
                r3h = this.A00;
                List list = r3h.A0F;
                int size = list.size();
                long j = r3h.A08.A01;
                int size2 = ((list.size() * 2) - 2) * Math.max(3, (int) Math.ceil((3.0d * 1.0E9d) / (((size * 2) - 2) * j)));
                int i = size - 1;
                int i2 = -1;
                while (r3h.A01 == 3 && r3h.A03 < size2) {
                    QZg qZg = (QZg) list.get(i);
                    long j2 = r3h.A03 * j;
                    AbstractC51048OjA abstractC51048OjA = r3h.A0B;
                    if (qZg.A03 != null && abstractC51048OjA != null) {
                        GLES20.glViewport(0, 0, r3h.A02, r3h.A00);
                        InterfaceC22338Ajz interfaceC22338Ajz = r3h.A0C;
                        C8DF c8df = r3h.A0D;
                        c8df.A01(qZg.A03, null, r3h.A0H, null, j2);
                        interfaceC22338Ajz.C24(c8df, j2);
                        abstractC51048OjA.A04(j2);
                        abstractC51048OjA.A03();
                        r3h.A03++;
                    }
                    if (i == 0) {
                        i2 = 1;
                    } else if (i == i) {
                        i2 = -1;
                    }
                    i += i2;
                }
                GLES20.glFlush();
                R3H.A01(r3h, 4);
            } catch (C55182Rc2 e) {
                r3h = this.A00;
                R3H.A01(r3h, 0);
                r3h.A05.post(new RQE(this, e));
            }
            R3H.A00(r3h);
        } catch (Throwable th) {
            R3H.A00(this.A00);
            throw th;
        }
    }
}
