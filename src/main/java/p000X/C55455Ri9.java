package p000X;

import java.util.Arrays;

/* renamed from: X.Ri9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55455Ri9 extends AbstractC55421Rhb implements C47R {
    public static final C55455Ri9 A00 = new C55455Ri9();

    public C55455Ri9() {
        super(C55089Ra2.A01);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        int[] iArr = ((C10920Sc) obj).A00;
        C24750yX.A0G(iArr, 0);
        return iArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        int[] iArr = ((C10920Sc) obj).A00;
        C24750yX.A0G(iArr, 0);
        C55443Rhx c55443Rhx = new C55443Rhx();
        c55443Rhx.A01 = iArr;
        int length = iArr.length;
        c55443Rhx.A00 = length;
        if (length < 10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, AbstractC55421Rhb.A00(length));
            C24750yX.A0C(iArrCopyOf);
            c55443Rhx.A01 = iArrCopyOf;
        }
        return c55443Rhx;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C55443Rhx c55443Rhx = (C55443Rhx) obj;
        AbstractC93754aD.A1K(interfaceC56098Rvo, c55443Rhx);
        int iAMz = interfaceC56098Rvo.AMy(((AbstractC55421Rhb) this).A00, i).AMz();
        int iA00 = c55443Rhx.A00() + 1;
        int[] iArrCopyOf = c55443Rhx.A01;
        int length = iArrCopyOf.length;
        if (length < iA00) {
            int i2 = length * 2;
            if (iA00 < i2) {
                iA00 = i2;
            }
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iA00);
            C24750yX.A0C(iArrCopyOf);
            c55443Rhx.A01 = iArrCopyOf;
        }
        int i3 = c55443Rhx.A00;
        c55443Rhx.A00 = i3 + 1;
        iArrCopyOf[i3] = iAMz;
    }
}
