package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.72Y */
/* loaded from: classes4.dex */
public final class C72Y implements InterfaceC21900AcK {
    public static volatile Integer A05;
    public final C46118Lqn A00;
    public final Integer A01;
    public final Set A02;
    public final boolean A03;
    public final boolean A04;

    public C72Y(D3N d3n) {
        this.A03 = d3n.A03;
        this.A04 = d3n.A04;
        this.A01 = d3n.A01;
        this.A00 = d3n.A00;
        this.A02 = Collections.unmodifiableSet(d3n.A02);
    }

    public Integer A00() {
        if (this.A02.contains("mode")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = C0RG.A00;
                }
            }
        }
        return A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C72Y) {
                C72Y c72y = (C72Y) obj;
                if (this.A03 != c72y.A03 || this.A04 != c72y.A04 || A00() != c72y.A00() || !C24750yX.areEqual(this.A00, c72y.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = C2N6.A02(C2N6.A05(this.A03), this.A04);
        Integer numA00 = A00();
        return C2N6.A04(this.A00, (iA02 * 31) + (numA00 == null ? -1 : numA00.intValue()));
    }
}
