package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.NeR, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48980NeR implements InterfaceC161947hw {
    public final C99214kJ A00 = (C99214kJ) C272118f.A01(131236);

    public static final C48980NeR A00() {
        return new C48980NeR();
    }

    @Override // p000X.InterfaceC161947hw
    public C2R7 AVk(String str, long j) {
        if (str == null || str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            return null;
        }
        C2R7 c2r7A0H = ECF.A0H(C18M.A00(1480));
        C99214kJ c99214kJ = this.A00;
        Integer num = C0RG.A0C;
        C112915Rb c112915RbA02 = c99214kJ.A02(num, true);
        C112915Rb c112915RbA022 = c99214kJ.A02(num, false);
        Integer num2 = c112915RbA02.A01;
        Integer num3 = C0RG.A0N;
        c2r7A0H.A0E("ls_state", num2 == num3 ? c112915RbA02.A00 == num ? "WHILE_IN_USE" : "ALWAYS" : "OFF");
        c2r7A0H.A0G("precise", C18O.A1W(c112915RbA022.A01, num3));
        c2r7A0H.A0E("reason", AbstractC47171Mdb.A00(num2));
        return c2r7A0H;
    }
}
