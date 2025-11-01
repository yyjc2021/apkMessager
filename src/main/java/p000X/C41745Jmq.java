package p000X;

/* renamed from: X.Jmq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41745Jmq {
    public final boolean A00;
    public final boolean A01;

    public C41745Jmq(boolean z, boolean z2) {
        this.A01 = z;
        this.A00 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41745Jmq) {
                C41745Jmq c41745Jmq = (C41745Jmq) obj;
                if (this.A01 != c41745Jmq.A01 || this.A00 != c41745Jmq.A00) {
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
        return AbstractC10760Rg.A1B("InputComposerState(isVisible=", ", isDisabled=", this.A01, this.A00);
    }

    public C41745Jmq() {
        this(true, true);
    }
}
