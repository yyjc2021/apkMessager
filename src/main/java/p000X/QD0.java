package p000X;

/* loaded from: classes10.dex */
public abstract class QD0 {
    public static final RZA A00;
    public static final C55392Rh8 A01;

    static {
        RZZ rzz = new RZZ(new C0R7() { // from class: X.Rgq
            @Override // p000X.C0R7, p000X.AbstractC24230xQ
            public void A02(Object obj, Object obj2) {
                ((RZA) obj).A00 = (String) obj2;
            }

            @Override // p000X.C0R7, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((RZA) obj).A00;
            }
        });
        A01 = new C55392Rh8(null, rzz.A00.name, rzz);
        A00 = new RZA(null, null, null, null, null, 15);
    }
}
