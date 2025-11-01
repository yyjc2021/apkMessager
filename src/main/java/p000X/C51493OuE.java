package p000X;

/* renamed from: X.OuE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51493OuE extends C51494OuF implements Comparable {
    public long A00;

    public C51493OuE() {
        super(1);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C51493OuE c51493OuE = (C51493OuE) obj;
        boolean zA00 = A00(4);
        if (zA00 != c51493OuE.A00(4)) {
            return zA00 ? 1 : -1;
        }
        long j = ((C6KI) this).A00 - ((C6KI) c51493OuE).A00;
        if (j == 0) {
            j = this.A00 - c51493OuE.A00;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
