package p000X;

/* loaded from: classes10.dex */
public final class RKC implements Comparable {
    public int A00;
    public long A01;
    public C6MZ A02;
    public Object A03;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        RKC rkc = (RKC) obj;
        Object obj2 = this.A03;
        if (AnonymousClass001.A1T(obj2) != AnonymousClass001.A1T(rkc.A03)) {
            return obj2 != null ? -1 : 1;
        }
        if (obj2 == null) {
            return 0;
        }
        int i = this.A00 - rkc.A00;
        return i == 0 ? (this.A01 > rkc.A01 ? 1 : (this.A01 == rkc.A01 ? 0 : -1)) : i;
    }
}
