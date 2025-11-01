package p000X;

import java.util.Arrays;

/* renamed from: X.Ri6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55452Ri6 extends AbstractC55421Rhb implements C47R {
    public static final C55452Ri6 A00 = new C55452Ri6();

    public C55452Ri6() {
        super(C5IY.A01);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        long[] jArr = (long[]) obj;
        C24750yX.A0G(jArr, 0);
        return jArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        long[] jArr = (long[]) obj;
        C24750yX.A0G(jArr, 0);
        C55440Rhu c55440Rhu = new C55440Rhu();
        c55440Rhu.A01 = jArr;
        int length = jArr.length;
        c55440Rhu.A00 = length;
        if (length < 10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, AbstractC55421Rhb.A00(length));
            C24750yX.A0C(jArrCopyOf);
            c55440Rhu.A01 = jArrCopyOf;
        }
        return c55440Rhu;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C55440Rhu c55440Rhu = (C55440Rhu) obj;
        AbstractC93754aD.A1K(interfaceC56098Rvo, c55440Rhu);
        long jAN4 = interfaceC56098Rvo.AN4(((AbstractC55421Rhb) this).A00, i);
        int iA00 = c55440Rhu.A00() + 1;
        long[] jArrCopyOf = c55440Rhu.A01;
        int length = jArrCopyOf.length;
        if (length < iA00) {
            int i2 = length * 2;
            if (iA00 < i2) {
                iA00 = i2;
            }
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, iA00);
            C24750yX.A0C(jArrCopyOf);
            c55440Rhu.A01 = jArrCopyOf;
        }
        int i3 = c55440Rhu.A00;
        c55440Rhu.A00 = i3 + 1;
        jArrCopyOf[i3] = jAN4;
    }
}
