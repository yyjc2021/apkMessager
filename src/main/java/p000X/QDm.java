package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QDm {
    public static final C55392Rh8 A00;
    public static final C55393Rh9 A01;
    public static final C55393Rh9 A02;
    public static final C55393Rh9 A03;
    public static final C55392Rh8 A04;
    public static final C55393Rh9 A05;

    static {
        RZZ rzz = new RZZ(new C0R7() { // from class: X.Rgx
            @Override // p000X.C0R7, p000X.AbstractC24230xQ
            public void A02(Object obj, Object obj2) {
                ((InterfaceC56005Ru9) obj).Czp((Integer) obj2);
            }

            @Override // p000X.C0R7, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((InterfaceC56005Ru9) obj).Arv();
            }
        });
        A01 = new C55393Rh9(null, rzz.A00.name, null, rzz, 23);
        RZZ rzz2 = new RZZ(new C0R7() { // from class: X.Rgz
            @Override // p000X.C0R7, p000X.AbstractC24230xQ
            public void A02(Object obj, Object obj2) {
                ((InterfaceC56005Ru9) obj).D1P((Integer) obj2);
            }

            @Override // p000X.C0R7, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((InterfaceC56005Ru9) obj).B0d();
            }
        });
        A02 = new C55393Rh9(null, rzz2.A00.name, null, rzz2, 59);
        RZZ rzz3 = new RZZ(new C0R7() { // from class: X.Rh0
            @Override // p000X.C0R7, p000X.AbstractC24230xQ
            public void A02(Object obj, Object obj2) {
                ((InterfaceC56005Ru9) obj).D4O((Integer) obj2);
            }

            @Override // p000X.C0R7, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((InterfaceC56005Ru9) obj).BCI();
            }
        });
        A03 = new C55393Rh9(0, rzz3.A00.name, null, rzz3, 59);
        RZZ rzz4 = new RZZ(new C0R7() { // from class: X.Rgw
            @Override // p000X.C0R7, p000X.AbstractC24230xQ
            public void A02(Object obj, Object obj2) {
                ((InterfaceC56005Ru9) obj).CzJ((RKE) obj2);
            }

            @Override // p000X.C0R7, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((InterfaceC56005Ru9) obj).Aph();
            }
        });
        RKE rke = new RKE();
        rke.A01 = 0;
        rke.A00 = 9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = new C55392Rh8(rke, rzz4.A00.name, rzz4);
        RZZ rzz5 = new RZZ(new C0R7() { // from class: X.Rgv
            @Override // p000X.C0R7, p000X.AbstractC24230xQ
            public void A02(Object obj, Object obj2) {
                ((InterfaceC56005Ru9) obj).Cw9((SUA) obj2);
            }

            @Override // p000X.C0R7, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((InterfaceC56005Ru9) obj).AYl();
            }
        });
        A04 = new C55392Rh8(null, rzz5.A00.name, rzz5);
        RZZ rzz6 = new RZZ(new C0R7() { // from class: X.Rgy
            @Override // p000X.C0R7, p000X.AbstractC24230xQ
            public void A02(Object obj, Object obj2) {
                ((InterfaceC56005Ru9) obj).Czq((Integer) obj2);
            }

            @Override // p000X.C0R7, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((InterfaceC56005Ru9) obj).Arw();
            }
        });
        A05 = new C55393Rh9(null, rzz6.A00.name, null, rzz6, 12);
    }
}
