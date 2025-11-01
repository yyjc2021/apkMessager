package p000X;

/* renamed from: X.BPv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23893BPv extends C0JW {
    public long A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23893BPv) {
                C23893BPv c23893BPv = (C23893BPv) obj;
                if (!C24750yX.areEqual(this.A01, c23893BPv.A01) || this.A00 != c23893BPv.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + C18O.A00(this.A00);
    }
}
