package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.RhP */
/* loaded from: classes10.dex */
public final class C55409RhP extends J7D {
    public final Integer A00;
    public final Integer A01;
    public final InterfaceC44503Kxl A02;
    public final boolean A03;

    public C55409RhP(Integer num, Integer num2, String str, InterfaceC44503Kxl interfaceC44503Kxl, boolean z) {
        Integer num3 = C24750yX.areEqual(num, num2) ? num : null;
        super.A00 = num3;
        super.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = num;
        this.A00 = num2;
        this.A02 = interfaceC44503Kxl;
        this.A03 = z;
        if (num3 == null || new C066307b(1, 9).A00(num3.intValue())) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Invalid length for field ");
        sbA0k.append(super.A01);
        throw AnonymousClass002.A05(num3, ": ", sbA0k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0019  */
    @Override // p000X.J7D
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC44403Kw6 A00(CharSequence charSequence, Object obj, int i, int i2) {
        C55065RZe c55065RZe;
        C55065RZe c55065RZe2;
        Integer num = this.A00;
        if (num != null) {
            int i3 = i2 - i;
            int iIntValue = num.intValue();
            if (i3 > iIntValue) {
                C55063RZc c55063RZc = new C55063RZc();
                c55063RZc.A00 = iIntValue;
                c55065RZe2 = c55063RZc;
            } else {
                Integer num2 = this.A01;
                if (num2 != null) {
                    int i4 = i2 - i;
                    int iIntValue2 = num2.intValue();
                    if (i4 < iIntValue2) {
                        C55062RZb c55062RZb = new C55062RZb();
                        c55062RZb.A00 = iIntValue2;
                        c55065RZe2 = c55062RZb;
                    }
                }
                int iCharAt = 0;
                while (true) {
                    if (i < i2) {
                        iCharAt = (iCharAt * 10) + (charSequence.charAt(i) - '0');
                        if (iCharAt < 0) {
                            break;
                        }
                        i++;
                    } else {
                        Integer numValueOf = Integer.valueOf(iCharAt);
                        if (numValueOf != null) {
                            InterfaceC44503Kxl interfaceC44503Kxl = this.A02;
                            boolean z = this.A03;
                            int iIntValue3 = numValueOf.intValue();
                            if (z) {
                                iIntValue3 = -iIntValue3;
                            }
                            Object objDGB = interfaceC44503Kxl.DGB(obj, Integer.valueOf(iIntValue3));
                            if (objDGB == null) {
                                return null;
                            }
                            C55061RZa c55061RZa = new C55061RZa();
                            c55061RZa.A00 = objDGB;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c55061RZa;
                        }
                    }
                }
                c55065RZe = C55065RZe.A00;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c55065RZe = c55065RZe2;
        }
        return c55065RZe;
    }
}
