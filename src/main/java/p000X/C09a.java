package p000X;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.09a */
/* loaded from: classes.dex */
public class C09a extends C23940wd {
    public static C09a A0K;
    public C0FH A0H = null;
    public C0FH A0B = null;
    public C0FI A0G = null;
    public C0FI A0A = null;
    public C0FI A09 = null;
    public C0FJ A08 = null;
    public C0FK A05 = null;
    public C0FL A07 = null;
    public C07760Cd A06 = null;
    public C0FM A0F = null;
    public C0FM A03 = null;
    public C0FN A0E = null;
    public C0FN A02 = null;
    public C0FN A01 = null;
    public C0FN A00 = null;
    public C0FO A0C = null;
    public C0FP A0D = null;
    public C10C A04 = null;
    public Map A0I = new HashMap();
    public final Map A0J = new HashMap();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.09a) */
    public static synchronized C0FH A02(C09a c09a) {
        C0FH c0fh;
        synchronized (c09a) {
            c0fh = c09a.A0H;
            if (c0fh == null) {
                c0fh = new C0FH(C23940wd.A0A, C23940wd.A09, C0RG.A01);
                c09a.A0H = c0fh;
            }
        }
        return c0fh;
    }

    public synchronized C0FO A09() {
        C0FO c0fo;
        c0fo = this.A0C;
        if (c0fo == null) {
            C0FK c0fk = this.A05;
            if (c0fk == null) {
                c0fk = new C0FK(C23940wd.A0A, C23940wd.A09);
                this.A05 = c0fk;
            }
            c0fo = new C0FO(c0fk, null, super.A05, super.A06);
            this.A0C = c0fo;
        }
        return c0fo;
    }

    public synchronized C0FP A0A() {
        C0FP c0fp;
        c0fp = this.A0D;
        if (c0fp == null) {
            C0FL c0fl = this.A07;
            if (c0fl == null) {
                c0fl = new C0FL(C23940wd.A0A, C23940wd.A09);
                this.A07 = c0fl;
            }
            c0fp = new C0FP(c0fl, null, super.A05, super.A06);
            this.A0D = c0fp;
        }
        return c0fp;
    }

    public synchronized C0FN A0B() {
        return A0C();
    }

    public synchronized C0FN A0C() {
        C0FN c0fn;
        c0fn = this.A0E;
        if (c0fn == null) {
            c0fn = new C0FN(A0G(), null, super.A05, super.A06);
            this.A0E = c0fn;
        }
        return c0fn;
    }

    public synchronized C0FM A0D() {
        return A0E();
    }

    public synchronized C0FM A0E() {
        C0FM c0fm;
        c0fm = this.A0F;
        if (c0fm == null) {
            c0fm = new C0FM(A02(this), null, super.A05, super.A06);
            this.A0F = c0fm;
        }
        return c0fm;
    }

    public synchronized C10C A0F(C061504w c061504w) {
        Map map;
        map = super.A07;
        if (!map.containsKey(c061504w)) {
            map.put(c061504w, new C10C(A08(c061504w), null, super.A05, super.A06));
        }
        return (C10C) map.get(c061504w);
    }

    public synchronized C0FI A0G() {
        C0FI c0fi;
        c0fi = this.A0G;
        if (c0fi == null) {
            WeakReference weakReference = C0FI.A00;
            c0fi = new C0FI(C23940wd.A0A, C23940wd.A09, false);
            this.A0G = c0fi;
        }
        return c0fi;
    }

    public static synchronized C09a A00() {
        return A01(null, null);
    }

    public static synchronized C09a A01(AnonymousClass119 anonymousClass119, Integer num) {
        if (A0K == null) {
            A0K = new C09a();
        }
        if (num != null) {
            C070309c c070309c = C23940wd.A0A;
            synchronized (c070309c) {
                try {
                    c070309c.A00 = num;
                } finally {
                }
            }
        }
        if (anonymousClass119 != null) {
            C09b c09b = C23940wd.A09;
            synchronized (c09b) {
                try {
                    c09b.A00 = anonymousClass119;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return A0K;
    }
}
