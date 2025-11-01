package p000X;

/* renamed from: X.8zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC191438zg implements InterfaceC22276Aiw {
    public C8C9 A00 = C8C9.A03;

    @Override // p000X.InterfaceC22276Aiw
    public float Cun(C185568o1 c185568o1) {
        int iOrdinal = this.A00.ordinal();
        if (iOrdinal == 1) {
            return c185568o1.A04;
        }
        if (iOrdinal == 0) {
            return c185568o1.A02;
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            return c185568o1.A03;
        }
        throw AnonymousClass001.A0L("Unsupported Volume Type");
    }
}
