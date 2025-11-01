package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9HM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HM extends C0JW {
    public final long A00;
    public final String A01;

    @NeverInline
    public C9HM(String str, long j) {
        this.A01 = str;
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HM) {
                C9HM c9hm = (C9HM) obj;
                if (!C24750yX.areEqual(this.A01, c9hm.A01) || this.A00 != c9hm.A00) {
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
