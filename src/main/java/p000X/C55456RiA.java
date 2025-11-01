package p000X;

import java.util.Arrays;

/* renamed from: X.RiA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55456RiA extends AbstractC55421Rhb implements C47R {
    public static final C55456RiA A00 = new C55456RiA();

    public C55456RiA() {
        super(C55090Ra3.A01);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        long[] jArr = ((C11840Vy) obj).A00;
        C24750yX.A0G(jArr, 0);
        return jArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        long[] jArr = ((C11840Vy) obj).A00;
        C24750yX.A0G(jArr, 0);
        C55444Rhy c55444Rhy = new C55444Rhy();
        c55444Rhy.A01 = jArr;
        int length = jArr.length;
        c55444Rhy.A00 = length;
        if (length < 10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, AbstractC55421Rhb.A00(length));
            C24750yX.A0C(jArrCopyOf);
            c55444Rhy.A01 = jArrCopyOf;
        }
        return c55444Rhy;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C55444Rhy c55444Rhy = (C55444Rhy) obj;
        AbstractC93754aD.A1K(interfaceC56098Rvo, c55444Rhy);
        long jAN3 = interfaceC56098Rvo.AMy(((AbstractC55421Rhb) this).A00, i).AN3();
        int iA00 = c55444Rhy.A00() + 1;
        long[] jArrCopyOf = c55444Rhy.A01;
        int length = jArrCopyOf.length;
        if (length < iA00) {
            int i2 = length * 2;
            if (iA00 < i2) {
                iA00 = i2;
            }
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, iA00);
            C24750yX.A0C(jArrCopyOf);
            c55444Rhy.A01 = jArrCopyOf;
        }
        int i3 = c55444Rhy.A00;
        c55444Rhy.A00 = i3 + 1;
        jArrCopyOf[i3] = jAN3;
    }
}
