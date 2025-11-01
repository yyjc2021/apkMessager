package p000X;

import java.util.Arrays;

/* renamed from: X.Ri0, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55446Ri0 extends AbstractC55421Rhb implements C47R {
    public static final C55446Ri0 A00 = new C55446Ri0();

    public C55446Ri0() {
        super(C55081RZu.A01);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        C24750yX.A0G(zArr, 0);
        return zArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        C24750yX.A0G(zArr, 0);
        C55434Rho c55434Rho = new C55434Rho();
        c55434Rho.A01 = zArr;
        int length = zArr.length;
        c55434Rho.A00 = length;
        if (length < 10) {
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, AbstractC55421Rhb.A00(length));
            C24750yX.A0C(zArrCopyOf);
            c55434Rho.A01 = zArrCopyOf;
        }
        return c55434Rho;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C55434Rho c55434Rho = (C55434Rho) obj;
        AbstractC93754aD.A1K(interfaceC56098Rvo, c55434Rho);
        boolean zAMi = interfaceC56098Rvo.AMi(((AbstractC55421Rhb) this).A00, i);
        int iA00 = c55434Rho.A00() + 1;
        boolean[] zArrCopyOf = c55434Rho.A01;
        int length = zArrCopyOf.length;
        if (length < iA00) {
            int i2 = length * 2;
            if (iA00 < i2) {
                iA00 = i2;
            }
            zArrCopyOf = Arrays.copyOf(zArrCopyOf, iA00);
            C24750yX.A0C(zArrCopyOf);
            c55434Rho.A01 = zArrCopyOf;
        }
        int i3 = c55434Rho.A00;
        c55434Rho.A00 = i3 + 1;
        zArrCopyOf[i3] = zAMi;
    }
}
