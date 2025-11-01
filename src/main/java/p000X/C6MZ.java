package p000X;

import android.os.Looper;
import androidx.media3.common.Timeline;

/* renamed from: X.6MZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6MZ {
    public int A00;
    public int A01;
    public long A02 = -9223372036854775807L;
    public Looper A03;
    public Object A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final Timeline A08;
    public final InterfaceC55597RlK A09;
    public final InterfaceC111315Jt A0A;
    public final InterfaceC161757hd A0B;

    public C6MZ(Looper looper, Timeline timeline, InterfaceC111315Jt interfaceC111315Jt, InterfaceC161757hd interfaceC161757hd, InterfaceC55597RlK interfaceC55597RlK, int i) {
        this.A0B = interfaceC161757hd;
        this.A09 = interfaceC55597RlK;
        this.A08 = timeline;
        this.A03 = looper;
        this.A0A = interfaceC111315Jt;
        this.A00 = i;
    }

    public static void A00(C6MZ c6mz, Object obj, int i) {
        c6mz.A02(i);
        c6mz.A03(obj);
        c6mz.A01();
    }

    public void A01() {
        boolean z = !this.A07;
        if (!z) {
            AbstractC116205dI.A06(z);
            throw C0RU.createAndThrow();
        }
        this.A07 = true;
        this.A0B.Cv9(this);
    }

    public void A02(int i) {
        boolean z = !this.A07;
        if (z) {
            this.A01 = i;
        } else {
            AbstractC116205dI.A06(z);
            throw C0RU.createAndThrow();
        }
    }

    public void A03(Object obj) {
        boolean z = !this.A07;
        if (z) {
            this.A04 = obj;
        } else {
            AbstractC116205dI.A06(z);
            throw C0RU.createAndThrow();
        }
    }

    public synchronized void A04(boolean z) {
        this.A05 = z | this.A05;
        this.A06 = true;
        notifyAll();
    }
}
