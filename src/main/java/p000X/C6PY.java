package p000X;

/* renamed from: X.6PY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6PY implements Comparable {
    public int A00;
    public long A01;
    public Object A02;
    public final C6MZ A03;

    public C6PY(C6MZ c6mz) {
        this.A03 = c6mz;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C6PY c6py = (C6PY) obj;
        Object obj2 = this.A02;
        if ((obj2 == null) != (c6py.A02 == null)) {
            return obj2 != null ? -1 : 1;
        }
        if (obj2 == null) {
            return 0;
        }
        int i = this.A00 - c6py.A00;
        return i == 0 ? (this.A01 > c6py.A01 ? 1 : (this.A01 == c6py.A01 ? 0 : -1)) : i;
    }
}
