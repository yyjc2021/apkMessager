package p000X;

/* renamed from: X.32y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C672732y extends C0JW implements InterfaceC44357KvK {
    public long A00;
    public long A01;
    public long A02;

    @Override // p000X.InterfaceC44357KvK
    public long AZm() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C672732y) {
                C672732y c672732y = (C672732y) obj;
                if (this.A00 != c672732y.A00 || this.A02 != c672732y.A02 || this.A01 != c672732y.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        int iA01 = AnonymousClass002.A01(this.A02, ((int) (j ^ (j >>> 32))) * 31);
        long j2 = this.A01;
        return iA01 + ((int) (j2 ^ (j2 >>> 32)));
    }
}
