package p000X;

/* loaded from: classes10.dex */
public abstract class QDV {
    public static final C55393Rh9 A00;
    public static final C55393Rh9 A01;
    public static final C55393Rh9 A02;
    public static final C53419QGk A03;

    static {
        C53419QGk c53419QGk = new C53419QGk();
        A03 = c53419QGk;
        RZZ rzz = new RZZ(new C0R7() { // from class: X.Rgu
            @Override // p000X.C0R7, p000X.AbstractC24230xQ
            public void A02(Object obj, Object obj2) {
                ((InterfaceC55981Rth) obj).D5g((Integer) obj2);
            }

            @Override // p000X.C0R7, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((InterfaceC55981Rth) obj).BKQ();
            }
        });
        Integer numA10 = AbstractC93734aB.A10();
        A02 = new C55393Rh9(numA10, rzz.A00.name, c53419QGk, rzz, 18);
        RZZ rzz2 = new RZZ(new C0R7() { // from class: X.Rgr
            @Override // p000X.C0R7, p000X.AbstractC24230xQ
            public void A02(Object obj, Object obj2) {
                ((InterfaceC55981Rth) obj).D1Q((Integer) obj2);
            }

            @Override // p000X.C0R7, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((InterfaceC55981Rth) obj).B0e();
            }
        });
        A00 = new C55393Rh9(numA10, rzz2.A00.name, c53419QGk, rzz2, 59);
        RZZ rzz3 = new RZZ(new C0R7() { // from class: X.Rgs
            @Override // p000X.C0R7, p000X.AbstractC24230xQ
            public void A02(Object obj, Object obj2) {
                ((InterfaceC55981Rth) obj).D4P((Integer) obj2);
            }

            @Override // p000X.C0R7, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((InterfaceC55981Rth) obj).BCU();
            }
        });
        A01 = new C55393Rh9(numA10, rzz3.A00.name, c53419QGk, rzz3, 59);
    }
}
