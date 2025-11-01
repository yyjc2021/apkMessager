package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.3LM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3LM {
    public static C3LM A05;
    public static final Object A06 = AnonymousClass001.A0S();
    public int A00;
    public int A01;
    public C3LM A02;
    public boolean A03;
    public C1UH[] A04;

    public static C3LM A00(int i) {
        C3LM c3lm;
        synchronized (A06) {
            c3lm = A05;
            if (c3lm != null) {
                A05 = c3lm.A02;
                c3lm.A02 = null;
            } else {
                c3lm = new C3LM();
                if (i <= 0) {
                    throw AbstractC10760Rg.A05("Invalid batch Size of ", " was given.", i);
                }
                c3lm.A04 = new C1UH[i];
                c3lm.A01 = 0;
                c3lm.A03 = false;
                c3lm.A00 = 0;
                c3lm.A02 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        return c3lm;
    }

    public void A01() {
        for (int i = 0; i < this.A01; i++) {
            C1UH c1uh = this.A04[i];
            if (c1uh != null) {
                c1uh.A07.A02();
            }
        }
        this.A01 = 0;
        this.A02 = null;
        this.A00 = 0;
        this.A03 = false;
        synchronized (A06) {
            C3LM c3lm = A05;
            if (c3lm == null || 15 > c3lm.A00) {
                this.A02 = c3lm;
                this.A00 = c3lm != null ? 1 + c3lm.A00 : 1;
                A05 = this;
            }
        }
    }
}
