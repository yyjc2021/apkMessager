package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.S4s */
/* loaded from: classes11.dex */
public final class C56398S4s extends SZ3 {
    public final C56399S4t A00 = new C56399S4t();
    public final C56399S4t A01 = new C56399S4t();

    public final void A00() {
        this.A01.A01();
        this.A00.A01();
    }

    public final void A01() {
        C56399S4t c56399S4t = this.A01;
        int i = c56399S4t.A02;
        if (i == 0) {
            AbstractC11020Sm.A0H("Cannot end node insertion, there are no pending operations that can be realized.");
            throw C0RU.createAndThrow();
        }
        C56399S4t c56399S4t2 = this.A00;
        TMA[] tmaArr = c56399S4t.A04;
        int i2 = i - 1;
        c56399S4t.A02 = i2;
        TMA tma = tmaArr[i2];
        tmaArr[i2] = null;
        c56399S4t2.A03(tma);
        Object[] objArr = c56399S4t.A05;
        Object[] objArr2 = c56399S4t2.A05;
        int i3 = c56399S4t2.A01;
        int i4 = tma.A01;
        int i5 = c56399S4t.A01;
        int i6 = i5 - i4;
        System.arraycopy(objArr, i6, objArr2, i3 - i4, i5 - i6);
        Object[] objArr3 = c56399S4t.A05;
        int i7 = c56399S4t.A01;
        C14O.A0O(objArr3, i7 - i4, i7);
        int[] iArr = c56399S4t.A03;
        int[] iArr2 = c56399S4t2.A03;
        int i8 = c56399S4t2.A00;
        int i9 = tma.A00;
        int i10 = c56399S4t.A00;
        C14O.A0N(iArr, iArr2, i8 - i9, i10 - i9, i10);
        c56399S4t.A01 -= i4;
        c56399S4t.A00 -= i9;
    }

    public final void A02(C57296Skj c57296Skj, Function0 function0, int i) {
        C56399S4t c56399S4t = this.A00;
        C56399S4t.A00(S4X.A00, c56399S4t, function0);
        c56399S4t.A03[c56399S4t.A00 - c56399S4t.A04[c56399S4t.A02 - 1].A00] = i;
        AbstractC57377SmH.A00(c56399S4t, c57296Skj, 1);
        C56399S4t c56399S4t2 = this.A01;
        c56399S4t2.A03(C56383S4c.A00);
        c56399S4t2.A03[c56399S4t2.A00 - c56399S4t2.A04[c56399S4t2.A02 - 1].A00] = i;
        AbstractC57377SmH.A00(c56399S4t2, c57296Skj, 0);
    }

    public final void A03(Object obj, Function2 function2) {
        C56399S4t c56399S4t = this.A00;
        C56399S4t.A00(C56393S4n.A00, c56399S4t, obj);
        C24750yX.A0K(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        C07260Aa.A04(function2, 2);
        AbstractC57377SmH.A00(c56399S4t, function2, 1);
    }

    public final boolean A04() {
        return this.A00.A02 == 0;
    }
}
