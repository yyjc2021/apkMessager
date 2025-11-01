package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.RhN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55407RhN extends J7D {
    public int A00;
    public int A01;
    public InterfaceC44503Kxl A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.J7D
    public InterfaceC44403Kw6 A00(CharSequence charSequence, Object obj, int i, int i2) {
        C55063RZc c55063RZc;
        int i3 = i2 - i;
        int i4 = this.A01;
        if (i3 < i4) {
            C55062RZb c55062RZb = new C55062RZb();
            c55062RZb.A00 = i4;
            c55063RZc = c55062RZb;
        } else {
            int i5 = this.A00;
            if (i3 <= i5) {
                InterfaceC44503Kxl interfaceC44503Kxl = this.A02;
                int iCharAt = 0;
                while (i < i2) {
                    iCharAt = (iCharAt * 10) + (charSequence.charAt(i) - '0');
                    i++;
                }
                RKE rke = new RKE();
                rke.A01 = iCharAt;
                rke.A00 = i3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object objDGB = interfaceC44503Kxl.DGB(obj, rke);
                if (objDGB == null) {
                    return null;
                }
                C55061RZa c55061RZa = new C55061RZa();
                c55061RZa.A00 = objDGB;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c55061RZa;
            }
            C55063RZc c55063RZc2 = new C55063RZc();
            c55063RZc2.A00 = i5;
            c55063RZc = c55063RZc2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55063RZc;
    }
}
