package p000X;

/* renamed from: X.3MA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3MA {
    public final /* synthetic */ C57452hn A04;
    public int A01 = 0;
    public boolean A03 = false;
    public int A00 = 0;
    public boolean A02 = false;

    public C3MA(C57452hn c57452hn) {
        this.A04 = c57452hn;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.3MA) */
    public static synchronized void A00(C3MA c3ma, int i) {
        synchronized (c3ma) {
            c3ma.A00 = i;
            c3ma.A02 = true;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.3MA) */
    public static synchronized void A01(C3MA c3ma, int i) {
        synchronized (c3ma) {
            c3ma.A01 = i;
            c3ma.A03 = true;
        }
    }
}
