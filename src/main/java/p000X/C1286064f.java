package p000X;

import java.util.Iterator;

/* renamed from: X.64f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1286064f extends AbstractC64232va implements InterfaceC75753dZ {
    public long A00;
    public final C1286164g A01;

    public C1286064f(C51902Rt c51902Rt) {
        this.A00 = Long.MIN_VALUE;
        C1286164g c1286164g = new C1286164g();
        this.A01 = c1286164g;
        if (c51902Rt != null) {
            c1286164g.A02 = c51902Rt;
        }
    }

    @Override // p000X.AbstractC64232va
    public float A03(long j) {
        boolean z;
        if (this.A00 == Long.MIN_VALUE) {
            this.A00 = j;
            float f = A02("initial").A00;
            float f2 = A02("end").A00;
            C1286164g c1286164g = this.A01;
            C1286264h c1286264h = c1286164g.A04;
            c1286264h.A00 = f;
            Iterator it = c1286164g.A07.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("onSpringUpdate");
            }
            double d = c1286264h.A00;
            c1286164g.A00 = d;
            c1286164g.A06.A00 = d;
            c1286264h.A01 = 0.0d;
            c1286164g.A00(f2);
            return f;
        }
        float f3 = A02("end").A00;
        C1286164g c1286164g2 = this.A01;
        c1286164g2.A00(f3);
        if (c1286164g2.A01()) {
            return f3;
        }
        double d2 = (j - this.A00) / 1.0E9d;
        boolean z2 = false;
        double d3 = c1286164g2.A01 + (d2 <= 0.064d ? d2 : 0.064d);
        c1286164g2.A01 = d3;
        C51902Rt c51902Rt = c1286164g2.A02;
        double d4 = c51902Rt.A01;
        double d5 = c51902Rt.A00;
        C1286264h c1286264h2 = c1286164g2.A04;
        double d6 = c1286264h2.A00;
        double d7 = c1286264h2.A01;
        C1286264h c1286264h3 = c1286164g2.A06;
        double d8 = c1286264h3.A00;
        double d9 = c1286264h3.A01;
        while (d3 >= 0.001d) {
            d3 -= 0.001d;
            c1286164g2.A01 = d3;
            if (d3 < 0.001d) {
                C1286264h c1286264h4 = c1286164g2.A05;
                c1286264h4.A00 = d6;
                c1286264h4.A01 = d7;
            }
            double d10 = c1286164g2.A00;
            double d11 = ((d10 - d8) * d4) - (d5 * d7);
            double d12 = d7 + (d11 * 0.001d * 0.5d);
            double d13 = ((d10 - (((d7 * 0.001d) * 0.5d) + d6)) * d4) - (d5 * d12);
            double d14 = d7 + (d13 * 0.001d * 0.5d);
            double d15 = ((d10 - (d6 + ((d12 * 0.001d) * 0.5d))) * d4) - (d5 * d14);
            d8 = d6 + (d14 * 0.001d);
            d9 = d7 + (d15 * 0.001d);
            d6 += (d7 + ((d12 + d14) * 2.0d) + d9) * 0.16666666666666666d * 0.001d;
            d7 += (d11 + ((d13 + d15) * 2.0d) + (((d10 - d8) * d4) - (d5 * d9))) * 0.16666666666666666d * 0.001d;
        }
        c1286264h3.A00 = d8;
        c1286264h3.A01 = d9;
        c1286264h2.A00 = d6;
        c1286264h2.A01 = d7;
        if (d3 > 0.0d) {
            double d16 = d3 / 0.001d;
            C1286264h c1286264h5 = c1286164g2.A05;
            double d17 = 1.0d - d16;
            d6 = (d6 * d16) + (c1286264h5.A00 * d17);
            c1286264h2.A00 = d6;
            d7 = (d7 * d16) + (c1286264h5.A01 * d17);
            c1286264h2.A01 = d7;
        }
        if (c1286164g2.A01()) {
            if (d4 > 0.0d) {
                c1286264h2.A00 = c1286164g2.A00;
            } else {
                c1286164g2.A00 = d6;
            }
            if (0.0d != d7) {
                c1286264h2.A01 = 0.0d;
            }
            z2 = true;
        }
        if (c1286164g2.A03) {
            c1286164g2.A03 = false;
            z = true;
        } else {
            z = false;
        }
        if (z2) {
            c1286164g2.A03 = true;
        }
        Iterator it2 = c1286164g2.A07.iterator();
        if (!it2.hasNext()) {
            this.A00 = j;
            return (float) c1286264h2.A00;
        }
        it2.next();
        if (z) {
            throw AnonymousClass001.A0R("onSpringActivate");
        }
        throw AnonymousClass001.A0R("onSpringUpdate");
    }

    @Override // p000X.InterfaceC75753dZ
    public boolean BXc() {
        return this.A01.A01();
    }

    public C1286064f() {
        this(null);
    }
}
