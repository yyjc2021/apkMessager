package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4cR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C94924cR {
    public C98874jg A00;
    public C98874jg A01;
    public C98874jg A02;
    public C98874jg A03;
    public C98874jg A04;
    public C98874jg A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final InterfaceC881148p A09;
    public final InterfaceC90324Jj A0A;
    public final InterfaceC90324Jj A0B;

    @NeverInline
    public C94924cR(InterfaceC881148p interfaceC881148p, InterfaceC90324Jj interfaceC90324Jj, InterfaceC90324Jj interfaceC90324Jj2, long j, long j2, long j3) {
        this.A09 = interfaceC881148p;
        this.A0B = interfaceC90324Jj;
        this.A0A = interfaceC90324Jj2;
        this.A08 = j;
        this.A06 = j2;
        this.A07 = j3;
    }

    public C98874jg A00(long j) {
        if (j == -3) {
            throw AnonymousClass001.A0L("got unset latency for event when scheduling upload!");
        }
        if (j == -2) {
            if (this.A09.AWW()) {
                C98874jg c98874jg = this.A01;
                if (c98874jg != null) {
                    return c98874jg;
                }
                C1MW c1mwAaw = this.A0A.Aaw();
                C98874jg c98874jg2 = new C98874jg(c1mwAaw.A03, c1mwAaw.A01);
                this.A01 = c98874jg2;
                return c98874jg2;
            }
            C98874jg c98874jg3 = this.A02;
            if (c98874jg3 != null) {
                return c98874jg3;
            }
            C1MW c1mwApS = this.A0A.ApS();
            C98874jg c98874jg4 = new C98874jg(c1mwApS.A03, c1mwApS.A01);
            this.A02 = c98874jg4;
            return c98874jg4;
        }
        if (j == -1) {
            if (this.A09.AWW()) {
                C98874jg c98874jg5 = this.A03;
                if (c98874jg5 != null) {
                    return c98874jg5;
                }
                C1MW c1mwAaw2 = this.A0B.Aaw();
                C98874jg c98874jg6 = new C98874jg(c1mwAaw2.A03, c1mwAaw2.A01);
                this.A03 = c98874jg6;
                return c98874jg6;
            }
            C98874jg c98874jg7 = this.A04;
            if (c98874jg7 != null) {
                return c98874jg7;
            }
            C1MW c1mwApS2 = this.A0B.ApS();
            C98874jg c98874jg8 = new C98874jg(c1mwApS2.A03, c1mwApS2.A01);
            this.A04 = c98874jg8;
            return c98874jg8;
        }
        if (j == -4) {
            C98874jg c98874jg9 = this.A05;
            if (c98874jg9 != null) {
                return c98874jg9;
            }
            long j2 = this.A08;
            C98874jg c98874jg10 = new C98874jg(j2, this.A07 * j2);
            this.A05 = c98874jg10;
            return c98874jg10;
        }
        if (j != -5) {
            return new C98874jg(j, this.A07 * j);
        }
        C98874jg c98874jg11 = this.A00;
        if (c98874jg11 != null) {
            return c98874jg11;
        }
        long j3 = this.A06;
        C98874jg c98874jg12 = new C98874jg(j3, this.A07 * j3);
        this.A00 = c98874jg12;
        return c98874jg12;
    }
}
