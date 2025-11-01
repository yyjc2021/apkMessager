package p000X;

import java.util.Arrays;

/* renamed from: X.Ri4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55450Ri4 extends AbstractC55421Rhb implements C47R {
    public static final C55450Ri4 A00 = new C55450Ri4();

    public C55450Ri4() {
        super(C55085RZy.A00);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        float[] fArr = (float[]) obj;
        C24750yX.A0G(fArr, 0);
        return fArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        float[] fArr = (float[]) obj;
        C24750yX.A0G(fArr, 0);
        C55438Rhs c55438Rhs = new C55438Rhs();
        c55438Rhs.A01 = fArr;
        int length = fArr.length;
        c55438Rhs.A00 = length;
        if (length < 10) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, AbstractC55421Rhb.A00(length));
            C24750yX.A0C(fArrCopyOf);
            c55438Rhs.A01 = fArrCopyOf;
        }
        return c55438Rhs;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C55438Rhs c55438Rhs = (C55438Rhs) obj;
        AbstractC93754aD.A1K(interfaceC56098Rvo, c55438Rhs);
        float fAMs = interfaceC56098Rvo.AMs(((AbstractC55421Rhb) this).A00, i);
        int iA00 = c55438Rhs.A00() + 1;
        float[] fArrCopyOf = c55438Rhs.A01;
        int length = fArrCopyOf.length;
        if (length < iA00) {
            int i2 = length * 2;
            if (iA00 < i2) {
                iA00 = i2;
            }
            fArrCopyOf = Arrays.copyOf(fArrCopyOf, iA00);
            C24750yX.A0C(fArrCopyOf);
            c55438Rhs.A01 = fArrCopyOf;
        }
        int i3 = c55438Rhs.A00;
        c55438Rhs.A00 = i3 + 1;
        fArrCopyOf[i3] = fAMs;
    }
}
