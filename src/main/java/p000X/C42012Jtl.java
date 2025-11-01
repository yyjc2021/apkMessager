package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: X.Jtl */
/* loaded from: classes8.dex */
public final class C42012Jtl {
    public static C42012Jtl A04;
    public C40195J4j A00;
    public C40195J4j A01;
    public final Object A03 = AnonymousClass001.A0S();
    public final Handler A02 = new Handler(Looper.getMainLooper(), new C42119Jvm(this, 3));

    public static C42012Jtl A00() {
        C42012Jtl c42012Jtl = A04;
        if (c42012Jtl != null) {
            return c42012Jtl;
        }
        C42012Jtl c42012Jtl2 = new C42012Jtl();
        A04 = c42012Jtl2;
        return c42012Jtl2;
    }

    public static void A01(C40195J4j c40195J4j, C42012Jtl c42012Jtl) {
        int i = c40195J4j.A00;
        if (i != -2) {
            if (i <= 0) {
                i = 2750;
                if (i == -1) {
                    i = 1500;
                }
            }
            Handler handler = c42012Jtl.A02;
            handler.removeCallbacksAndMessages(c40195J4j);
            handler.sendMessageDelayed(Message.obtain(handler, 0, c40195J4j), i);
        }
    }

    public static void A02(C42012Jtl c42012Jtl) {
        C40195J4j c40195J4j = c42012Jtl.A01;
        if (c40195J4j != null) {
            c42012Jtl.A00 = c40195J4j;
            c42012Jtl.A01 = null;
            InterfaceC44153Krx interfaceC44153Krx = (InterfaceC44153Krx) c40195J4j.A01.get();
            if (interfaceC44153Krx != null) {
                C18N.A1C(AbstractC41920Jrl.A0H, ((C42715KIn) interfaceC44153Krx).A00, 0);
            } else {
                c42012Jtl.A00 = null;
            }
        }
    }

    public static boolean A03(InterfaceC44153Krx interfaceC44153Krx, C42012Jtl c42012Jtl) {
        C40195J4j c40195J4j = c42012Jtl.A00;
        return (c40195J4j == null || interfaceC44153Krx == null || c40195J4j.A01.get() != interfaceC44153Krx) ? false : true;
    }

    public static boolean A04(C40195J4j c40195J4j, C42012Jtl c42012Jtl, int i) {
        InterfaceC44153Krx interfaceC44153Krx = (InterfaceC44153Krx) c40195J4j.A01.get();
        if (interfaceC44153Krx == null) {
            return false;
        }
        c42012Jtl.A02.removeCallbacksAndMessages(c40195J4j);
        Handler handler = AbstractC41920Jrl.A0H;
        handler.sendMessage(handler.obtainMessage(1, i, 0, ((C42715KIn) interfaceC44153Krx).A00));
        return true;
    }

    public void A05(InterfaceC44153Krx interfaceC44153Krx) {
        synchronized (this.A03) {
            if (A03(interfaceC44153Krx, this)) {
                C40195J4j c40195J4j = this.A00;
                if (!c40195J4j.A02) {
                    c40195J4j.A02 = true;
                    this.A02.removeCallbacksAndMessages(c40195J4j);
                }
            }
        }
    }

    public void A06(InterfaceC44153Krx interfaceC44153Krx) {
        synchronized (this.A03) {
            if (A03(interfaceC44153Krx, this)) {
                C40195J4j c40195J4j = this.A00;
                if (c40195J4j.A02) {
                    c40195J4j.A02 = false;
                    A01(c40195J4j, this);
                }
            }
        }
    }
}
