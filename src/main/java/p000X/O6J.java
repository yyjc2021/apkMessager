package p000X;

/* loaded from: classes9.dex */
public final class O6J implements Comparable {
    public int A00;
    public int A01;
    public String A02;
    public String A03;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        O6J o6j = (O6J) obj;
        C24750yX.A0G(o6j, 0);
        int i = this.A00 - o6j.A00;
        return i == 0 ? this.A01 - o6j.A01 : i;
    }
}
