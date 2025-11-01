package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.1a1 */
/* loaded from: classes2.dex */
public final class C1a1 {
    public final C273418w A00 = C273518x.A00(66262);

    public final C32471a2 A00() {
        C0M4 c0m4 = this.A00.A00;
        String str = ((InterfaceC89084Dk) c0m4.get()).Ax1().mUserId;
        if (C24750yX.areEqual(str, ConstantsKt.CAMERA_ID_FRONT)) {
            return C32471a2.A02;
        }
        String strBLl = ((C4BJ) c0m4.get()).BLl();
        if (strBLl == null || strBLl.length() == 0) {
            strBLl = str;
        }
        return new C32471a2(str, strBLl);
    }
}
