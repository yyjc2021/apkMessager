package p000X;

/* loaded from: classes8.dex */
public final class KQB implements Comparable {
    public long A00;

    public long A00() {
        long j = this.A00;
        long jNanoTime = System.nanoTime() - AbstractC41546JjO.A00;
        C06q c06q = C06q.A07;
        if ((1 | (j - 1)) != Long.MAX_VALUE) {
            return JI5.A00(c06q, jNanoTime, j);
        }
        return ((-((j < 0 ? C065606s.A02 : C065606s.A01) >> 1)) << 1) + (((int) r5) & 1);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        KQB kqb = (KQB) obj;
        C24750yX.A0G(kqb, 1);
        return C065606s.A03(AbstractC41546JjO.A00(this.A00, kqb.A00), 0L);
    }

    public boolean equals(Object obj) {
        return (obj instanceof KQB) && this.A00 == ((KQB) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0S("ValueTimeMark(reading=", ')', this.A00);
    }
}
