package p000X;

import java.util.Arrays;

/* renamed from: X.Ri1, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55447Ri1 extends AbstractC55421Rhb implements C47R {
    public static final C55447Ri1 A00 = new C55447Ri1();

    public C55447Ri1() {
        super(C55082RZv.A00);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        byte[] bArr = (byte[]) obj;
        C24750yX.A0G(bArr, 0);
        return bArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        byte[] bArr = (byte[]) obj;
        C24750yX.A0G(bArr, 0);
        C55435Rhp c55435Rhp = new C55435Rhp();
        c55435Rhp.A01 = bArr;
        int length = bArr.length;
        c55435Rhp.A00 = length;
        if (length < 10) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, AbstractC55421Rhb.A00(length));
            C24750yX.A0C(bArrCopyOf);
            c55435Rhp.A01 = bArrCopyOf;
        }
        return c55435Rhp;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C55435Rhp c55435Rhp = (C55435Rhp) obj;
        AbstractC93754aD.A1K(interfaceC56098Rvo, c55435Rhp);
        byte bAMk = interfaceC56098Rvo.AMk(((AbstractC55421Rhb) this).A00, i);
        int iA00 = c55435Rhp.A00() + 1;
        byte[] bArrCopyOf = c55435Rhp.A01;
        int length = bArrCopyOf.length;
        if (length < iA00) {
            int i2 = length * 2;
            if (iA00 < i2) {
                iA00 = i2;
            }
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, iA00);
            C24750yX.A0C(bArrCopyOf);
            c55435Rhp.A01 = bArrCopyOf;
        }
        int i3 = c55435Rhp.A00;
        c55435Rhp.A00 = i3 + 1;
        bArrCopyOf[i3] = bAMk;
    }
}
