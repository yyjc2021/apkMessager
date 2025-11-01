package p000X;

import java.util.Arrays;

/* renamed from: X.Ri8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55454Ri8 extends AbstractC55421Rhb implements C47R {
    public static final C55454Ri8 A00 = new C55454Ri8();

    public C55454Ri8() {
        super(C55088Ra1.A01);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        byte[] bArr = ((C14720e4) obj).A00;
        C24750yX.A0G(bArr, 0);
        return bArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        byte[] bArr = ((C14720e4) obj).A00;
        C24750yX.A0G(bArr, 0);
        C55442Rhw c55442Rhw = new C55442Rhw();
        c55442Rhw.A01 = bArr;
        int length = bArr.length;
        c55442Rhw.A00 = length;
        if (length < 10) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, AbstractC55421Rhb.A00(length));
            C24750yX.A0C(bArrCopyOf);
            c55442Rhw.A01 = bArrCopyOf;
        }
        return c55442Rhw;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C55442Rhw c55442Rhw = (C55442Rhw) obj;
        AbstractC93754aD.A1K(interfaceC56098Rvo, c55442Rhw);
        byte bAMj = interfaceC56098Rvo.AMy(((AbstractC55421Rhb) this).A00, i).AMj();
        int iA00 = c55442Rhw.A00() + 1;
        byte[] bArrCopyOf = c55442Rhw.A01;
        int length = bArrCopyOf.length;
        if (length < iA00) {
            int i2 = length * 2;
            if (iA00 < i2) {
                iA00 = i2;
            }
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, iA00);
            C24750yX.A0C(bArrCopyOf);
            c55442Rhw.A01 = bArrCopyOf;
        }
        int i3 = c55442Rhw.A00;
        c55442Rhw.A00 = i3 + 1;
        bArrCopyOf[i3] = bAMj;
    }
}
