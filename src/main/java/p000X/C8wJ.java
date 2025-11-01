package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8wJ */
/* loaded from: classes5.dex */
public final class C8wJ extends C0JW {
    public final boolean A00;
    public final boolean A01;

    @NeverInline
    public C8wJ(boolean z, boolean z2) {
        this.A01 = z;
        this.A00 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8wJ) {
                C8wJ c8wJ = (C8wJ) obj;
                if (this.A01 != c8wJ.A01 || this.A00 != c8wJ.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A06(this.A01), this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A1B("BackgroundTrafficState(isMsysPaused=", ", isHttpPaused=", this.A01, this.A00);
    }

    public C8wJ() {
        this(false, false);
    }
}
