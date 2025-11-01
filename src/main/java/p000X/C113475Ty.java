package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.5Ty */
/* loaded from: classes4.dex */
public final class C113475Ty {
    public double A01;
    public double A03;
    public C865641e A04;
    public boolean A05;
    public final C113465Tw A0B;
    public final C5Tz A09 = new C5Tz();
    public final C5Tz A0A = new C5Tz();
    public final C5Tz A0C = new C5Tz();
    public boolean A06 = true;
    public double A02 = 1.0E-4d;
    public double A00 = 1.0E-4d;
    public final C5U0 A08 = new C5U0();
    public double A07 = 0.0d;

    public C113475Ty(C113465Tw c113465Tw) {
        this.A0B = c113465Tw;
    }

    private void A00(double d) {
        if (d > 0.064d) {
            d = 0.064d;
        }
        this.A07 += d;
    }

    @NeverInline
    public void A01() {
        this.A08.A01();
        C113465Tw c113465Tw = this.A0B;
        synchronized (c113465Tw) {
            c113465Tw.A02.remove(this);
            C113465Tw.A01(c113465Tw);
        }
    }

    public void A02() {
        C5Tz c5Tz = this.A09;
        double d = c5Tz.A00;
        this.A01 = d;
        this.A0C.A00 = d;
        c5Tz.A01 = 0.0d;
    }

    public final void A03() {
        A06(1.0d);
    }

    public final void A04() {
        A07(1.0d);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(double d) {
        double d2;
        boolean z;
        boolean zA0C = A0C();
        if (zA0C && this.A06) {
            return;
        }
        A00(d);
        C865641e c865641e = this.A04;
        double d3 = c865641e.A01;
        double d4 = c865641e.A00;
        C5Tz c5Tz = this.A09;
        double d5 = c5Tz.A00;
        double d6 = c5Tz.A01;
        C5Tz c5Tz2 = this.A0C;
        double d7 = c5Tz2.A00;
        double d8 = c5Tz2.A01;
        while (true) {
            d2 = this.A07;
            if (d2 < 0.001d) {
                break;
            }
            double d9 = d2 - 0.001d;
            this.A07 = d9;
            if (d9 < 0.001d) {
                C5Tz c5Tz3 = this.A0A;
                c5Tz3.A00 = d5;
                c5Tz3.A01 = d6;
            }
            double d10 = this.A01;
            double d11 = ((d10 - d7) * d3) - (d4 * d6);
            double d12 = d6 + (d11 * 0.001d * 0.5d);
            double d13 = ((d10 - (((d6 * 0.001d) * 0.5d) + d5)) * d3) - (d4 * d12);
            double d14 = d6 + (d13 * 0.001d * 0.5d);
            double d15 = ((d10 - (d5 + ((d12 * 0.001d) * 0.5d))) * d3) - (d4 * d14);
            d7 = d5 + (d14 * 0.001d);
            d8 = d6 + (d15 * 0.001d);
            d5 += (d6 + ((d12 + d14) * 2.0d) + d8) * 0.16666666666666666d * 0.001d;
            d6 += (d11 + ((d13 + d15) * 2.0d) + (((d10 - d7) * d3) - (d4 * d8))) * 0.16666666666666666d * 0.001d;
        }
        c5Tz2.A00 = d7;
        c5Tz2.A01 = d8;
        c5Tz.A00 = d5;
        c5Tz.A01 = d6;
        if (d2 > 0.0d) {
            double d16 = d2 / 0.001d;
            C5Tz c5Tz4 = this.A0A;
            double d17 = 1.0d - d16;
            d5 = (d5 * d16) + (c5Tz4.A00 * d17);
            c5Tz.A00 = d5;
            c5Tz.A01 = (d6 * d16) + (c5Tz4.A01 * d17);
        }
        boolean z2 = true;
        if (A0C()) {
            double d18 = this.A01;
            this.A03 = d18;
            c5Tz.A00 = d18;
            A08(0.0d);
            zA0C = true;
        } else if (this.A05) {
            double d19 = this.A03;
            double d20 = this.A01;
            if ((d19 < d20 && d5 > d20) || (d19 > d20 && d5 < d20)) {
            }
        }
        if (this.A06) {
            this.A06 = false;
            z = true;
        } else {
            z = false;
        }
        if (zA0C) {
            this.A06 = true;
        } else {
            z2 = false;
        }
        C4GG it = this.A08.A00().iterator();
        while (it.hasNext()) {
            InterfaceC164477mF interfaceC164477mF = (InterfaceC164477mF) it.next();
            if (z) {
                interfaceC164477mF.CVU(this);
            }
            interfaceC164477mF.CVa(this);
            if (z2) {
                interfaceC164477mF.CVW(this);
            }
        }
    }

    public void A06(double d) {
        this.A03 = d;
        this.A09.A00 = d;
        C4GG it = this.A08.A00().iterator();
        while (it.hasNext()) {
            ((InterfaceC164477mF) it.next()).CVa(this);
        }
    }

    public void A07(double d) {
        if (this.A01 == d && A0C()) {
            return;
        }
        this.A03 = this.A09.A00;
        this.A01 = d;
        this.A0B.A05(this);
        C4GG it = this.A08.A00().iterator();
        while (it.hasNext()) {
            ((InterfaceC164477mF) it.next()).CVX(this);
        }
    }

    public void A08(double d) {
        this.A09.A01 = d;
        if (d != 0.0d) {
            this.A0B.A05(this);
        }
    }

    public void A09(C865641e c865641e) {
        if (c865641e != null) {
            this.A04 = c865641e;
        } else {
            Preconditions.checkNotNull(c865641e);
            throw C0RU.createAndThrow();
        }
    }

    public void A0A(InterfaceC164477mF interfaceC164477mF) {
        if (interfaceC164477mF == null) {
            Preconditions.checkNotNull(interfaceC164477mF);
            throw C0RU.createAndThrow();
        }
        C5U0 c5u0 = this.A08;
        synchronized (c5u0) {
            if (interfaceC164477mF instanceof ArrayList) {
                throw new IllegalArgumentException();
            }
            Object obj = c5u0.A01;
            if (obj == null) {
                c5u0.A01 = interfaceC164477mF;
            } else if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                if (!arrayList.contains(interfaceC164477mF)) {
                    arrayList.add(interfaceC164477mF);
                }
            } else if (obj != interfaceC164477mF) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(obj);
                arrayList2.add(interfaceC164477mF);
                c5u0.A01 = arrayList2;
            }
            c5u0.A00 = null;
        }
    }

    public void A0B(InterfaceC164477mF interfaceC164477mF) {
        ArrayList arrayList;
        int iIndexOf;
        Preconditions.checkNotNull(interfaceC164477mF);
        C5U0 c5u0 = this.A08;
        synchronized (c5u0) {
            Object obj = c5u0.A01;
            if (obj != null) {
                if (obj == interfaceC164477mF) {
                    c5u0.A01 = null;
                    c5u0.A00 = null;
                } else if ((obj instanceof ArrayList) && (iIndexOf = (arrayList = (ArrayList) obj).indexOf(interfaceC164477mF)) != -1) {
                    arrayList.remove(iIndexOf);
                    c5u0.A00 = null;
                }
            }
        }
    }

    public boolean A0C() {
        C5Tz c5Tz = this.A09;
        return Math.abs(c5Tz.A01) <= this.A02 && Math.abs(this.A01 - c5Tz.A00) <= this.A00;
    }
}
