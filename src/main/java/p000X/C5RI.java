package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5RI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5RI extends C0JW implements InterfaceC44357KvK {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;

    @NeverInline
    public C5RI(long j, long j2, long j3, long j4) {
        this.A03 = j;
        this.A00 = j2;
        this.A02 = j3;
        this.A01 = j4;
    }

    @Override // p000X.InterfaceC44357KvK
    public long AZm() {
        return this.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5RI) {
                C5RI c5ri = (C5RI) obj;
                if (this.A03 != c5ri.A03 || this.A00 != c5ri.A00 || this.A02 != c5ri.A02 || this.A01 != c5ri.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A01, AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A00, AnonymousClass002.A00(this.A03))));
    }
}
