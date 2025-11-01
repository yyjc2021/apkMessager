package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.84f */
/* loaded from: classes5.dex */
public final class C1725884f extends C0JW implements InterfaceC118405he {
    public final String A00;
    public final long A01;

    @NeverInline
    public C1725884f(String str, long j) {
        this.A00 = str;
        this.A01 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1725884f) {
                C1725884f c1725884f = (C1725884f) obj;
                if (!C24750yX.areEqual(this.A00, c1725884f.A00) || this.A01 != c1725884f.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + C18O.A00(this.A01);
    }
}
