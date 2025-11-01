package p000X;

import com.facebook.payments.model.PaymentItemType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public abstract class N6H {
    public static void A00(PaymentItemType paymentItemType, String str) {
        Preconditions.checkArgument(AbstractC44810L6p.A1U(str), "Empty or null account id was passed");
        if (A01(paymentItemType)) {
            Preconditions.checkArgument(!ConstantsKt.CAMERA_ID_FRONT.equals(str), AnonymousClass001.A0Z(paymentItemType, "Valid account id is needed for ", AnonymousClass001.A0k()));
        }
    }

    public static boolean A01(PaymentItemType paymentItemType) {
        switch (paymentItemType.ordinal()) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
                return false;
            case 1:
                return true;
            default:
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(paymentItemType, "Not supported yet for ", AnonymousClass001.A0k()));
        }
    }
}
