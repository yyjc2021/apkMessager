package p000X;

import java.util.Arrays;

/* renamed from: X.Ri7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55453Ri7 extends AbstractC55421Rhb implements C47R {
    public static final C55453Ri7 A00 = new C55453Ri7();

    public C55453Ri7() {
        super(C55087Ra0.A00);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        short[] sArr = (short[]) obj;
        C24750yX.A0G(sArr, 0);
        return sArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        short[] sArr = (short[]) obj;
        C24750yX.A0G(sArr, 0);
        C55441Rhv c55441Rhv = new C55441Rhv();
        c55441Rhv.A01 = sArr;
        int length = sArr.length;
        c55441Rhv.A00 = length;
        if (length < 10) {
            short[] sArrCopyOf = Arrays.copyOf(sArr, AbstractC55421Rhb.A00(length));
            C24750yX.A0C(sArrCopyOf);
            c55441Rhv.A01 = sArrCopyOf;
        }
        return c55441Rhv;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C55441Rhv c55441Rhv = (C55441Rhv) obj;
        AbstractC93754aD.A1K(interfaceC56098Rvo, c55441Rhv);
        short sANB = interfaceC56098Rvo.ANB(((AbstractC55421Rhb) this).A00, i);
        int iA00 = c55441Rhv.A00() + 1;
        short[] sArrCopyOf = c55441Rhv.A01;
        int length = sArrCopyOf.length;
        if (length < iA00) {
            int i2 = length * 2;
            if (iA00 < i2) {
                iA00 = i2;
            }
            sArrCopyOf = Arrays.copyOf(sArrCopyOf, iA00);
            C24750yX.A0C(sArrCopyOf);
            c55441Rhv.A01 = sArrCopyOf;
        }
        int i3 = c55441Rhv.A00;
        c55441Rhv.A00 = i3 + 1;
        sArrCopyOf[i3] = sANB;
    }
}
