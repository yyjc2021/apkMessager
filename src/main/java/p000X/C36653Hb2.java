package p000X;

import android.content.Context;

/* renamed from: X.Hb2 */
/* loaded from: classes8.dex */
public final class C36653Hb2 {
    public static final C36667HbG A00(C49632Go c49632Go, InterfaceC44614KzY interfaceC44614KzY, InterfaceC89304El interfaceC89304El, Object obj, long j) {
        C24750yX.A0G(interfaceC44614KzY, 2);
        return new C36667HbG(interfaceC89304El, AbstractC36666HbF.A00(c49632Go, interfaceC44614KzY, c49632Go.A03, j), obj, ((C49592Gk) c49632Go.A06.getValue()).A00);
    }

    public final C49632Go A01(Context context, C36667HbG c36667HbG, Object obj, J0P[] j0pArr, int i) {
        C24750yX.A0G(context, 2);
        return new C49632Go(context, new C49592Gk(c36667HbG != null ? c36667HbG.A03 : null), obj, j0pArr, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C36667HbG A02(Context context, C36667HbG c36667HbG, C36652Hb1 c36652Hb1, Object obj, J0P[] j0pArr, int i, long j) {
        C36667HbG c36667HbGA03;
        C24750yX.A0G(c36652Hb1, 1);
        AbstractC40851qU.A01("RC Create Tree");
        if (c36667HbG != null) {
            InterfaceC89304El interfaceC89304El = c36652Hb1.A00;
            C24750yX.A0G(interfaceC89304El, 0);
            C2IB c2ib = c36667HbG.A01;
            if (interfaceC89304El == c36667HbG.A00 && AbstractC49512Gc.A05(j, c2ib.A01, C2HJ.A00(c2ib.A01(), c2ib.A00()))) {
                c36667HbGA03 = new C36667HbG(interfaceC89304El, c2ib, c36652Hb1.A01, c36667HbG.A03);
            } else {
                c36667HbGA03 = A03(A01(context, c36667HbG, obj, j0pArr, i), c36652Hb1.A00, c36652Hb1.A01, j);
            }
        }
        AbstractC40851qU.A00();
        return c36667HbGA03;
    }

    public final C36667HbG A03(C49632Go c49632Go, InterfaceC89304El interfaceC89304El, Object obj, long j) {
        C24750yX.A0G(interfaceC89304El, 1);
        AbstractC40851qU.A01("RC Layout");
        InterfaceC44614KzY interfaceC44614KzYADA = interfaceC89304El.ADA(c49632Go, j);
        AbstractC40851qU.A00();
        AbstractC40851qU.A01("RC Reduce");
        C36667HbG c36667HbGA00 = A00(c49632Go, interfaceC44614KzYADA, interfaceC89304El, obj, j);
        AbstractC40851qU.A00();
        c49632Go.A00 = null;
        return c36667HbGA00;
    }
}
