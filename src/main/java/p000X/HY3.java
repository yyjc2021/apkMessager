package p000X;

/* loaded from: classes8.dex */
public final class HY3 implements InterfaceC44374Kvc {
    public static final HY3 A00 = new HY3();

    @Override // p000X.InterfaceC44374Kvc
    public /* bridge */ /* synthetic */ Object get() {
        NJ7 nj7;
        synchronized (NJ7.class) {
            nj7 = NJ7.A00;
            if (nj7 == null) {
                nj7 = new NJ7();
                NJ7.A00 = nj7;
            }
        }
        return nj7;
    }
}
