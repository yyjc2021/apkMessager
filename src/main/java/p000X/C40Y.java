package p000X;

/* renamed from: X.40Y */
/* loaded from: classes3.dex */
public final class C40Y extends C40X {
    public static C40X A00;

    public static synchronized C40X A01() {
        C40X c40y;
        c40y = A00;
        if (c40y == null) {
            c40y = new C40Y();
            A00 = c40y;
        }
        return c40y;
    }
}
