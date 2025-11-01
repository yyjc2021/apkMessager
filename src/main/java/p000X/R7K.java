package p000X;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R7K implements InterfaceC56153Rws {
    public C53855QhP A00;
    public final C52766Pt1 A02;
    public final C52870Puq A03;
    public final boolean A04;
    public final Context A05;
    public final QWL A06;
    public volatile int A07 = 0;
    public final P36 A01 = new P36();

    public R7K(Context context, QWL qwl, InterfaceC55936Rsn[] interfaceC55936RsnArr) {
        this.A05 = context.getApplicationContext();
        this.A06 = qwl;
        Boolean bool = (Boolean) qwl.A00.get(InterfaceC56153Rws.A00);
        this.A04 = bool != null ? bool.booleanValue() : false;
        C52766Pt1 c52766Pt1 = new C52766Pt1();
        c52766Pt1.A00 = AbstractC44812L6r.A1D();
        c52766Pt1.A02 = interfaceC55936RsnArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c52766Pt1;
        C52870Puq c52870Puq = new C52870Puq();
        c52870Puq.A01 = AbstractC44812L6r.A1D();
        c52870Puq.A02 = new HashMap(1);
        c52870Puq.A00 = AnonymousClass001.A0t();
        c52870Puq.A04 = interfaceC55936RsnArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c52870Puq;
        if (c52870Puq.A03) {
            return;
        }
        c52870Puq.A03 = true;
        for (InterfaceC55936Rsn interfaceC55936Rsn : interfaceC55936RsnArr) {
            interfaceC55936Rsn.Bdy(this, c52870Puq);
        }
        Iterator it = c52870Puq.A00.iterator();
        while (it.hasNext()) {
            AbstractC54465R6y abstractC54465R6y = (AbstractC54465R6y) ((InterfaceC55689Rmq) it.next());
            if (!abstractC54465R6y.A01) {
                abstractC54465R6y.A01 = true;
            }
        }
        ((InterfaceC56158Rwx) c52870Puq.A00(InterfaceC56158Rwx.A00)).Cx8(4);
    }

    private synchronized void A00() {
        A01();
        if (this.A07 == 1) {
            P36 p36 = this.A01;
            p36.init();
            p36.BTa();
            this.A07 = 2;
        }
    }

    private synchronized void A01() {
        if (this.A07 == 0) {
            C52766Pt1 c52766Pt1 = this.A02;
            P36 p36 = this.A01;
            if (!c52766Pt1.A01) {
                c52766Pt1.A01 = true;
                InterfaceC55936Rsn[] interfaceC55936RsnArr = c52766Pt1.A02;
                for (InterfaceC55936Rsn interfaceC55936Rsn : interfaceC55936RsnArr) {
                    interfaceC55936Rsn.Bdu(this, new QND(p36, c52766Pt1));
                }
                for (InterfaceC55936Rsn interfaceC55936Rsn2 : interfaceC55936RsnArr) {
                    interfaceC55936Rsn2.Bdv(this, new QNE(p36, c52766Pt1));
                }
                for (InterfaceC55936Rsn interfaceC55936Rsn3 : interfaceC55936RsnArr) {
                    interfaceC55936Rsn3.Bdw(this, new QNF(p36, c52766Pt1));
                }
                for (InterfaceC55936Rsn interfaceC55936Rsn4 : interfaceC55936RsnArr) {
                    interfaceC55936Rsn4.Bdx(this, new QNG(p36, c52766Pt1));
                }
            }
            this.A07 = 1;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.R7K) */
    public static synchronized void A02(R7K r7k) {
        synchronized (r7k) {
            if (r7k.A07 == 0) {
                if (r7k.A04) {
                    r7k.A00();
                } else {
                    r7k.A01();
                }
            }
        }
    }

    @Override // p000X.InterfaceC56153Rws
    public synchronized void AHj(C53855QhP c53855QhP) {
        C52870Puq c52870Puq = this.A03;
        Q6E q6e = InterfaceC56158Rwx.A00;
        ((InterfaceC56158Rwx) c52870Puq.A00(q6e)).C3h(28);
        ((InterfaceC56158Rwx) c52870Puq.A00(q6e)).BpH(28, "action", "connect");
        A00();
        if (this.A07 == 2) {
            this.A00 = c53855QhP;
            if (c53855QhP != null) {
                Q64 q64 = C53855QhP.A03;
                Map map = c53855QhP.A00;
                c52870Puq.A02((String) map.remove(q64), (String) map.remove(C53855QhP.A04), (String) map.remove(C53855QhP.A01));
            }
            P36 p36 = this.A01;
            p36.Ci2();
            p36.connect();
            this.A07 = 3;
        }
        ((InterfaceC56158Rwx) c52870Puq.A00(q6e)).C3d(28);
    }

    @Override // p000X.InterfaceC56103Rvt
    public InterfaceC56160Rwz AfJ(P3F p3f) {
        A02(this);
        return (InterfaceC56160Rwz) this.A02.A00(p3f);
    }

    @Override // p000X.InterfaceC56103Rvt
    public InterfaceC55689Rmq AfK(Q6E q6e) {
        return this.A03.A00(q6e);
    }

    @Override // p000X.InterfaceC56103Rvt
    public Object Afq(Q64 q64) {
        C53855QhP c53855QhP = this.A00;
        if (c53855QhP == null) {
            return null;
        }
        return c53855QhP.A00.get(q64);
    }

    @Override // p000X.InterfaceC56103Rvt
    public Object Afr(QSt qSt) {
        return this.A06.A00.get(qSt);
    }

    @Override // p000X.InterfaceC56103Rvt
    public boolean BVx(P3F p3f) {
        return this.A02.A00.containsKey(p3f);
    }

    @Override // p000X.InterfaceC56103Rvt
    public boolean BVy(Q6E q6e) {
        return this.A03.A01.containsKey(q6e);
    }

    @Override // p000X.InterfaceC56153Rws
    public synchronized void disconnect() {
        if (this.A07 == 3 || this.A07 == 4) {
            this.A07 = 2;
            this.A01.disconnect();
        }
        if (!this.A04) {
            release();
        }
    }

    @Override // p000X.InterfaceC56103Rvt
    public Context getContext() {
        return this.A05;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // p000X.InterfaceC56153Rws
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void release() {
        if (this.A07 != 3) {
            boolean z = this.A07 == 4;
            if (z) {
                this.A07 = 2;
                this.A01.disconnect();
            }
            if (this.A07 == 2) {
                this.A07 = 1;
                this.A01.release();
            }
            if (!this.A04 && this.A07 == 1) {
                this.A07 = 0;
                C52766Pt1 c52766Pt1 = this.A02;
                if (c52766Pt1.A01) {
                    c52766Pt1.A01 = false;
                    c52766Pt1.A00.clear();
                }
                this.A01.A00.clear();
            }
        }
    }
}
