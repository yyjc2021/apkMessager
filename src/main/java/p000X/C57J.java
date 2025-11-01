package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.57J */
/* loaded from: classes4.dex */
public abstract class C57J {
    public static Integer A00(String str) {
        if (str.equals(AbstractC165597oP.A00(324))) {
            return C0RG.A00;
        }
        if (str.equals("FXAccountItemEligibilityIneligible")) {
            return C0RG.A01;
        }
        if (str.equals(AbstractC22351AkC.A00(304))) {
            return C0RG.A0C;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return ConstantsKt.CAMERA_ID_BACK;
            case 2:
                return "2";
            default:
                return ConstantsKt.CAMERA_ID_FRONT;
        }
    }
}
