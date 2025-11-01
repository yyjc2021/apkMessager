package p000X;

import java.util.Arrays;

/* renamed from: X.RiB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55457RiB extends AbstractC55421Rhb implements C47R {
    public static final C55457RiB A00 = new C55457RiB();

    public C55457RiB() {
        super(C55091Ra4.A01);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        short[] sArr = ((C13740cL) obj).A00;
        C24750yX.A0G(sArr, 0);
        return sArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        short[] sArr = ((C13740cL) obj).A00;
        C24750yX.A0G(sArr, 0);
        C55445Rhz c55445Rhz = new C55445Rhz();
        c55445Rhz.A01 = sArr;
        int length = sArr.length;
        c55445Rhz.A00 = length;
        if (length < 10) {
            short[] sArrCopyOf = Arrays.copyOf(sArr, AbstractC55421Rhb.A00(length));
            C24750yX.A0C(sArrCopyOf);
            c55445Rhz.A01 = sArrCopyOf;
        }
        return c55445Rhz;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C55445Rhz c55445Rhz = (C55445Rhz) obj;
        AbstractC93754aD.A1K(interfaceC56098Rvo, c55445Rhz);
        short sANA = interfaceC56098Rvo.AMy(((AbstractC55421Rhb) this).A00, i).ANA();
        int iA00 = c55445Rhz.A00() + 1;
        short[] sArrCopyOf = c55445Rhz.A01;
        int length = sArrCopyOf.length;
        if (length < iA00) {
            int i2 = length * 2;
            if (iA00 < i2) {
                iA00 = i2;
            }
            sArrCopyOf = Arrays.copyOf(sArrCopyOf, iA00);
            C24750yX.A0C(sArrCopyOf);
            c55445Rhz.A01 = sArrCopyOf;
        }
        int i3 = c55445Rhz.A00;
        c55445Rhz.A00 = i3 + 1;
        sArrCopyOf[i3] = sANA;
    }
}
