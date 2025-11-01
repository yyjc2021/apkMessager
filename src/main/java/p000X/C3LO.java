package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.3LO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3LO {
    public static C3LO A09;
    public static final Object A0A = AnonymousClass001.A0S();
    public int A00;
    public int A01;
    public int A02;
    public C3LO A03;
    public C94924cR A04;
    public boolean A05;
    public boolean A06;
    public C1UH[] A07;
    public C1UH[] A08;

    public static C3LO A00(C94924cR c94924cR, int i) {
        C3LO c3lo;
        synchronized (A0A) {
            c3lo = A09;
            if (c3lo != null) {
                A09 = c3lo.A03;
                c3lo.A03 = null;
            } else {
                c3lo = new C3LO();
                if (i <= 0) {
                    throw AbstractC10760Rg.A05("Invalid batch Size of ", " was given.", i);
                }
                c3lo.A07 = new C1UH[i];
                c3lo.A08 = new C1UH[i];
                c3lo.A02 = 0;
                c3lo.A01 = 0;
                c3lo.A06 = false;
                c3lo.A05 = false;
                c3lo.A00 = 0;
                c3lo.A03 = null;
                c3lo.A04 = c94924cR;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        return c3lo;
    }

    public void A01() {
        for (int i = 0; i < this.A02; i++) {
            C1UH c1uh = this.A07[i];
            if (c1uh != null) {
                c1uh.A07.A02();
            }
        }
        for (int i2 = 0; i2 < this.A01; i2++) {
            C1UH c1uh2 = this.A08[i2];
            if (c1uh2 != null) {
                c1uh2.A07.A02();
            }
        }
        this.A02 = 0;
        this.A01 = 0;
        this.A03 = null;
        this.A00 = 0;
        this.A06 = false;
        this.A05 = false;
        synchronized (A0A) {
            C3LO c3lo = A09;
            if (c3lo == null || 15 > c3lo.A00) {
                this.A03 = c3lo;
                this.A00 = c3lo != null ? 1 + c3lo.A00 : 1;
                A09 = this;
            }
        }
    }
}
