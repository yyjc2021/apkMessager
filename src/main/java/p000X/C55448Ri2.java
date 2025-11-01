package p000X;

import java.util.Arrays;

/* renamed from: X.Ri2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55448Ri2 extends AbstractC55421Rhb implements C47R {
    public static final C55448Ri2 A00 = new C55448Ri2();

    public C55448Ri2() {
        super(C55083RZw.A00);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        char[] cArr = (char[]) obj;
        C24750yX.A0G(cArr, 0);
        return cArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        char[] cArr = (char[]) obj;
        C24750yX.A0G(cArr, 0);
        C55436Rhq c55436Rhq = new C55436Rhq();
        c55436Rhq.A01 = cArr;
        int length = cArr.length;
        c55436Rhq.A00 = length;
        if (length < 10) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, AbstractC55421Rhb.A00(length));
            C24750yX.A0C(cArrCopyOf);
            c55436Rhq.A01 = cArrCopyOf;
        }
        return c55436Rhq;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C55436Rhq c55436Rhq = (C55436Rhq) obj;
        AbstractC93754aD.A1K(interfaceC56098Rvo, c55436Rhq);
        char cAMm = interfaceC56098Rvo.AMm(((AbstractC55421Rhb) this).A00, i);
        int iA00 = c55436Rhq.A00() + 1;
        char[] cArrCopyOf = c55436Rhq.A01;
        int length = cArrCopyOf.length;
        if (length < iA00) {
            int i2 = length * 2;
            if (iA00 < i2) {
                iA00 = i2;
            }
            cArrCopyOf = Arrays.copyOf(cArrCopyOf, iA00);
            C24750yX.A0C(cArrCopyOf);
            c55436Rhq.A01 = cArrCopyOf;
        }
        int i3 = c55436Rhq.A00;
        c55436Rhq.A00 = i3 + 1;
        cArrCopyOf[i3] = cAMm;
    }
}
