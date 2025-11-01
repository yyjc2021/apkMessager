package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.2Yd */
/* loaded from: classes2.dex */
public final class C53032Yd {
    public static C53032Yd A06;
    public static C53032Yd A07;
    public static C53032Yd A08;
    public static C53032Yd A09;
    public static final Executor A0A;
    public static final Executor A0B;
    public static final ExecutorService A0C;
    public Exception A00;
    public boolean A01;
    public Object A02;
    public boolean A04;
    public final Object A05 = new Object();
    public List A03 = new ArrayList();

    static {
        C53812aV c53812aV = C53812aV.A03;
        A0C = c53812aV.A01;
        A0A = c53812aV.A00;
        A0B = C53822aW.A03.A00;
        A08 = new C53032Yd((Object) null);
        A09 = new C53032Yd((Object) true);
        A07 = new C53032Yd((Object) false);
        A06 = new C53032Yd(true);
    }

    public C53032Yd(Object obj) {
        A0B(obj);
    }

    public static C53032Yd A00(C64752wX c64752wX, InterfaceC75533dD interfaceC75533dD, C53032Yd c53032Yd, Executor executor) {
        boolean z;
        C54082b7 c54082b7 = new C54082b7();
        synchronized (c53032Yd.A05) {
            z = c53032Yd.A01;
            if (!z) {
                c53032Yd.A03.add(new C64682wQ(0, c64752wX, interfaceC75533dD, c53032Yd, c54082b7, executor));
            }
        }
        if (z) {
            try {
                executor.execute(new RunnableC36495HVo(c64752wX, interfaceC75533dD, c53032Yd, c54082b7));
            } catch (Exception e) {
                c54082b7.A01(new C74383b4("An exception was thrown by an Executor", e));
            }
        }
        return c54082b7.A00;
    }

    public static C53032Yd A01(InterfaceC75533dD interfaceC75533dD, C53032Yd c53032Yd, Executor executor) {
        boolean z;
        C54082b7 c54082b7 = new C54082b7();
        synchronized (c53032Yd.A05) {
            z = c53032Yd.A01;
            if (!z) {
                c53032Yd.A03.add(new C62492sJ(0, interfaceC75533dD, c53032Yd, c54082b7, executor));
            }
        }
        if (z) {
            try {
                executor.execute(new RunnableC54322bW(interfaceC75533dD, c53032Yd, c54082b7));
            } catch (Exception e) {
                c54082b7.A01(new C74383b4("An exception was thrown by an Executor", e));
            }
        }
        return c54082b7.A00;
    }

    @NeverInline
    public static C53032Yd A02(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? A09 : A07;
        }
        C54082b7 c54082b7 = new C54082b7();
        c54082b7.A02(obj);
        return c54082b7.A00;
    }

    public static C53032Yd A03(Callable callable, Executor executor) {
        C54082b7 c54082b7 = new C54082b7();
        try {
            executor.execute(new Runnable() { // from class: X.2b8
                public static final String __redex_internal_original_name = "Task$4";
                public final /* synthetic */ Callable A01;

                public RunnableC54092b8(Callable callable2) {
                    callable = callable2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        c54082b7.A02(callable.call());
                    } catch (CancellationException unused) {
                        c54082b7.A00();
                    } catch (Exception e) {
                        c54082b7.A01(e);
                    }
                }
            });
        } catch (Exception e) {
            c54082b7.A01(new C74383b4("An exception was thrown by an Executor", e));
        }
        return c54082b7.A00;
    }

    public static void A04(C53032Yd c53032Yd) {
        synchronized (c53032Yd.A05) {
            Iterator it = c53032Yd.A03.iterator();
            while (it.hasNext()) {
                try {
                    try {
                        ((InterfaceC75533dD) it.next()).DEs(c53032Yd);
                    } catch (RuntimeException e) {
                        throw e;
                    }
                } catch (Exception e2) {
                    throw AnonymousClass001.A0U(e2);
                }
            }
            c53032Yd.A03 = null;
        }
    }

    public C53032Yd A05(InterfaceC75533dD interfaceC75533dD) {
        return A01(interfaceC75533dD, this, A0A);
    }

    public Exception A06() {
        Exception exc;
        synchronized (this.A05) {
            exc = this.A00;
        }
        return exc;
    }

    public Object A07() {
        Object obj;
        synchronized (this.A05) {
            obj = this.A02;
        }
        return obj;
    }

    public boolean A08() {
        boolean z;
        synchronized (this.A05) {
            z = this.A04;
        }
        return z;
    }

    public boolean A09() {
        boolean z;
        synchronized (this.A05) {
            z = A06() != null;
        }
        return z;
    }

    public boolean A0A() {
        Object obj = this.A05;
        synchronized (obj) {
            if (this.A01) {
                return false;
            }
            this.A01 = true;
            this.A04 = true;
            obj.notifyAll();
            A04(this);
            return true;
        }
    }

    public boolean A0B(Object obj) {
        Object obj2 = this.A05;
        synchronized (obj2) {
            if (this.A01) {
                return false;
            }
            this.A01 = true;
            this.A02 = obj;
            obj2.notifyAll();
            A04(this);
            return true;
        }
    }

    public C53032Yd(boolean z) {
        A0A();
    }

    public C53032Yd() {
    }
}
