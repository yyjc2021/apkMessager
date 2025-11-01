package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.1Cg */
/* loaded from: classes2.dex */
public final class C28081Cg {
    public static final C28061Ce A00(C28051Cd c28051Cd, C28081Cg c28081Cg) {
        C28051Cd c28051Cd2 = (C28051Cd) c28051Cd.A02;
        if (c28051Cd2 == null) {
            String str = c28051Cd.A03;
            C24750yX.A0B(str);
            return new C28061Ce(str, false);
        }
        C28061Ce c28061CeA00 = A00(c28051Cd2, c28081Cg);
        String str2 = c28051Cd.A03;
        C24750yX.A0B(str2);
        return c28061CeA00.A06(str2);
    }

    private final C28061Ce A01(C28061Ce c28061Ce, String str) {
        C28061Ce c28061Ce2 = (C28061Ce) ((C28051Cd) c28061Ce.A02);
        if (c28061Ce2 == null) {
            return new C28061Ce(AbstractC10760Rg.A0O(str, '/', '/'), true);
        }
        C28061Ce c28061CeA01 = A01(c28061Ce2, str);
        String str2 = c28061Ce.A03;
        C24750yX.A0B(str2);
        return c28061CeA01.A06(str2);
    }

    public static final C28061Ce A02(C28061Ce c28061Ce, String str) {
        return new C28061Ce(c28061Ce, str, c28061Ce.A00);
    }

    public final C28061Ce A03(C28061Ce c28061Ce, String str) {
        return (c28061Ce.A00 || str == null || "".equals(str) || str.equals(ConstantsKt.CAMERA_ID_FRONT)) ? c28061Ce : A01(c28061Ce, str);
    }
}
