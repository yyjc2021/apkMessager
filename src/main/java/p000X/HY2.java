package p000X;

/* loaded from: classes8.dex */
public final class HY2 implements InterfaceC44374Kvc {
    public static final HY2 A00 = new HY2();

    @Override // p000X.InterfaceC44374Kvc
    public /* bridge */ /* synthetic */ Object get() {
        ENX enx = ENX.A00;
        if (enx == null) {
            enx = new ENX();
            ENX.A00 = enx;
        }
        return new LG2(enx);
    }
}
