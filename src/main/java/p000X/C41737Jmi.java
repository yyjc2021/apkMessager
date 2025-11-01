package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Jmi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41737Jmi {
    public final boolean A00;
    public final boolean A01;

    @NeverInline
    public C41737Jmi(boolean z, boolean z2) {
        this.A00 = z;
        this.A01 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41737Jmi) {
                C41737Jmi c41737Jmi = (C41737Jmi) obj;
                if (this.A00 != c41737Jmi.A00 || this.A01 != c41737Jmi.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A06(this.A00), this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A1B("Options(isTerminal=", ", mayChangeTopScreen=", this.A00, this.A01);
    }

    public C41737Jmi() {
        this(false, true);
    }
}
