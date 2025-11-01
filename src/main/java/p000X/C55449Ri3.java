package p000X;

import java.util.Arrays;

/* renamed from: X.Ri3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55449Ri3 extends AbstractC55421Rhb implements C47R {
    public static final C55449Ri3 A00 = new C55449Ri3();

    public C55449Ri3() {
        super(C55084RZx.A00);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        double[] dArr = (double[]) obj;
        C24750yX.A0G(dArr, 0);
        return dArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        double[] dArr = (double[]) obj;
        C24750yX.A0G(dArr, 0);
        C55437Rhr c55437Rhr = new C55437Rhr();
        c55437Rhr.A01 = dArr;
        int length = dArr.length;
        c55437Rhr.A00 = length;
        if (length < 10) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, AbstractC55421Rhb.A00(length));
            C24750yX.A0C(dArrCopyOf);
            c55437Rhr.A01 = dArrCopyOf;
        }
        return c55437Rhr;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C55437Rhr c55437Rhr = (C55437Rhr) obj;
        AbstractC93754aD.A1K(interfaceC56098Rvo, c55437Rhr);
        double dAMo = interfaceC56098Rvo.AMo(((AbstractC55421Rhb) this).A00, i);
        int iA00 = c55437Rhr.A00() + 1;
        double[] dArrCopyOf = c55437Rhr.A01;
        int length = dArrCopyOf.length;
        if (length < iA00) {
            int i2 = length * 2;
            if (iA00 < i2) {
                iA00 = i2;
            }
            dArrCopyOf = Arrays.copyOf(dArrCopyOf, iA00);
            C24750yX.A0C(dArrCopyOf);
            c55437Rhr.A01 = dArrCopyOf;
        }
        int i3 = c55437Rhr.A00;
        c55437Rhr.A00 = i3 + 1;
        dArrCopyOf[i3] = dAMo;
    }
}
