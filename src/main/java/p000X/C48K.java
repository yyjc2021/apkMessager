package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* renamed from: X.48K */
/* loaded from: classes3.dex */
public abstract class C48K {
    public static final Queue A0A = new LinkedList();
    public int A00;
    public C1MJ A01;
    public C4AB A02;
    public boolean A03;
    public C1L9[] A04;
    public final int A05;
    public final Handler A06;
    public final C1L0 A07;
    public final List A08;
    public volatile boolean A09;

    public C48K(int i) {
        C1L0 c1l0;
        C1KS c1ksA00 = C1KS.A00();
        this.A08 = new ArrayList();
        this.A04 = new C1L9[0];
        this.A09 = false;
        this.A00 = 0;
        this.A03 = false;
        this.A05 = i > 0 ? i : 5000;
        synchronized (C1L0.class) {
            c1l0 = C1L0.A01;
            if (c1l0 == null) {
                Looper mainLooper = Looper.getMainLooper();
                C1KU c1ku = C1KU.A04;
                if (c1ku == null) {
                    c1ku = new C1KU(null);
                    C1KU.A04 = c1ku;
                }
                C1KS c1ksA002 = C1KS.A00();
                C1L2 c1l2 = C1L2.A01;
                if (c1l2 == null) {
                    c1l2 = new C1L2(c1ksA002);
                    C1L2.A01 = c1l2;
                }
                c1l0 = new C1L0(mainLooper, c1l2, c1ku);
                C1L0.A01 = c1l0;
            }
        }
        this.A07 = c1l0;
        this.A06 = c1l0.A00;
        this.A02 = c1ksA00;
        if (i <= 0) {
            String strA00 = C1M8.A00(A02());
            strA00 = "".equals(strA00) ? AnonymousClass001.A0X(this) : strA00;
            String strValueOf = String.valueOf(i);
            C1M9 c1m9 = new C1M9(null, 1, false);
            c1m9.A02("event", "init_with_invalid_param");
            c1m9.A02("booster", strA00);
            c1m9.A02("error", AbstractC10760Rg.A0k("timeout", ":", strValueOf));
            c1m9.A00(87);
            c1ksA00.Bfi(c1m9);
        }
    }

    private C1PZ A00(boolean z, boolean z2, boolean z3, boolean z4) {
        C1PZ c1pz;
        Queue queue = A0A;
        synchronized (queue) {
            c1pz = queue.isEmpty() ? null : (C1PZ) queue.remove();
        }
        if (c1pz == null) {
            c1pz = new C1PZ();
        }
        c1pz.A00 = this;
        c1pz.A04 = z;
        c1pz.A03 = z2;
        c1pz.A02 = z3;
        c1pz.A01.set(z4);
        return c1pz;
    }

    private void A01(boolean z, boolean z2, boolean z3) {
        if (this.A09) {
            this.A06.post(A00(z, z2, z3, false));
        }
    }

    public int A02() {
        return 1;
    }

    public synchronized int A03(Integer num, int i) {
        int i2;
        try {
            if (this.A03) {
                A01(true, true, false);
                i2 = 2;
            } else {
                i2 = 1;
                A01(true, true, true);
                this.A00++;
                try {
                    boolean zA06 = A06();
                    this.A03 = zA06;
                    if (zA06) {
                        C1L0 c1l0 = this.A07;
                        int i3 = this.A05;
                        int iIntValue = num != null ? num.intValue() : 0;
                        Handler handler = c1l0.A00;
                        Message messageObtain = Message.obtain(handler, 0);
                        messageObtain.obj = this;
                        messageObtain.arg1 = i;
                        messageObtain.arg2 = iIntValue;
                        handler.sendMessageDelayed(messageObtain, i3);
                    }
                    A01(true, false, this.A03);
                } catch (Throwable th) {
                    this.A06.post(A00(true, false, false, true));
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return i2;
    }

    public C1MA A04() {
        return null;
    }

    public void A05() {
        if (this instanceof C80263o1) {
            C80223nx c80223nx = ((C80263o1) this).A00;
            C80223nx.A03.A00(new Object[0], c80223nx.A00);
            return;
        }
        if (!(this instanceof C4QX)) {
            ((C4QY) this).A00.A02();
        } else {
            C4QX c4qx = (C4QX) this;
            c4qx.A00.A01(((AbstractC80253o0) c4qx).A00[0], -1);
        }
    }

    public boolean A06() {
        int iA01;
        if (this instanceof C80263o1) {
            C80263o1 c80263o1 = (C80263o1) this;
            C80223nx c80223nx = c80263o1.A00;
            int i = c80263o1.A05;
            iA01 = C80223nx.A02.A00(new Object[]{Integer.valueOf(i), ((AbstractC80253o0) c80263o1).A00}, c80223nx.A00);
        } else if (this instanceof C4QX) {
            C4QX c4qx = (C4QX) this;
            iA01 = c4qx.A00.A01(((AbstractC80253o0) c4qx).A00[0], c4qx.A05);
        } else {
            C4QY c4qy = (C4QY) this;
            iA01 = c4qy.A00.A01(c4qy.A05, ((AbstractC80253o0) c4qy).A00);
        }
        return iA01 >= 0;
    }

    public synchronized boolean A07(boolean z) {
        boolean z2;
        if (this.A03) {
            A01(false, true, z);
            A05();
            this.A07.A00.removeMessages(0, this);
            this.A03 = false;
            A01(false, false, z);
            z2 = true;
        } else {
            z2 = false;
        }
        return z2;
    }

    public C48K() {
        this(5000);
    }
}
