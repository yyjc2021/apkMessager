package p000X;

/* loaded from: classes10.dex */
public final class RKA implements Comparable {
    public long A00;
    public byte[] A01;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return (this.A00 > ((RKA) obj).A00 ? 1 : (this.A00 == ((RKA) obj).A00 ? 0 : -1));
    }
}
