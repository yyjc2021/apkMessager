package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.4dY */
/* loaded from: classes4.dex */
public final class C95464dY {
    public long A00;
    public long A01;
    public C95454dX A02;
    public C194879Hc A03;
    public List A04;

    private final C194879Hc A00(C194879Hc c194879Hc) {
        if (c194879Hc == null) {
            return null;
        }
        long j = c194879Hc.A00;
        long j2 = c194879Hc.A02;
        if (j - j2 >= this.A01) {
            return new C194879Hc(1, c194879Hc.A03, c194879Hc.A01, j2, j);
        }
        return null;
    }

    public final synchronized List A01() {
        ArrayList arrayListA0g;
        arrayListA0g = AbstractC12100Xa.A0g(this.A04);
        C194879Hc c194879HcA00 = A00(this.A03);
        if (c194879HcA00 != null) {
            arrayListA0g.add(c194879HcA00);
        }
        return AbstractC12100Xa.A0m(arrayListA0g);
    }

    public final synchronized void A02(boolean z, boolean z2) {
        C95454dX c95454dX = this.A02;
        long jNow = c95454dX.A00.now() / 1000;
        long jNow2 = c95454dX.A01.now() / 1000;
        try {
            if (z) {
                C194879Hc c194879Hc = this.A03;
                C194879Hc c194879Hc2 = new C194879Hc(0, jNow, jNow2, jNow, jNow2);
                if (c194879Hc != null) {
                    if (jNow2 - c194879Hc.A00 <= this.A00) {
                        c194879Hc2 = new C194879Hc(0, c194879Hc.A03, c194879Hc.A02, jNow, jNow2);
                    } else {
                        C194879Hc c194879HcA00 = A00(c194879Hc);
                        if (c194879HcA00 != null) {
                            this.A04.add(c194879HcA00);
                        }
                    }
                }
                this.A03 = c194879Hc2;
            } else {
                C194879Hc c194879Hc3 = this.A03;
                this.A03 = null;
                if (c194879Hc3 != null) {
                    if (z2) {
                        c194879Hc3 = new C194879Hc(0, c194879Hc3.A03, c194879Hc3.A02, jNow, jNow2);
                    }
                    C194879Hc c194879HcA002 = A00(c194879Hc3);
                    if (c194879HcA002 != null) {
                        this.A04.add(c194879HcA002);
                    }
                }
            }
        } finally {
        }
    }
}
