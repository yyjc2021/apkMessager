package p000X;

/* loaded from: classes10.dex */
public final class RK8 implements Comparable {
    public int A00;
    public QL3 A01;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int i = this.A00;
        int i2 = ((RK8) obj).A00;
        if (i == i2) {
            return 0;
        }
        return i < i2 ? -1 : 1;
    }
}
